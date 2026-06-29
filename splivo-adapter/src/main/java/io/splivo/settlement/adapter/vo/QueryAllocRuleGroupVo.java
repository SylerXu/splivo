package io.splivo.settlement.adapter.vo;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 查询分账规则组VO（四层嵌套结构）
 * <p>
 * 四层结构：支付发起方 → 订单来源方 → 分账方 → 分账规则项
 * 使用 record 实现不可变响应对象
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/28
 */
@Schema(description = "查询分账规则组VO")
public record QueryAllocRuleGroupVo(

        @Schema(description = "业务类型", example = "1")
        Integer bizType,

        @Schema(description = "业务类型名称", example = "联合追缴")
        String bizTypeName,

        @Schema(description = "业务名称", example = "物理网络追缴")
        String bizName,

        @Schema(description = "业务编码", example = "WLWL")
        String bizCode,

        @Schema(description = "分组编码", example = "GROUP_JLZZ_WLLT_20250120_001")
        String groupCode,

        @Schema(description = "创建方伙伴编码", example = "CREATE_001")
        String createPartnerCode,

        @Schema(description = "创建方伙伴名称", example = "创建方A")
        String createPartnerName,

        @Schema(description = "支付发起方列表")
        List<InitiatorPartner> initiatorPartnerList
) {

    /**
     * 支付发起方（第1层）
     */
    @Schema(description = "支付发起方")
    public record InitiatorPartner(

            @Schema(description = "支付发起方编码", example = "INITIATOR_001")
            String initiatorPartnerCode,

            @Schema(description = "支付发起方名称", example = "支付发起方A")
            String initiatorPartnerName,

            @Schema(description = "订单来源方列表")
            List<SourcePartner> sourcePartnerList
    ) {
    }

    /**
     * 订单来源方（第2层）
     */
    @Schema(description = "订单来源方")
    public record SourcePartner(

            @Schema(description = "订单来源方编码", example = "SOURCE_001")
            String sourcePartnerCode,

            @Schema(description = "订单来源方名称", example = "来源方A")
            String sourcePartnerName,

            @Schema(description = "分账方列表")
            List<AllocPartner> allocPartnerList
    ) {
    }

    /**
     * 分账方（第3层）
     */
    @Schema(description = "分账方")
    public record AllocPartner(

            @Schema(description = "分账方编码", example = "ALLOC_001")
            String allocPartnerCode,

            @Schema(description = "分账方名称", example = "分账方A")
            String allocPartnerName,

            @Schema(description = "分账类型", example = "1", allowableValues = {"1", "2"})
            Integer allocType,

            @Schema(description = "分账类型名称", example = "线上分账")
            String allocTypeName,

            @Schema(description = "分账规则项列表")
            List<AllocRuleItem> allocRuleItemList
    ) {
    }

    /**
     * 分账规则项（第4层）
     */
    @Schema(description = "分账规则项")
    public record AllocRuleItem(

            @Schema(description = "规则编码", example = "RULE_20251026001")
            String ruleCode,

            @Schema(description = "受账方伙伴编码", example = "ACQUIRED_001")
            String acquiredPartnerCode,

            @Schema(description = "受账方伙伴名称", example = "受账方A")
            String acquiredPartnerName,

            @Schema(description = "受账商户编码", example = "MERCHANT_001")
            String acquiredMerchantCode,

            @Schema(description = "受账商户名称", example = "商户A")
            String acquiredMerchantName,

            @Schema(description = "受账渠道组织", example = "ALIPAY")
            String acquiredChannelOrg,

            @Schema(description = "分账比例", example = "0.15")
            String allocRatio
    ) {
    }
}
