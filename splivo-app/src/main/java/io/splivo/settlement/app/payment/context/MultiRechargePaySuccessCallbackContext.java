package io.splivo.settlement.app.payment.context;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import lombok.Data;

/**
 * 合并充值支付成功回调上下文
 * <p>
 * 封装合并充值支付成功回调处理所需的所有上下文信息，
 * 包括充值列表和关联的订单信息。
 * </p>
 * <p>
 * 用于合并支付场景，每个分账订单对应一个充值记录。
 * </p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Data
public class MultiRechargePaySuccessCallbackContext {

    /**
     * 充值列表
     */
    private List<Recharge> rechargeList;

    /**
     * 源批次订单信息
     */
    private Order sourceBatchOrder;

    /**
     * 充值信息记录类
     * <p>
     * 包含订单基础信息以及充值特有的扩展信息，用于完整描述一次充值行为的相关数据。
     */
    @Data
    public static class Recharge {

        /**
         * 业主编号
         */
        private String partnerCode;

        /**
         * 订单编码
         */
        private String orderCode;

        /**
         * 充值编码
         */
        private String rechargeCode;

        /**
         * 渠道订单ID
         */
        private String channelOrderId;

        /**
         * 渠道订单机构名称
         */
        private String channelOrgName;

        /**
         * 渠道订单日期
         */
        private LocalDateTime channelOrderDate;
    }

    /**
     * 订单信息记录类
     * <p>
     * 包含订单的所有基础信息，用于描述与充值相关联的订单完整数据。
     */
    @Data
    public static class Order {

        /**
         * 订单ID
         */
        private Integer orderId;

        /**
         * 录入日期
         */
        private Date inputDate;

        /**
         * 更新日期
         */
        private Date updateDate;

        /**
         * 版本
         */
        private Integer version;

        /**
         * 用户编码
         */
        private String userCode;

        /**
         * 账户编码
         */
        private String accountCode;

        /**
         * 订单编码
         */
        private String orderCode;

        /**
         * 订单金额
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
         * 开始日期
         */
        private Date startDate;

        /**
         * 结束日期
         */
        private Date endDate;

        /**
         * 备注
         */
        private String remark;

        /**
         * 停车位ID
         */
        private Integer parkingSpaceId;

        /**
         * 订单类型
         */
        private String orderType;

        /**
         * 外部订单编码
         */
        private String outOrderCode;

        /**
         * 充值编码
         */
        private String rechargeCode;

        /**
         * 支付方式
         */
        private String payMethod;

        /**
         * 子支付方式
         */
        private String subPayMethod;

        /**
         * 支付日期
         */
        private Date payDate;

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
         * 停车场城市
         */
        private String parkingLotCity;

        /**
         * 停车位编号
         */
        private String parkingSpaceNumber;

        /**
         * 车牌号
         */
        private String plateNumber;

        /**
         * 卡金额
         */
        private BigDecimal cardAmount;

        /**
         * 卡号
         */
        private String cardNumber;

        /**
         * 通行记录编码
         */
        private String passRecordCode;

        /**
         * 渠道订单ID
         */
        private String channelOrderId;

        /**
         * OpenID
         */
        private String openId;

        /**
         * 总金额
         */
        private BigDecimal totalAmount;

        /**
         * 支付金额
         */
        private BigDecimal payAmount;

        /**
         * 报表账户
         */
        private String reportAccount;

        /**
         * 应用ID
         */
        private String appId;

        /**
         * 活动订单编码
         */
        private String activityOrderCode;

        /**
         * 活动订单金额
         */
        private BigDecimal activityOrderAmount;

        /**
         * 优惠金额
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
         * 优惠分钟数
         */
        private Integer discountMinute;

        /**
         * 场景类型
         */
        private String scenesType;

        /**
         * 凭证备注
         */
        private String certRemark;

        /**
         * 手机号码
         */
        private String mobileNumber;

        /**
         * 车牌颜色
         */
        private String plateNumberColor;
    }
}
