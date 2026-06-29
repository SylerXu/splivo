package io.splivo.settlement.adapter.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.splivo.settlement.common.enums.AllocPayTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 分账订单创建和支付响应V2
 * <p>
 * V2版本支持单笔和批量支付两种方式的响应
 * 兼容两种支付方式的不同返回结构
 * </p>
 *
 * @author Cyborg
 * @since 2025/10/22
 */
@Data
@Accessors(chain = true)
@Schema(description = "分账订单创建和支付响应V2")
public class AllocOrderCreateAndPayResponseV2 {

    @Schema(description = "分账支付类型", example = "SINGLE_RECHARGE_PAY")
    private AllocPayTypeEnum allocPayType;

    @Schema(description = "批次编号", example = "BATCH_20251022001")
    private String sourceBatchCode;

    @Schema(description = "支付记录的唯一编码（批量支付时返回）", example = "RC_20251022_005")
    private String batchRechargeCode;

    @Schema(description = "外部订单编码（单笔支付时返回）", example = "OUT_ORDER_20251022_001")
    private String outOrderCode;

    @Schema(description = "渠道名称", example = "支付宝")
    private String channelName;

    @Schema(description = "渠道数据（包含支付参数）")
    private ChannelData channelData;

    @Schema(description = "分账订单总数量", example = "2")
    private Integer allocOrderCount;

    @Schema(description = "分账明细总数量", example = "6")
    private Integer allocOrderItemCount;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "备注信息", example = "用户扫码支付")
    private String remark;

    @Schema(description = "支付二维码的内容/链接 (当需要生成二维码时返回)", example = "weixin://wxpay/bizpayurl?pr=aBCdeFg")
    private String qrCode;

    @Schema(description = "单笔支付订单")
    private Order order;

    /**
     * 渠道数据内部类（兼容单笔和批量支付）
     */
    @Data
    @Accessors(chain = true)
    @Schema(description = "渠道数据")
    public static class ChannelData {

        @Schema(description = "批量充值编码（批量支付时返回）")
        private String batchRechargeCode;

        @Schema(description = "外部订单编码（单笔支付时返回）")
        private String outOrderCode;

        @Schema(description = "渠道名称")
        private String channelName;

        @Schema(description = "用户编码")
        private String userCode;

        @Schema(description = "账户编码")
        private String accountCode;

        @Schema(description = "支付方式")
        private String payMethod;

        @Schema(description = "子支付方式")
        private String subPayMethod;

        @Schema(description = "开放平台ID")
        private String openId;

        @Schema(description = "应用名称")
        private String appName;

        @Schema(description = "渠道机构名称")
        private String channelOrgName;

        @Schema(description = "是否需要发送重定向")
        private String needSendRedirect;

        @Schema(description = "重定向路径")
        private String redirectPath;

        @Schema(description = "合作伙伴编码")
        private String partnerCode;

        @Schema(description = "充值项目列表（批量支付时返回）")
        private List<?> rechargeItemList;

        // -------- 微信支付参数（单笔和批量支付都可能存在） --------

        @Schema(description = "微信小程序/公众号AppID（微信支付时存在）")
        private String appId;

        @Schema(description = "微信随机字符串（微信支付时存在）")
        private String nonceStr;

        @Schema(description = "微信预支付包信息（微信支付时存在，JSON字段为package）")
        @JsonProperty("package")
        private String packageValue;

        @Schema(description = "微信支付签名（微信支付时存在）")
        private String paySign;

        @Schema(description = "微信签名类型（微信支付时存在）")
        private String signType;

        @Schema(description = "微信时间戳（微信支付时存在）")
        private String timeStamp;

        // -------- 支付宝参数 --------

        @Schema(description = "支付宝交易号")
        private String tradeNO;

        @Schema(description = "支付宝并笔支付链接URL（H5场景，批量支付时存在）")
        private String alipayWapUrl;

        // -------- 微信并笔支付参数 --------

        @Schema(description = "微信预支付ID（微信并笔支付时存在）")
        @JsonProperty("prepay_id")
        private String prepayId;

        @Schema(description = "业务类型（单笔支付返回single_order，批量支付返回merge_order）")
        private String bizType;
    }


    /**
     * 渠道数据
     */
    @Data
    @Accessors(chain = true)
    @Schema(description = "单笔支付订单")
    public static class Order {

        @Schema(description = "订单ID")
        private Integer orderId;

        @Schema(description = "创建时间")
        private LocalDateTime inputDate;

        @Schema(description = "更新时间")
        private LocalDateTime updateDate;

        @Schema(description = "乐观锁版本号")
        private Integer version;

        @Schema(description = "用户账号编码")
        private String userCode;

        @Schema(description = "资金账户")
        private String accountCode;

        @Schema(description = "订单流水号")
        private String orderCode;

        @Schema(description = "订单总金额")
        private BigDecimal orderAmount;

        @Schema(description = "状态")
        private String status;

        @Schema(description = "计费规则ID")
        private Integer chargingRuleId;

        @Schema(description = "开始时间")
        private LocalDateTime startDate;

        @Schema(description = "结束时间")
        private LocalDateTime endDate;

        @Schema(description = "备注")
        private String remark;

        @Schema(description = "停车位ID")
        private Integer parkingSpaceId;

        @Schema(description = "订单类型（自助、人工、处罚）")
        private String orderType;

        @Schema(description = "外部订单号")
        private String outOrderCode;

        @Schema(description = "充值记录流水号")
        private String rechargeCode;

        @Schema(description = "支付方式（微信、支付宝、现金、余额、市民卡、银联在线、银联闪付）")
        private String payMethod;

        @Schema(description = "支付方式子类")
        private String subPayMethod;

        @Schema(description = "付款时间")
        private LocalDateTime payDate;

        @Schema(description = "合作方编码")
        private String partnerCode;

        @Schema(description = "停车场编码")
        private String parkingLotCode;

        @Schema(description = "停车场名称")
        private String parkingLotName;

        @Schema(description = "停车场城市名")
        private String parkingLotCity;

        @Schema(description = "车位编号")
        private String parkingSpaceNumber;

        @Schema(description = "车牌号")
        private String plateNumber;

        @Schema(description = "卡余额")
        private BigDecimal cardAmount;

        @Schema(description = "卡号（泊车卡、市民卡、停车场卡）")
        private String cardNumber;

        @Schema(description = "过车Code")
        private String passRecordCode;

        @Schema(description = "渠道交易号")
        private String channelOrderId;

        @Schema(description = "用户在渠道的账户ID")
        private String openId;

        @Schema(description = "出账时本次停车总金额")
        private BigDecimal totalAmount;

        @Schema(description = "实际支付金额")
        private BigDecimal payAmount;

        @Schema(description = "操作员账号")
        private String reportAccount;

        @Schema(description = "开放平台ID")
        private String appId;

        @Schema(description = "活动订单号")
        private String activityOrderCode;

        @Schema(description = "活动订单金额")
        private BigDecimal activityOrderAmount;

        @Schema(description = "抵扣金额")
        private BigDecimal discountAmount;

        @Schema(description = "停车场省份")
        private String parkingLotProvince;

        @Schema(description = "停车场区域")
        private String parkingLotArea;

        @Schema(description = "抵扣时长（分钟）")
        private Integer discountMinute;

        @Schema(description = "场景字段")
        private String scenesType;

        @Schema(description = "订单核销理由")
        private String certRemark;

        @Schema(description = "支付手机号")
        private String mobileNumber;

        @Schema(description = "车牌颜色")
        private String plateNumberColor;
    }
}
