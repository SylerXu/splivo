package io.splivo.settlement.adapter.facade.assembler;

import java.time.LocalDateTime;

import io.splivo.settlement.adapter.request.AllocOrderCreateAndPayRequestV2;
import io.splivo.settlement.adapter.response.AllocOrderCreateAndPayResponseV2;
import io.splivo.settlement.app.alloc.command.CreateAllocOrderCommand;
import io.splivo.settlement.app.payment.context.PaymentContext;
import io.splivo.settlement.app.payment.dto.AllocPaymentResultDto;
import io.splivo.settlement.common.constant.PaymentConstants;
import io.splivo.settlement.common.enums.AllocPayTypeEnum;
import org.apache.commons.lang3.StringUtils;

/**
 * 分账支付组装器（Facade层）
 * <p>
 * 职责：负责Request→Command、DTO→Response的转换（防腐层职责）
 * </p>
 *
 * @author Cyborg
 * @since 2025/11/14
 */
public final class AllocPaymentAssembler {

    private AllocPaymentAssembler() {
        // 工具类，禁止实例化
    }

    /**
     * 将Request转换为Command
     *
     * @param request 分账订单创建和支付请求V2
     * @return 创建分账订单命令
     */
    public static CreateAllocOrderCommand buildCreateAllocOrderCommand(AllocOrderCreateAndPayRequestV2 request) {
        var items = request.getAllocOrderCreateItemList().stream()
                .map(item -> new CreateAllocOrderCommand.SourceOrderItem(
                        item.getSourceOrderCode(),
                        item.getSourcePartnerCode(),
                        item.getOrderAmount()
                ))
                .toList();

        return new CreateAllocOrderCommand(
                request.getSourceBatchCode(),
                request.getInitiatorPartnerCode(),
                request.getCreatePartnerCode(),
                request.getAllocEntryCode(),
                request.getBizType(),
                request.getBizCode(),
                items
        );
    }

    /**
     * 将Request转换为PaymentContext
     *
     * @param request 分账订单创建和支付请求V2
     * @return 支付上下文
     */
    public static PaymentContext createPaymentContext(AllocOrderCreateAndPayRequestV2 request) {
        return new PaymentContext(
                request.getLoginType(),
                request.getUserAgent(),
                request.getUserCode(),
                request.getAccountCode(),
                request.getOpenId(),
                request.getPlateNumber()
        );
    }


    /**
     * 将DTO转换为Response
     *
     * @param dto 支付结果DTO
     * @return 支付响应V2
     */
    public static AllocOrderCreateAndPayResponseV2 toResponse(AllocPaymentResultDto dto) {
        return switch (dto.getAllocPayType()) {
            case SINGLE_RECHARGE_PAY -> toSinglePayResponse(dto);
            case MULTI_RECHARGE_PAY -> toMultiPayResponse(dto);
        };
    }

