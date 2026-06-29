package io.splivo.settlement.infrastructure.client;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

import io.splivo.settlement.app.alloc.client.ParkingBillClient;
import io.splivo.settlement.app.payment.context.PaymentContext;
import io.splivo.settlement.app.payment.dto.DoCommonOrderResponseDto;
import io.splivo.settlement.app.payment.dto.DoMultiRechargeResponseDto;
import io.splivo.settlement.app.payment.dto.DoOrderPayResponseDto;
import io.splivo.settlement.app.payment.dto.QueryPaymentChannelResponseDto;
import io.splivo.settlement.common.constant.StringConstants;
import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.error.AllocFlowErrorCodeEnum;
import io.splivo.settlement.common.util.BizExceptionUtils;
import io.splivo.settlement.common.util.JacksonUtils;
import io.splivo.settlement.domain.alloc.bo.MergedOrderBo;
import io.splivo.settlement.domain.alloc.value.AllocOrder;
import io.splivo.settlement.infrastructure.dto.request.DoCommonOrderApiRequest;
import io.splivo.settlement.infrastructure.dto.request.DoMultiRechargeApiRequestV2;
import io.splivo.settlement.infrastructure.dto.request.DoOrderPayApiRequest;
import io.splivo.settlement.infrastructure.restapi.ParkingBillRestClient;
import io.splivo.settlement.infrastructure.restapi.RestResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.IterableUtils;

import org.springframework.stereotype.Component;

