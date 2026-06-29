package io.splivo.settlement.app.payment.assembler;

import io.splivo.settlement.app.payment.dto.AllocPaymentResultDto;
import io.splivo.settlement.app.payment.dto.DoMultiRechargeResponseDto;
import io.splivo.settlement.app.payment.dto.DoOrderPayResponseDto;
import io.splivo.settlement.common.enums.AllocPayTypeEnum;
import io.splivo.settlement.domain.alloc.bo.AllocDataResultBo;

/**
 * 支付组装器（基础设施层）
 * <p>
 * 职责：负责领域对象→Request、Response→DTO的转换
 * </p>
 *
 * @author Cyborg
 * @since 2025/11/24
 */
public final class PaymentAppAssembler {

    private PaymentAppAssembler() {
        // 工具类，禁止实例化
    }

    /**
     * 构建单笔支付结果DTO
     *
     * @param doOrderPayResponse 单笔支付响应
     * @param outOrderCode 外部订单编码
     * @param sourceBatchCode 批次编号
     * @param allocDataResult 分账数据结果
     * @return 支付结果DTO
     */
    public static AllocPaymentResultDto buildSinglePayResultDto(
            DoOrderPayResponseDto doOrderPayResponse,
            String outOrderCode,
            String sourceBatchCode,
            AllocDataResultBo allocDataResult) {

        var channelData = doOrderPayResponse.getChannelData();
        var order = doOrderPayResponse.getOrder();

        // 构建渠道数据
        var responseChannelData = AllocPaymentResultDto.ChannelData.builder()
                .outOrderCode(outOrderCode)
                .channelName(doOrderPayResponse.getChannelName())
                .appId(channelData != null ? channelData.getAppId() : null)
                .nonceStr(channelData != null ? channelData.getNonceStr() : null)
                .packageValue(channelData != null ? channelData.getPackageValue() : null)
                .paySign(channelData != null ? channelData.getPaySign() : null)
                .signType(channelData != null ? channelData.getSignType() : null)
                .timeStamp(channelData != null ? channelData.getTimeStamp() : null)
                .tradeNO(channelData != null ? channelData.getTradeNO() : null)
                .build();

        // 构建订单信息
        var orderInfo = order != null ? AllocPaymentResultDto.OrderInfo.builder()
                .orderId(order.getOrderId())
                .inputDate(order.getInputDate())
                .updateDate(order.getUpdateDate())
                .version(order.getVersion())
                .userCode(order.getUserCode())
                .accountCode(order.getAccountCode())
                .orderCode(order.getOrderCode())
                .orderAmount(order.getOrderAmount())
                .status(order.getStatus())
                .chargingRuleId(order.getChargingRuleId())
                .startDate(order.getStartDate())
                .endDate(order.getEndDate())
                .remark(order.getRemark())
                .parkingSpaceId(order.getParkingSpaceId())
                .orderType(order.getOrderType())
                .outOrderCode(order.getOutOrderCode())
                .rechargeCode(order.getRechargeCode())
                .payMethod(order.getPayMethod())
                .subPayMethod(order.getSubPayMethod())
                .payDate(order.getPayDate())
                .partnerCode(order.getPartnerCode())
                .parkingLotCode(order.getParkingLotCode())
                .parkingLotName(order.getParkingLotName())
                .parkingLotCity(order.getParkingLotCity())
                .parkingSpaceNumber(order.getParkingSpaceNumber())
                .plateNumber(order.getPlateNumber())
                .cardAmount(order.getCardAmount())
                .cardNumber(order.getCardNumber())
                .passRecordCode(order.getPassRecordCode())
                .channelOrderId(order.getChannelOrderId())
                .openId(order.getOpenId())
                .totalAmount(order.getTotalAmount())
                .payAmount(order.getPayAmount())
                .reportAccount(order.getReportAccount())
                .appId(order.getAppId())
                .activityOrderCode(order.getActivityOrderCode())
                .activityOrderAmount(order.getActivityOrderAmount())
                .discountAmount(order.getDiscountAmount())
                .parkingLotProvince(order.getParkingLotProvince())
                .parkingLotArea(order.getParkingLotArea())
                .discountMinute(order.getDiscountMinute())
                .scenesType(order.getScenesType())
                .certRemark(order.getCertRemark())
                .mobileNumber(order.getMobileNumber())
                .plateNumberColor(order.getPlateNumberColor())
                .build() : null;

        var singlePayResult = AllocPaymentResultDto.SinglePayResult.builder()
                .outOrderCode(outOrderCode)
                .channelName(doOrderPayResponse.getChannelName())
                .channelData(responseChannelData)
                .orderInfo(orderInfo)
                .build();

        return AllocPaymentResultDto.builder()
                .sourceBatchCode(sourceBatchCode)
                .allocPayType(AllocPayTypeEnum.SINGLE_RECHARGE_PAY)
                .singlePayResult(singlePayResult)
                .allocOrderCount(allocDataResult.getAllocOrders().size())
                .allocOrderItemCount(allocDataResult.getAllocOrderItems().size())
                .build();
    }