    /**
     * 转换单笔支付DTO为Response
     */
    private static AllocOrderCreateAndPayResponseV2 toSinglePayResponse(AllocPaymentResultDto dto) {
        var singlePayResult = dto.getSinglePayResult();
        var channelData = singlePayResult.getChannelData();
        var orderInfo = singlePayResult.getOrderInfo();

        // 构建渠道数据
        var responseChannelData = new AllocOrderCreateAndPayResponseV2.ChannelData()
                .setOutOrderCode(channelData.getOutOrderCode())
                .setChannelName(channelData.getChannelName())
                .setAppId(channelData.getAppId())
                .setNonceStr(channelData.getNonceStr())
                .setPackageValue(channelData.getPackageValue())
                .setPaySign(channelData.getPaySign())
                .setSignType(channelData.getSignType())
                .setTimeStamp(channelData.getTimeStamp())
                .setTradeNO(channelData.getTradeNO())
                .setBizType(PaymentConstants.BIZ_TYPE_SINGLE_ORDER);

        // 构建订单信息
        var responseOrder = orderInfo != null ? new AllocOrderCreateAndPayResponseV2.Order()
                .setOrderId(orderInfo.getOrderId())
                .setInputDate(orderInfo.getInputDate())
                .setUpdateDate(orderInfo.getUpdateDate())
                .setVersion(orderInfo.getVersion())
                .setUserCode(orderInfo.getUserCode())
                .setAccountCode(orderInfo.getAccountCode())
                .setOrderCode(orderInfo.getOrderCode())
                .setOrderAmount(orderInfo.getOrderAmount())
                .setStatus(orderInfo.getStatus())
                .setChargingRuleId(orderInfo.getChargingRuleId())
                .setStartDate(orderInfo.getStartDate())
                .setEndDate(orderInfo.getEndDate())
                .setRemark(orderInfo.getRemark())
                .setParkingSpaceId(orderInfo.getParkingSpaceId())
                .setOrderType(orderInfo.getOrderType())
                .setOutOrderCode(orderInfo.getOutOrderCode())
                .setRechargeCode(orderInfo.getRechargeCode())
                .setPayMethod(orderInfo.getPayMethod())
                .setSubPayMethod(orderInfo.getSubPayMethod())
                .setPayDate(orderInfo.getPayDate())
                .setPartnerCode(orderInfo.getPartnerCode())
                .setParkingLotCode(orderInfo.getParkingLotCode())
                .setParkingLotName(orderInfo.getParkingLotName())
                .setParkingLotCity(orderInfo.getParkingLotCity())
                .setParkingSpaceNumber(orderInfo.getParkingSpaceNumber())
                .setPlateNumber(orderInfo.getPlateNumber())
                .setCardAmount(orderInfo.getCardAmount())
                .setCardNumber(orderInfo.getCardNumber())
                .setPassRecordCode(orderInfo.getPassRecordCode())
                .setChannelOrderId(orderInfo.getChannelOrderId())
                .setOpenId(orderInfo.getOpenId())
                .setTotalAmount(orderInfo.getTotalAmount())
                .setPayAmount(orderInfo.getPayAmount())
                .setReportAccount(orderInfo.getReportAccount())
                .setAppId(orderInfo.getAppId())
                .setActivityOrderCode(orderInfo.getActivityOrderCode())
                .setActivityOrderAmount(orderInfo.getActivityOrderAmount())
                .setDiscountAmount(orderInfo.getDiscountAmount())
                .setParkingLotProvince(orderInfo.getParkingLotProvince())
                .setParkingLotArea(orderInfo.getParkingLotArea())
                .setDiscountMinute(orderInfo.getDiscountMinute())
                .setScenesType(orderInfo.getScenesType())
                .setCertRemark(orderInfo.getCertRemark())
                .setMobileNumber(orderInfo.getMobileNumber())
                .setPlateNumberColor(orderInfo.getPlateNumberColor()) : null;

        return new AllocOrderCreateAndPayResponseV2()
                .setAllocPayType(AllocPayTypeEnum.SINGLE_RECHARGE_PAY)
                .setSourceBatchCode(dto.getSourceBatchCode())
                .setOutOrderCode(singlePayResult.getOutOrderCode())
                .setChannelData(responseChannelData)
                .setOrder(responseOrder)
                .setChannelName(singlePayResult.getChannelName())
                .setAllocOrderCount(dto.getAllocOrderCount())
                .setAllocOrderItemCount(dto.getAllocOrderItemCount())
                .setCreateTime(LocalDateTime.now());
    }

    /**
     * 转换批量支付DTO为Response
     */
    private static AllocOrderCreateAndPayResponseV2 toMultiPayResponse(AllocPaymentResultDto dto) {
        var multiPayResult = dto.getMultiPayResult();
        var channelData = multiPayResult.getChannelData();

        // 构建渠道数据
        var responseChannelData = new AllocOrderCreateAndPayResponseV2.ChannelData()
                .setBatchRechargeCode(channelData.getBatchRechargeCode())
                .setChannelName(channelData.getChannelName())
                .setUserCode(channelData.getUserCode())
                .setAccountCode(channelData.getAccountCode())
                .setPayMethod(channelData.getPayMethod())
                .setSubPayMethod(channelData.getSubPayMethod())
                .setOpenId(channelData.getOpenId())
                .setAppName(channelData.getAppName())
                .setChannelOrgName(channelData.getChannelOrgName())
                .setNeedSendRedirect(channelData.getNeedSendRedirect())
                .setRedirectPath(channelData.getRedirectPath())
                .setPartnerCode(channelData.getPartnerCode())
                .setRechargeItemList(channelData.getRechargeItemList())
                .setTradeNO(channelData.getTradeNO())
                .setAlipayWapUrl(channelData.getAlipayWapUrl())
                .setPrepayId(channelData.getPrepayId())
                .setAppId(channelData.getAppId())
                .setTimeStamp(channelData.getTimeStamp())
                .setNonceStr(channelData.getNonceStr())
                .setPackageValue(channelData.getPackageValue())
                .setSignType(channelData.getSignType())
                .setPaySign(channelData.getPaySign())
                .setBizType(StringUtils.defaultIfBlank(channelData.getBizType(), PaymentConstants.BIZ_TYPE_MERGE_ORDER));

        return new AllocOrderCreateAndPayResponseV2()
                .setAllocPayType(AllocPayTypeEnum.MULTI_RECHARGE_PAY)
                .setSourceBatchCode(dto.getSourceBatchCode())
                .setBatchRechargeCode(multiPayResult.getBatchRechargeCode())
                .setChannelData(responseChannelData)
                .setChannelName(multiPayResult.getChannelName())
                .setAllocOrderCount(dto.getAllocOrderCount())
                .setAllocOrderItemCount(dto.getAllocOrderItemCount())
                .setCreateTime(LocalDateTime.now());
    }
}