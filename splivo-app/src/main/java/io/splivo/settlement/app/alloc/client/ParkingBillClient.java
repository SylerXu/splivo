package io.splivo.settlement.app.alloc.client;

import java.util.List;

import io.splivo.settlement.app.payment.context.PaymentContext;
import io.splivo.settlement.app.payment.dto.DoCommonOrderResponseDto;
import io.splivo.settlement.app.payment.dto.DoMultiRechargeResponseDto;
import io.splivo.settlement.app.payment.dto.DoOrderPayResponseDto;
import io.splivo.settlement.app.payment.dto.QueryPaymentChannelResponseDto;
import io.splivo.settlement.domain.alloc.bo.MergedOrderBo;
import io.splivo.settlement.domain.alloc.value.AllocOrder;

/**
 * @author Cyborg
 * @since 2026/1/24 14:37
 */
public interface ParkingBillClient {


    /**
     * 创建单笔通用订单
     *
     * @param request 下单请求
     * @return 下单响应
     */
    DoCommonOrderResponseDto createCommonOrder(MergedOrderBo request, PaymentContext paymentContext, String sourceBatchCode);

    /**
     * 批量创建通用订单
     *
     * @param requests 下单请求列表
     * @return 下单响应列表
     */
    List<DoCommonOrderResponseDto> createCommonOrderList(List<AllocOrder> allocOrders, String sourceBatchCode, String plateNumber);


    /**
     * 发起批量充值支付
     *
     * @param request 批量充值请求
     * @return 批量充值响应
     */
    DoMultiRechargeResponseDto doMultiRecharge(
            List<DoCommonOrderResponseDto> doCommonOrderResponses,
            List<QueryPaymentChannelResponseDto> paymentChannelList,
            PaymentContext paymentContext
    );

    /**
     * 发起单笔支付
     *
     * @param request 支付请求
     * @return 支付响应
     */
    DoOrderPayResponseDto doOrderPay(
            String orderCode,
            QueryPaymentChannelResponseDto paymentChannel,
            PaymentContext paymentContext
    );
}
