package io.splivo.settlement.domain.rule.value;

import java.math.BigDecimal;
import java.util.List;

/**
 * 分账规则扁平化项（领域层值对象）
 * <p>
 * 将三层嵌套结构（支付发起方 -> 订单来源方 -> 分账方）扁平化后的数据结构
 * </p>
 *
 * @param initiatorPartnerCode 支付发起方编码
 * @param initiatorPartnerName 支付发起方名称
 * @param sourcePartnerCode 订单来源方编码
 * @param sourcePartnerName 订单来源方名称
 * @param allocType 分账类型
 * @param allocPartnerCode 分账方编码
 * @param allocPartnerName 分账方名称
 * @param allocRuleItemList 分账规则项列表
 * @author Cyborg
 * @since 2025/11/28
 */
public record AllocRuleFlattenedItem(
        String initiatorPartnerCode,
        String initiatorPartnerName,
        String sourcePartnerCode,
        String sourcePartnerName,
        Integer allocType,
        String allocPartnerCode,
        String allocPartnerName,
        List<AllocRuleItem> allocRuleItemList
) {
    /**
     * 分账规则项（领域层值对象）
     *
     * @param acquiredPartnerCode 收单方公司编码
     * @param acquiredPartnerName 收单方公司名称
     * @param acquiredMerchantCode 收单方商户编码
     * @param acquiredMerchantName 收单方商户名称
     * @param acquiredChannelOrg 收单渠道机构
     * @param allocRatio 分账比例
     */
    public record AllocRuleItem(
            String acquiredPartnerCode,
            String acquiredPartnerName,
            String acquiredMerchantCode,
            String acquiredMerchantName,
            String acquiredChannelOrg,
            BigDecimal allocRatio
    ) {
    }
}

