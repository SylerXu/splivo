package io.splivo.settlement.adapter.request;

import java.math.BigDecimal;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

/**
 * 编辑支付发起方分账规则请求
 * <p>
 * 用于编辑支付发起方分账规则，参数结构与EditAllocRuleRequestV2保持一致
 * 支持多层级的分账关系配置：支付发起方 -> 订单来源方 -> 分账方 -> 收单方
 * </p>
 *
 * @param bizType 业务类型：1-联合追缴，2-包月
 * @param bizName 业务名称
 * @param bizCode 业务编码：联合追缴的库ID或车场编号
 * @param groupCode 分组编码，用于对分账规则进行分组管理
 * @param createPartnerCode 分账规则创建方编码
 * @param createPartnerName 分账规则创建方名称
 * @param initiatorPartnerList 支付发起方列表
 * @param enableFlag 启用标识：true-启用，false-禁用
 * @author Cyborg
 * @since 2025/11/28 14:33
 */
@Schema(description = "编辑支付发起方分账规则请求")
public record EditInitiatorAllocRuleRequest(
        @NotNull(message = "业务类型不能为空")
        @Schema(description = "业务类型：1-联合追缴，2-包月", example = "1", allowableValues = {"1", "2"})
        Integer bizType,

        @NotBlank(message = "业务名称不能为空")
        @Schema(description = "业务名称", example = "温岭联合追缴")
        String bizName,

        @NotBlank(message = "业务编码不能为空")
        @Schema(description = "业务编码：联合追缴的库ID或车场编号", example = "BIZ_001")
        String bizCode,

        @NotBlank(message = "分组编码不能为空")
        @Schema(description = "分组编码，用于对分账规则进行分组管理", example = "GROUP_001")
        String groupCode,

        @NotBlank(message = "创建方编码不能为空")
        @Schema(description = "分账规则创建方编码", example = "CREATE_PARTNER_001")
        String createPartnerCode,

        @NotBlank(message = "创建方名称不能为空")
        @Schema(description = "分账规则创建方名称", example = "规则创建方")
        String createPartnerName,

        @NotEmpty(message = "支付发起方列表不能为空")
        @Valid
        @Schema(description = "支付发起方列表")
        List<InitiatorPartner> initiatorPartnerList,

        @NotNull(message = "启用标识不能为空")
        @Schema(description = "启用标识：true-启用，false-禁用", example = "true")
        Boolean enableFlag
) {

    /**
     * 支付发起方信息
     *
     * @param initiatorPartnerCode 支付发起方编码
     * @param initiatorPartnerName 支付发起方名称
     * @param sourcePartnerList 订单来源方列表
     */
    public record InitiatorPartner(
            @NotBlank(message = "支付发起方编码不能为空")
            @Schema(description = "支付发起方编码", example = "INITIATOR_001")
            String initiatorPartnerCode,

            @NotBlank(message = "支付发起方名称不能为空")
            @Schema(description = "支付发起方名称", example = "支付发起方")
            String initiatorPartnerName,

            @NotEmpty(message = "订单来源方列表不能为空")
            @Valid
            @Schema(description = "订单来源方列表")
            List<SourcePartner> sourcePartnerList
    ) {
    }

    /**
     * 订单来源方信息
     *
     * @param sourcePartnerCode 订单来源方编码
     * @param sourcePartnerName 订单来源方名称
     * @param allocPartnerList 分账方列表
     */
    public record SourcePartner(
            @NotBlank(message = "订单来源方编码不能为空")
            @Schema(description = "订单来源方编码，标识订单的来源渠道", example = "MWPARK_APP")
            String sourcePartnerCode,

            @NotBlank(message = "订单来源方名称不能为空")
            @Schema(description = "订单来源方名称", example = "咪网停车APP")
            String sourcePartnerName,

            @NotEmpty(message = "分账方列表不能为空")
            @Valid
            @Schema(description = "分账方列表，配置该订单来源方下的所有分账方及其分账规则")
            List<AllocPartner> allocPartnerList
    ) {
    }

    /**
     * 分账方信息
     *
     * @param allocType 分账类型：1-线上分账，2-线下分账
     * @param allocPartnerCode 分账方公司编码
     * @param allocPartnerName 分账方公司名称
     * @param allocRuleItemList 分账规则项列表
     */
    public record AllocPartner(
            @NotNull(message = "分账类型不能为空")
            @Schema(description = "分账类型：1-线上，2-线下", example = "2", allowableValues = {"1", "2"})
            Integer allocType,

            @NotBlank(message = "分账方公司编码不能为空")
            @Schema(description = "分账方公司编码", example = "PARTNER_001")
            String allocPartnerCode,

            @NotBlank(message = "分账方公司名称不能为空")
            @Schema(description = "分账方公司名称", example = "咪网科技有限公司")
            String allocPartnerName,

            @NotEmpty(message = "分账规则项不能为空")
            @Valid
            @Schema(description = "分账规则项列表，定义该分账方下的收单方信息及分账比例（注意：所有分账比例相加必须等于1.0000）")
            List<AllocRuleItem> allocRuleItemList
    ) {
    }

    /**
     * 分账规则项
     *
     * @param acquiredPartnerCode 收单方公司编码
     * @param acquiredPartnerName 收单方公司名称
     * @param acquiredMerchantCode 收单方商户编码
     * @param acquiredMerchantName 收单方商户名称
     * @param acquiredChannelOrg 收单渠道机构，如：ALIPAY-支付宝，WECHAT-微信支付
     * @param allocRatio 分账比例（百分制，精确到小数点后4位，取值范围：0.0000 ~ 1.0000）
     */
    public record AllocRuleItem(
            @NotBlank(message = "收单方公司编码不能为空")
            @Schema(description = "收单方公司编码", example = "ACQUIRED_PARTNER_001")
            String acquiredPartnerCode,

            @NotBlank(message = "收单方公司名称不能为空")
            @Schema(description = "收单方公司名称", example = "收单方公司")
            String acquiredPartnerName,

            @NotBlank(message = "收单方商户编码不能为空")
            @Schema(description = "收单方商户编码", example = "ACQUIRED_MERCHANT_001")
            String acquiredMerchantCode,

            @NotBlank(message = "收单方商户名称不能为空")
            @Schema(description = "收单方商户名称", example = "收单方商户")
            String acquiredMerchantName,

            @NotBlank(message = "收单渠道机构不能为空")
            @Schema(description = "收单渠道机构，如：ALIPAY-支付宝，WECHAT-微信支付", example = "ALIPAY")
            String acquiredChannelOrg,

            @NotNull(message = "分账比例不能为空")
            @Schema(description = "分账比例（百分制，精确到小数点后4位，取值范围：0.0000 ~ 1.0000），同一分账方下所有分账比例相加必须等于1.0000",
                    example = "0.7000",
                    pattern = "^(0(\\.\\d{1,4})?|1(\\.0{1,4})?)$")
            BigDecimal allocRatio
    ) {
    }
}
