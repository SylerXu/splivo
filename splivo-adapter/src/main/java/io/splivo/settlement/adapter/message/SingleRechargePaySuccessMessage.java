package io.splivo.settlement.adapter.message;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * <p>使用示例：</p>
 * <pre>{@code
 * {
 *   "recharge": {
 *     "partnerCode": "partner123",
 *     "orderCode": "order456",
 *     "rechargeCode": "recharge789",
 *     "channelOrderId": "channelOrder001",
 *     "channelOrgName": "channelOrgA",
 *     "channelOrderDate": "2025-10-23T00:00:00"
 *   },
 *   "sourceBatchOrder": {
 *     "orderId": null,
 *     "inputDate": null,
 *     "updateDate": null,
 *     "version": null,
 *     "userCode": "",
 *     "accountCode": "",
 *     "orderCode": "",
 *     "orderAmount": null,
 *     "status": "",
 *     "chargingRuleId": null,
 *     "startDate": null,
 *     "endDate": null,
 *     "remark": "",
 *     "parkingSpaceId": null,
 *     "orderType": "",
 *     "outOrderCode": "",
 *     "rechargeCode": "",
 *     "payMethod": "",
 *     "subPayMethod": "",
 *     "payDate": null,
 *     "partnerCode": "",
 *     "parkingLotCode": "",
 *     "parkingLotName": "",
 *     "parkingLotCity": "",
 *     "parkingSpaceNumber": "",
 *     "plateNumber": "",
 *     "cardAmount": null,
 *     "cardNumber": "",
 *     "passRecordCode": "",
 *     "channelOrderId": "",
 *     "openId": "",
 *     "totalAmount": null,
 *     "payAmount": null,
 *     "reportAccount": "",
 *     "appId": "",
 *     "activityOrderCode": "",
 *     "activityOrderAmount": null,
 *     "discountAmount": null,
 *     "parkingLotProvince": "",
 *     "parkingLotArea": "",
 *     "discountMinute": null,
 *     "scenesType": "",
 *     "certRemark": "",
 *     "mobileNumber": "",
 *     "plateNumberColor": ""
 *   }
 * }
 * }</pre>
 * 表示单次充值支付成功的消息结构。
 * <p>
 * 此记录类封装了充值支付成功时需要传递的核心信息，包括充值详情和关联的订单信息。
 * 设计为不可变记录类，适用于消息传递和事件发布场景。
 *
 * @param recharge 充值信息
 * @param sourceBatchOrder    订单信息
 */
public record SingleRechargePaySuccessMessage(

        @NotNull(message = "充值信息不能为空")
        @Valid
        Recharge recharge,

        @NotNull(message = "源批次订单不能为空")
        Order sourceBatchOrder
) {
    /**
     * 充值信息记录类
     * <p>
     * 包含订单基础信息以及充值特有的扩展信息，用于完整描述一次充值行为的相关数据。
     *
     * @param partnerCode 业主编号
     * @param orderCode 订单编码
     * @param rechargeCode 充值编码
     * @param channelOrderId 渠道订单ID
     * @param channelOrgName 渠道订单机构名称
     * @param channelOrderDate 渠道订单日期
     */
    public record Recharge(

            @NotBlank(message = "业主编号不能为空")
            String partnerCode,

            @NotBlank(message = "订单编码不能为空")
            String orderCode,

            @NotBlank(message = "充值编码不能为空")
            String rechargeCode,

            @NotBlank(message = "渠道订单ID不能为空")
            String channelOrderId,

            @NotBlank(message = "渠道机构名称不能为空")
            String channelOrgName,

            @NotNull(message = "渠道订单日期不能为空")
            LocalDateTime channelOrderDate
    ) {
    }

    /**
     * 订单信息记录类
     * <p>
     * 包含订单的所有基础信息，用于描述与充值相关联的订单完整数据。
     *
     * @param orderId 订单ID
     * @param inputDate 录入日期
     * @param updateDate 更新日期
     * @param version 版本
     * @param userCode 用户编码
     * @param accountCode 账户编码
     * @param orderCode 订单编码
     * @param orderAmount 订单金额
     * @param status 状态
     * @param chargingRuleId 计费规则ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @param remark 备注
     * @param parkingSpaceId 停车位ID
     * @param orderType 订单类型
     * @param outOrderCode 外部订单编码
     * @param rechargeCode 充值编码
     * @param payMethod 支付方式
     * @param subPayMethod 子支付方式
     * @param payDate 支付日期
     * @param partnerCode 合作方编码
     * @param parkingLotCode 停车场编码
     * @param parkingLotName 停车场名称
     * @param parkingLotCity 停车场城市
     * @param parkingSpaceNumber 停车位编号
     * @param plateNumber 车牌号
     * @param cardAmount 卡金额
     * @param cardNumber 卡号
     * @param passRecordCode 通行记录编码
     * @param channelOrderId 渠道订单ID
     * @param openId OpenID
     * @param totalAmount 总金额
     * @param payAmount 支付金额
     * @param reportAccount 报表账户
     * @param appId 应用ID
     * @param activityOrderCode 活动订单编码
     * @param activityOrderAmount 活动订单金额
     * @param discountAmount 优惠金额
     * @param parkingLotProvince 停车场省份
     * @param parkingLotArea 停车场区域
     * @param discountMinute 优惠分钟数
     * @param scenesType 场景类型
     * @param certRemark 凭证备注
     * @param mobileNumber 手机号码
     * @param plateNumberColor 车牌颜色
     */
    public record Order(

            Integer orderId,

            Date inputDate,

            Date updateDate,

            Integer version,

            String userCode,

            String accountCode,

            String orderCode,

            BigDecimal orderAmount,

            String status,

            Integer chargingRuleId,

            Date startDate,

            Date endDate,

            String remark,

            Integer parkingSpaceId,

            String orderType,

            String outOrderCode,

            String rechargeCode,

            String payMethod,

            String subPayMethod,

            Date payDate,

            String partnerCode,

            String parkingLotCode,

            String parkingLotName,

            String parkingLotCity,

            String parkingSpaceNumber,

            String plateNumber,

            BigDecimal cardAmount,

            String cardNumber,

            String passRecordCode,

            String channelOrderId,

            String openId,

            BigDecimal totalAmount,

            BigDecimal payAmount,

            String reportAccount,

            String appId,

            String activityOrderCode,

            BigDecimal activityOrderAmount,

            BigDecimal discountAmount,

            String parkingLotProvince,

            String parkingLotArea,

            Integer discountMinute,

            String scenesType,

            String certRemark,

            String mobileNumber,

            String plateNumberColor
    ) {
    }
}