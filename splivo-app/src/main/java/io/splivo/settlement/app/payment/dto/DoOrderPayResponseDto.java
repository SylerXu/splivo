package io.splivo.settlement.app.payment.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author Cyborg
 * @since 2026/1/24 16:53
 */
@Data
public class DoOrderPayResponseDto {


    /** 充值记录流水号 */
    private String rechargeCode;

    /** 渠道返回信息 */
    private ChannelData channelData;

    /** 渠道名 */
    private String channelName;

    /** 备注 */
    private String remark;

    /** 二维码code */
    private String qrCode;

    /** 单笔付款时返回的订单信息 */
    private Order order;

    /** 批量付款金额 */
    private BigDecimal batchOrderAmount;

    /** 批量付款笔数 */
    private Integer batchOrderCount;

    /** 批量付款状态 */
    private String batchOrderStatus;

    /** 批量付款批次号 */
    private String batchOrderCode;

    /**
     * 渠道返回信息
     */
    @Data
    @Accessors(chain = true)
    public static class ChannelData {

        /** 小程序/公众号 AppID */
        private String appId;

        /** 随机字符串 */
        private String nonceStr;

        /** 预支付包信息（JSON 字段为 package，Java 字段为 packageValue） */
        @JsonProperty("package")
        private String packageValue;

        /** 支付签名 */
        private String paySign;

        /** 签名类型 */
        private String signType;

        /** 时间戳 */
        private String timeStamp;

        /**
         * 支付宝单笔支付
         */
        private String tradeNO;
    }


    /**
     * 订单详细信息
     *
     * <p>包含完整的订单数据,包括订单基本信息、支付信息、停车场信息等。</p>
     */
    @Data
    public static class Order {

        /** 订单ID */
        private Integer orderId;

        /** 创建时间 */
        private LocalDateTime inputDate;

        /** 更新时间 */
        private LocalDateTime updateDate;

        /** 乐观锁版本号 */
        private Integer version;

        /** 用户账号编码 */
        private String userCode;

        /** 资金账户 */
        private String accountCode;

        /** 订单流水号 */
        private String orderCode;

        /** 订单总金额 */
        private BigDecimal orderAmount;

        /** 状态 */
        private String status;

        /** 计费规则ID */
        private Integer chargingRuleId;

        /** 开始时间 */
        private LocalDateTime startDate;

        /** 结束时间 */
        private LocalDateTime endDate;

        /** 备注 */
        private String remark;

        /** 停车位ID */
        private Integer parkingSpaceId;

        /** 订单类型（自助、人工、处罚） */
        private String orderType;

        /** 外部订单号 */
        private String outOrderCode;

        /** 充值记录流水号 */
        private String rechargeCode;

        /** 支付方式（微信、支付宝、现金、余额、市民卡、银联在线、银联闪付） */
        private String payMethod;

        /** 支付方式子类 */
        private String subPayMethod;

        /** 付款时间 */
        private LocalDateTime payDate;

        /** 合作方编码 */
        private String partnerCode;

        /** 停车场编码 */
        private String parkingLotCode;

        /** 停车场名称 */
        private String parkingLotName;

        /** 停车场城市名 */
        private String parkingLotCity;

        /** 车位编号 */
        private String parkingSpaceNumber;

        /** 车牌号 */
        private String plateNumber;

        /** 卡余额 */
        private BigDecimal cardAmount;

        /** 卡号（泊车卡、市民卡、停车场卡） */
        private String cardNumber;

        /** 过车Code */
        private String passRecordCode;

        /** 渠道交易号 */
        private String channelOrderId;

        /** 用户在渠道的账户ID */
        private String openId;

        /** 出账时本次停车总金额 */
        private BigDecimal totalAmount;

        /** 实际支付金额 */
        private BigDecimal payAmount;

        /** 操作员账号 */
        private String reportAccount;

        /** 开放平台ID */
        private String appId;

        /** 活动订单号 */
        private String activityOrderCode;

        /** 活动订单金额 */
        private BigDecimal activityOrderAmount;

        /** 抵扣金额 */
        private BigDecimal discountAmount;

        /** 停车场省份 */
        private String parkingLotProvince;

        /** 停车场区域 */
        private String parkingLotArea;

        /** 抵扣时长（分钟） */
        private Integer discountMinute;

        /** 场景字段 */
        private String scenesType;

        /** 订单核销理由 */
        private String certRemark;

        /** 支付手机号 */
        private String mobileNumber;

        /** 车牌颜色 */
        private String plateNumberColor;
    }
}
