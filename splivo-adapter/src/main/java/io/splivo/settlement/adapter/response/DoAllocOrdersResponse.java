package io.splivo.settlement.adapter.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 批量创建分账订单并下单响应
 *
 * <p>用于返回批量创建分账订单后，Bill服务创建的订单信息列表。</p>
 *
 * <p>字段说明：</p>
 * <ul>
 *   <li>{@code allocOrders} - Bill服务创建的订单列表，每个元素为 {@link DoAllocOrdersResponseItem}。</li>
 * </ul>
 *
 * @author Cyborg
 * @since 2025/11/11 14:47
 */
@Schema(description = "批量创建分账订单并下单响应")
public record DoAllocOrdersResponse(
        @Schema(description = "Bill服务创建的订单列表")
        List<DoAllocOrdersResponseItem> allocOrders
) {


    /**
     * Bill服务订单信息
     *
     * <p>该类字段与 {@link DoCommonOrderResponse} 保持一致。</p>
     */
    @Schema(description = "Bill服务订单信息")
    public record DoAllocOrdersResponseItem(

            @Schema(description = "订单ID")
            Integer orderId,

            @Schema(description = "创建时间")
            LocalDateTime inputDate,

            @Schema(description = "更新时间")
            LocalDateTime updateDate,

            @Schema(description = "乐观锁版本号")
            Integer version,

            @Schema(description = "用户账号编码")
            String userCode,

            @Schema(description = "资金账户")
            String accountCode,

            @Schema(description = "订单流水号")
            String orderCode,

            @Schema(description = "订单总金额")
            BigDecimal orderAmount,

            @Schema(description = "状态")
            String status,

            @Schema(description = "计费规则ID")
            Integer chargingRuleId,

            @Schema(description = "开始时间")
            LocalDateTime startDate,

            @Schema(description = "结束时间")
            LocalDateTime endDate,

            @Schema(description = "备注")
            String remark,

            @Schema(description = "停车位ID")
            Integer parkingSpaceId,

            @Schema(description = "订单类型（自助、人工、处罚）")
            String orderType,

            @Schema(description = "外部订单号")
            String outOrderCode,

            @Schema(description = "充值记录流水号")
            String rechargeCode,

            @Schema(description = "支付方式（微信、支付宝、现金、余额、市民卡、银联在线、银联闪付）")
            String payMethod,

            @Schema(description = "支付方式子类")
            String subPayMethod,

            @Schema(description = "付款时间")
            LocalDateTime payDate,

            @Schema(description = "合作方编码")
            String partnerCode,

            @Schema(description = "停车场编码")
            String parkingLotCode,

            @Schema(description = "停车场名称")
            String parkingLotName,

            @Schema(description = "停车场城市名")
            String parkingLotCity,

            @Schema(description = "车位编号")
            String parkingSpaceNumber,

            @Schema(description = "车牌号")
            String plateNumber,

            @Schema(description = "卡余额")
            BigDecimal cardAmount,

            @Schema(description = "卡号（泊车卡、市民卡、停车场卡）")
            String cardNumber,

            @Schema(description = "过车Code")
            String passRecordCode,

            @Schema(description = "渠道交易号")
            String channelOrderId,

            @Schema(description = "用户在渠道的账户ID")
            String openId,

            @Schema(description = "出账时本次停车总金额")
            BigDecimal totalAmount,

            @Schema(description = "实际支付金额")
            BigDecimal payAmount,

            @Schema(description = "操作员账号")
            String reportAccount,

            @Schema(description = "开放平台ID")
            String appId,

            @Schema(description = "活动订单号")
            String activityOrderCode,

            @Schema(description = "活动订单金额")
            BigDecimal activityOrderAmount,

            @Schema(description = "抵扣金额")
            BigDecimal discountAmount,

            @Schema(description = "停车场省份")
            String parkingLotProvince,

            @Schema(description = "停车场区域")
            String parkingLotArea,

            @Schema(description = "抵扣时长（分钟）")
            Integer discountMinute,

            @Schema(description = "场景字段")
            String scenesType,

            @Schema(description = "订单核销理由")
            String certRemark,

            @Schema(description = "支付手机号")
            String mobileNumber,

            @Schema(description = "车牌颜色")
            String plateNumberColor
    ) {
    }
}
