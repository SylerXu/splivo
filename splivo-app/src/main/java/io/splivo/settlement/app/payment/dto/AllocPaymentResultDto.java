package io.splivo.settlement.app.payment.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import io.splivo.settlement.common.enums.AllocPayTypeEnum;
import lombok.Builder;
import lombok.Data;

/**
 * 分账支付结果DTO（应用层输出）
 * <p>
 * 封装分账支付流程的最终结果，用于Application层向Facade层传递数据。
 * </p>
 *
 * @author Cyborg
 * @since 2025/11/20
 */
@Data
@Builder
public class AllocPaymentResultDto {

    /**
     * 批次编号
     */
    private String sourceBatchCode;

    /**
     * 分账支付类型：SINGLE_RECHARGE_PAY（单笔）或 MULTI_RECHARGE_PAY（批量）
     */
    private AllocPayTypeEnum allocPayType;

    /**
     * 单笔支付结果
     */
    private SinglePayResult singlePayResult;

    /**
     * 批量支付结果
     */
    private MultiPayResult multiPayResult;

    /**
     * 分账订单总数量
     */
    private Integer allocOrderCount;

    /**
     * 分账明细总数量
     */
    private Integer allocOrderItemCount;

    /**
     * 单笔支付结果
     */
    @Data
    @Builder
    public static class SinglePayResult {
        /**
         * 外部订单编码
         */
        private String outOrderCode;

        /**
         * 渠道名称
         */
        private String channelName;

        /**
         * 渠道数据
         */
        private ChannelData channelData;

        /**
         * 订单信息
         */
        private OrderInfo orderInfo;
    }

    /**
     * 批量支付结果
     */
    @Data
    @Builder
    public static class MultiPayResult {
        /**
         * 批次充值编码
         */
        private String batchRechargeCode;

        /**
         * 渠道名称
         */
        private String channelName;

        /**
         * 渠道数据
         */
        private ChannelData channelData;
    }

    /**
     * 渠道数据（兼容单笔和批量支付）
     */
    @Data
    @Builder
    public static class ChannelData {
        /**
         * 批量支付：批次充值编码
         */
        private String batchRechargeCode;

        /**
         * 批量支付：用户编码
         */
        private String userCode;

        /**
         * 批量支付：账户编码
         */
        private String accountCode;

        /**
         * 批量支付：支付方式
         */
        private String payMethod;

        /**
         * 批量支付：子支付方式
         */
        private String subPayMethod;

        /**
         * 批量支付：开放平台ID
         */
        private String openId;

        /**
         * 批量支付：应用名称
         */
        private String appName;

        /**
         * 批量支付：渠道机构名称
         */
        private String channelOrgName;

        /**
         * 批量支付：是否需要发送重定向
         */
        private String needSendRedirect;

        /**
         * 批量支付：重定向路径
         */
        private String redirectPath;

        /**
         * 批量支付：合作伙伴编码
         */
        private String partnerCode;

        /**
         * 批量支付：充值项目列表
         */
        private List<?> rechargeItemList;

        /**
         * 单笔支付：外部订单编码
         */
        private String outOrderCode;

        /**
         * 单笔支付：渠道名称
         */
        private String channelName;

        /**
         * 微信小程序/公众号AppID（单笔支付和批量支付时都可能存在）
         */
        private String appId;

        /**
         * 微信随机字符串（单笔支付和批量支付时都可能存在）
         */
        private String nonceStr;

        /**
         * 微信预支付包信息（单笔支付和批量支付时都可能存在）
         */
        private String packageValue;

        /**
         * 微信支付签名（单笔支付和批量支付时都可能存在）
         */
        private String paySign;

        /**
         * 微信签名类型（单笔支付和批量支付时都可能存在）
         */
        private String signType;

        /**
         * 微信时间戳（单笔支付和批量支付时都可能存在）
         */
        private String timeStamp;

        /**
         * 支付宝交易号（单笔支付和批量支付时都可能存在）
         */
        private String tradeNO;

        /**
         * 批量支付：支付宝并笔支付链接URL（H5场景）
         */
        private String alipayWapUrl;

        /**
         * 批量支付：微信预支付ID（微信并笔支付时返回）
         */
        private String prepayId;

        /**
         * single_order\merge_order
         */
        private String bizType;
    }

    /**
     * 订单信息（单笔支付时存在）
     */
    @Data
    @Builder
    public static class OrderInfo {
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