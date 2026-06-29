package io.splivo.settlement.app.alloc.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DoAllocOrdersResultDto {

    /**
     * Bill服务创建的订单响应列表
     */
    private List<DoCommonOrderResponseItem> allocOrders;

    /**
     * Bill服务订单信息
     */
    @Data
    @Builder
    public static class DoCommonOrderResponseItem {
        /**
         * 订单ID
         */
        private Integer orderId;

        /**
         * 创建时间
         */
        private LocalDateTime inputDate;

        /**
         * 更新时间
         */
        private LocalDateTime updateDate;

        /**
         * 乐观锁版本号
         */
        private Integer version;

        /**
         * 用户账号编码
         */
        private String userCode;

        /**
         * 资金账户
         */
        private String accountCode;

        /**
         * 订单流水号
         */
        private String orderCode;

        /**
         * 订单总金额
         */
        private BigDecimal orderAmount;

        /**
         * 状态
         */
        private String status;

        /**
         * 计费规则ID
         */
        private Integer chargingRuleId;

        /**
         * 开始时间
         */
        private LocalDateTime startDate;

        /**
         * 结束时间
         */
        private LocalDateTime endDate;

        /**
         * 备注
         */
        private String remark;

        /**
         * 停车位ID
         */
        private Integer parkingSpaceId;

        /**
         * 订单类型（自助、人工、处罚）
         */
        private String orderType;

        /**
         * 外部订单号
         */
        private String outOrderCode;

        /**
         * 充值记录流水号
         */
        private String rechargeCode;

        /**
         * 支付方式（微信、支付宝、现金、余额、市民卡、银联在线、银联闪付）
         */
        private String payMethod;

        /**
         * 支付方式子类
         */
        private String subPayMethod;

        /**
         * 付款时间
         */
        private LocalDateTime payDate;

        /**
         * 合作方编码
         */
        private String partnerCode;

        /**
         * 停车场编码
         */
        private String parkingLotCode;

        /**
         * 停车场名称
         */
        private String parkingLotName;

        /**
         * 停车场城市名
         */
        private String parkingLotCity;

        /**
         * 车位编号
         */
        private String parkingSpaceNumber;

        /**
         * 车牌号
         */
        private String plateNumber;

        /**
         * 卡余额
         */
        private BigDecimal cardAmount;

        /**
         * 卡号（泊车卡、市民卡、停车场卡）
         */
        private String cardNumber;

        /**
         * 过车Code
         */
        private String passRecordCode;

        /**
         * 渠道交易号
         */
        private String channelOrderId;

        /**
         * 用户在渠道的账户ID
         */
        private String openId;

        /**
         * 出账时本次停车总金额
         */
        private BigDecimal totalAmount;

        /**
         * 实际支付金额
         */
        private BigDecimal payAmount;

        /**
         * 操作员账号
         */
        private String reportAccount;

        /**
         * 开放平台ID
         */
        private String appId;

        /**
         * 活动订单号
         */
        private String activityOrderCode;

        /**
         * 活动订单金额
         */
        private BigDecimal activityOrderAmount;

        /**
         * 抵扣金额
         */
        private BigDecimal discountAmount;

        /**
         * 停车场省份
         */
        private String parkingLotProvince;

        /**
         * 停车场区域
         */
        private String parkingLotArea;

        /**
         * 抵扣时长（分钟）
         */
        private Integer discountMinute;

        /**
         * 场景字段
         */
        private String scenesType;

        /**
         * 订单核销理由
         */
        private String certRemark;

        /**
         * 支付手机号
         */
        private String mobileNumber;

        /**
         * 车牌颜色
         */
        private String plateNumberColor;
    }
}