    /**
     * 构建批量支付结果DTO
     *
     * @param doMultiRechargeResponseV2 批量充值响应V2
     * @param sourceBatchCode 批次编号
     * @param allocDataResult 分账数据结果
     * @return 支付结果DTO
     */
    public static AllocPaymentResultDto buildMultiPayResultDto(
            DoMultiRechargeResponseDto doMultiRechargeResponseV2,
            String sourceBatchCode,
            AllocDataResultBo allocDataResult) {

        var channelDataRecord = doMultiRechargeResponseV2.getChannelData();
        var channelData = AllocPaymentResultDto.ChannelData.builder()
                .batchRechargeCode(doMultiRechargeResponseV2.getBatchRechargeCode())
                .channelName(doMultiRechargeResponseV2.getChannelName())
                .userCode(doMultiRechargeResponseV2.getUserCode())
                .accountCode(doMultiRechargeResponseV2.getAccountCode())
                .payMethod(doMultiRechargeResponseV2.getPayMethod())
                .subPayMethod(doMultiRechargeResponseV2.getSubPayMethod())
                .openId(doMultiRechargeResponseV2.getOpenId())
                .appName(doMultiRechargeResponseV2.getAppName())
                .channelOrgName(doMultiRechargeResponseV2.getChannelOrgName())
                .needSendRedirect(doMultiRechargeResponseV2.getNeedSendRedirect())
                .redirectPath(doMultiRechargeResponseV2.getRedirectPath())
                .partnerCode(doMultiRechargeResponseV2.getPartnerCode())
                .rechargeItemList(doMultiRechargeResponseV2.getRechargeItemList())
                .tradeNO(channelDataRecord != null ? channelDataRecord.getTradeNO() : null)
                .bizType(channelDataRecord != null ? channelDataRecord.getBizType() : null)
                .alipayWapUrl(channelDataRecord != null ? channelDataRecord.getAlipayWapUrl() : null)
                .prepayId(channelDataRecord != null ? channelDataRecord.getPrepayId() : null)
                .appId(channelDataRecord != null ? channelDataRecord.getAppId() : null)
                .timeStamp(channelDataRecord != null ? channelDataRecord.getTimeStamp() : null)
                .nonceStr(channelDataRecord != null ? channelDataRecord.getNonceStr() : null)
                .packageValue(channelDataRecord != null ? channelDataRecord.getPackageValue() : null)
                .signType(channelDataRecord != null ? channelDataRecord.getSignType() : null)
                .paySign(channelDataRecord != null ? channelDataRecord.getPaySign() : null)
                .build();

        var multiPayResult = AllocPaymentResultDto.MultiPayResult.builder()
                .batchRechargeCode(doMultiRechargeResponseV2.getBatchRechargeCode())
                .channelName(doMultiRechargeResponseV2.getChannelName())
                .channelData(channelData)
                .build();

        return AllocPaymentResultDto.builder()
                .sourceBatchCode(sourceBatchCode)
                .allocPayType(AllocPayTypeEnum.MULTI_RECHARGE_PAY)
                .multiPayResult(multiPayResult)
                .allocOrderCount(allocDataResult.getAllocOrders().size())
                .allocOrderItemCount(allocDataResult.getAllocOrderItems().size())
                .build();
    }
}