/**
 * @author Cyborg
 * @since 2026/1/24 15:01
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ParkingBillClientImpl implements ParkingBillClient {

    private final Executor httpClientExecutor;

    private final ParkingBillRestClient parkingBillRestClient;

    @Override
    public DoCommonOrderResponseDto createCommonOrder(MergedOrderBo mergedOrder, PaymentContext paymentContext, String sourceBatchCode) {
        var remarkMap = Map.of("sourceBatchCode", sourceBatchCode);
        var remarkJson = JacksonUtils.toJson(remarkMap);

        DoCommonOrderApiRequest build = DoCommonOrderApiRequest.builder()
                .userCode(paymentContext.getUserCode())
                .accountCode(paymentContext.getAccountCode())
                .plateNumber(paymentContext.getPlateNumber())
                .orderAmount(mergedOrder.getTotalAmount())
                .totalAmount(mergedOrder.getTotalAmount())
                .partnerCode(mergedOrder.getAcquiredPartnerCode())
                .openId(paymentContext.getOpenId())
                .orderType(StringConstants.ALLOC_ORDER_TYPE)
                .scenesType(StringConstants.ALLOC_ORDER_SCENES_TYPE)
                .remark(remarkJson)
                .build();
        return createCommonOrder(build);
    }

    @Override
    public List<DoCommonOrderResponseDto> createCommonOrderList(List<AllocOrder> allocOrders, String sourceBatchCode, String plateNumber) {
        var remarkMap = Map.of("sourceBatchCode", sourceBatchCode);
        var remarkJson = JacksonUtils.toJson(remarkMap);

        return allocOrders.stream()
                .map(order -> DoCommonOrderApiRequest.builder()
                        .orderAmount(order.getAllocAmount())
                        .totalAmount(order.getAllocAmount())
                        .partnerCode(order.getAcquiredPartnerCode())
                        .outOrderCode(order.getAllocOrderCode())
                        .plateNumber(plateNumber)
                        .orderType(StringConstants.ALLOC_ORDER_TYPE)
                        .scenesType(StringConstants.ALLOC_ORDER_SCENES_TYPE)
                        .remark(remarkJson)
                        .build())
                .map(request -> CompletableFuture.supplyAsync(
                        () -> createCommonOrder(request),
                        httpClientExecutor))
                .map(CompletableFuture::join)
                .toList();
    }

    private DoCommonOrderResponseDto createCommonOrder(DoCommonOrderApiRequest request) {
        try {
            var response = parkingBillRestClient.doCommonOrder(request);
            if (RestResponse.isUnsuccessful(response)) {
                log.error("Bill服务doCommonOrder失败 | response={}", response);
                throw new BizException(AllocFlowErrorCodeEnum.BILL_ORDER_CREATE_FAILED);
            }
            return response.getData();
        }
        catch (Exception e) {
            if (!(e instanceof BizException)) {
                log.error("调用Bill服务doCommonOrder异常：{}", BizExceptionUtils.formatException(e));
                throw new BizException(AllocFlowErrorCodeEnum.BILL_ORDER_CREATE_FAILED);
            }
            throw e;
        }
    }

    @Override
    public DoMultiRechargeResponseDto doMultiRecharge(List<DoCommonOrderResponseDto> doCommonOrderResponses, List<QueryPaymentChannelResponseDto> paymentChannelList, PaymentContext paymentContext) {

        // 取第一个支付渠道作为通用配置（批量支付场景下所有渠道配置应该一致）
        var firstChannel = IterableUtils.first(paymentChannelList);

        var request = new DoMultiRechargeApiRequestV2();
        request.setUserCode(paymentContext.getUserCode());
        request.setAccountCode(paymentContext.getAccountCode());
        request.setOpenId(paymentContext.getOpenId());

        // 从支付渠道获取支付方式信息
        if (firstChannel != null) {
            request.setPayMethod(firstChannel.getPayMethod());
            request.setSubPayMethod(firstChannel.getSubPayMethod());
            request.setChannelName(firstChannel.getChannelName());
            request.setChannelOrgName(firstChannel.getChannelOrgName());
            request.setAppName(firstChannel.getAppName());
        }

        // 构建订单项列表
        var orderItems = doCommonOrderResponses.stream()
                .map(response -> {
                    var item = new DoMultiRechargeApiRequestV2.OrderItem();
                    item.setOrderCode(response.getOrderCode());
                    item.setOrderAmount(response.getOrderAmount());
                    item.setPartnerCode(response.getPartnerCode());
                    return item;
                })
                .toList();

        request.setOrderItemList(orderItems);

        try {
            var response = parkingBillRestClient.doMultiRecharge(request);
            if (RestResponse.isUnsuccessful(response)) {
                log.error("Bill服务doMultiRecharge失败 | orderCount={}, response={}",
                        request.getOrderItemList() != null ? request.getOrderItemList().size() : 0,
                        response);
                throw new BizException(AllocFlowErrorCodeEnum.BILL_PAYMENT_FAILED);
            }
            return response.getData();
        }
        catch (Exception e) {
            if (!(e instanceof BizException)) {
                log.error("调用Bill服务doMultiRecharge异常 | orderCount={}：{}",
                        request.getOrderItemList() != null ? request.getOrderItemList().size() : 0,
                        BizExceptionUtils.formatException(e));
                throw new BizException(AllocFlowErrorCodeEnum.BILL_PAYMENT_FAILED);
            }
            throw e;
        }
    }

    @Override
    public DoOrderPayResponseDto doOrderPay(String orderCode, QueryPaymentChannelResponseDto paymentChannel, PaymentContext paymentContext) {

        DoOrderPayApiRequest build = DoOrderPayApiRequest.builder()
                .orderCode(orderCode)
                .userCode(paymentContext.getUserCode())
                .accountCode(paymentContext.getAccountCode())
                .payMethod(paymentChannel.getPayMethod())
                .subPayMethod(paymentChannel.getSubPayMethod())
                .channelName(paymentChannel.getChannelName())
                .channelOrgName(paymentChannel.getChannelOrgName())
                .openId(paymentContext.getOpenId())
                .partnerCode(paymentChannel.getPartnerCode())
                .appName(paymentChannel.getAppName())
                .build();

        try {
            var response = parkingBillRestClient.doOrderPay(build);
            if (RestResponse.isUnsuccessful(response)) {
                log.error("Bill服务doOrderPay失败 | orderCode={}, response={}", build.getOrderCode(), response);
                throw new BizException(AllocFlowErrorCodeEnum.BILL_PAYMENT_FAILED);
            }
            return response.getData();
        }
        catch (Exception e) {
            if (!(e instanceof BizException)) {
                log.error("调用Bill服务doOrderPay异常 | orderCode={}：{}",
                        build.getOrderCode(), BizExceptionUtils.formatException(e));
                throw new BizException(AllocFlowErrorCodeEnum.BILL_PAYMENT_FAILED);
            }
            throw e;
        }
    }
}
