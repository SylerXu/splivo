package io.splivo.settlement.adapter.request;

import java.math.BigDecimal;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 分账订单创建和支付请求V2
 *
 * <p>用于创建分账订单并立即发起支付的请求对象,V2版本支持更灵活的支付方式配置。</p>
 *
 * <p>业务流程：</p>
 * <ol>
 *   <li>创建分账订单（根据分账规则拆分订单金额）</li>
 *   <li>根据loginType和userAgent自动识别支付方式</li>
 *   <li>查询支付渠道配置</li>
 *   <li>调用批量充值接口发起支付</li>
 *   <li>返回支付凭证信息</li>
 * </ol>
 *
 * <p>JSON请求示例：</p>
 * <pre>{@code
 * {
 *   "sourceBatchCode": "BATCH_20251023_001",
 *   "initiatorPartnerCode": "24042310013124140",
 *   "bizType": 1,
 *   "bizCode": "222",
 *   "userCode": "24032209562121043",
 *   "accountCode": "25072218181220941",
 *   "openId": "oXlRX5W2vSQRwXrbrpDrGfiFdons",
 *   "appId": "wx0b8cb4b53c76f2c1",
 *   "plateNumber": "浙J88888",
 *   "loginType": "applet_wx",
 *   "allocOrderCreateItemList": [
 *     {
 *       "sourceOrderCode": "ORDER_001_G6_ALIPAY",
 *       "sourcePartnerCode": "23030216265020445",
 *       "orderAmount": 10000.00
 *     },
 *     {
 *       "sourceOrderCode": "ORDER_001_G6_WECHAT",
 *       "sourcePartnerCode": "23030216265020445",
 *       "orderAmount": 10000.00
 *     },
 *     {
 *       "sourceOrderCode": "ORDER_002_G9_ALIPAY",
 *       "sourcePartnerCode": "23071915480320335",
 *       "orderAmount": 10000.00
 *     },
 *     {
 *       "sourceOrderCode": "ORDER_002_G9_WECHAT",
 *       "sourcePartnerCode": "23071915480320335",
 *       "orderAmount": 10000.00
 *     }
 *   ]
 * }
 * }</pre>
 *
 * <p>使用场景：</p>
 * <ul>
 *   <li>用户在小程序中下单后立即支付</li>
 *   <li>批量订单合并支付场景</li>
 *   <li>需要自动识别支付方式的场景</li>
 * </ul>
 *
 * <p>注意事项：</p>
 * <ul>
 *   <li>loginType和userAgent用于自动识别支付方式,小程序场景下userAgent可以为空</li>
 *   <li>partnerCode为支付路由方编码,用于选择支付渠道</li>
 *   <li>allocOrderCreateItemList至少包含一个订单项</li>
 * </ul>
 *
 * @author Cyborg
 * @since 2025/10/22 12:24
 */
@Data
@Accessors(chain = true)
@Schema(description = "分账订单创建和支付请求V2")
public class AllocOrderCreateAndPayRequestV2 {

    /**
     * 订单来源的批次编号
     */
    @NotBlank(message = "批次编号不能为空")
    @Schema(description = "订单来源的批次编号", example = "BATCH_20251022001", requiredMode = Schema.RequiredMode.REQUIRED)
    private String sourceBatchCode;

    /**
     * 支付发起方编码
     */
    @Schema(description = "支付发起方编码", example = "ALIPAY", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String initiatorPartnerCode;

    /**
     * 创建方编码
     */
    @Schema(description = "创建方编码", example = "CREATE_PARTNER_001", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String createPartnerCode;

    /**
     * 分账入口编码
     */
    @Schema(description = "分账入口编码，如 PARK、ETC、MP、MINI_APP、SMS、API", example = "MP", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String allocEntryCode;

    /**
     * 业务类型
     */
    @NotNull(message = "业务类型不能为空")
    @Schema(description = "业务类型：1-联合追缴，2-包月", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer bizType;

    /**
     * 业务编码
     */
    @NotBlank(message = "业务编码不能为空")
    @Schema(description = "业务编码", example = "WL_JOINT_RECOVERY_20251021", requiredMode = Schema.RequiredMode.REQUIRED)
    private String bizCode;

    /**
     * (可选)
     * 用户代码
     * 用于唯一标识系统中的一个用户
     */
    @Schema(description = "用户代码", example = "24032209562121043")
    private String userCode;

    /**
     * (可选)
     * 账户代码
     * 用于标识一个账户，可能与用户代码不同，因为一个用户可以有多个账户
     */
    @Schema(description = "账户代码", example = "25072218181220941")
    private String accountCode;

    /**
     * (可选)
     * 车牌号
     * 记录车辆的车牌号码，用于车辆识别和管理
     */
    @Schema(description = "车牌号", example = "浙J88888")
    private String plateNumber;

    /**
     * (可选)
     * 用户开放ID
     * 用户在特定应用下的唯一标识，例如微信的OpenID
     */
    @Schema(description = "用户开放ID", example = "oXlRX5W2vSQRwXrbrpDrGfiFdons")
    private String openId;

    /**
     * 登录类型
     */
    @NotBlank(message = "登录类型不可空")
    @Schema(description = "登录类型", example = "applet_wx | applet_ali | h5", requiredMode = Schema.RequiredMode.REQUIRED)
    private String loginType;

    /**
     * (可选)
     * User-Agent
     */
    @Schema(description = "User-Agent", example = "wx | alipay")
    private String userAgent;

    /**
     * 分账订单创建项列表
     */
    @NotEmpty(message = "分账订单创建项列表不能为空")
    @Valid
    @Schema(description = "分账订单创建项列表", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<AllocOrderCreateItem> allocOrderCreateItemList;


    /**
     * 分账订单创建项
     */
    @Data
    @Accessors(chain = true)
    @Schema(description = "分账订单创建项")
    public static class AllocOrderCreateItem {

        /**
         * 订单来源方订单编号
         */
        @NotBlank(message = "订单编号不能为空")
        @Schema(description = "订单来源方订单编号", example = "ORDER_001_20251022143001", requiredMode = Schema.RequiredMode.REQUIRED)
        private String sourceOrderCode;

        /**
         * 源订单来源号（sourcePartnerCode）
         */
        @NotBlank(message = "源订单来源号不能为空")
        @Schema(description = "源订单来源号", example = "MWPARK_APP", requiredMode = Schema.RequiredMode.REQUIRED)
        private String sourcePartnerCode;

        /**
         * 订单金额
         */
        @NotNull(message = "订单金额不能为空")
        @Positive(message = "订单金额必须大于0")
        @Schema(description = "订单金额，单位：元", example = "10000.00", requiredMode = Schema.RequiredMode.REQUIRED)
        private BigDecimal orderAmount;
    }
}
