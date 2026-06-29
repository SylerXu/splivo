package io.splivo.settlement.domain.rule.value;

import io.splivo.settlement.common.util.JacksonUtils;
import io.splivo.settlement.common.util.UUIDUtils;

/**
 * 分账规则领域实体
 * <p>
 * 领域层的值对象，不包含持久化注解，纯粹的业务对象
 * </p>
 *
 * @param ruleCode 规则编码
 * @param bizType 业务类型
 * @param bizName 业务名称
 * @param allocType 分配类型
 * @param groupCode 分组编码
 * @param initiatorPartnerCode 发起方伙伴编码
 * @param initiatorPartnerName 发起方伙伴名称
 * @param createPartnerCode 创建方伙伴编码
 * @param createPartnerName 创建方伙伴名称
 * @param sourcePartnerCode 支付来源方编码
 * @param sourcePartnerName 支付来源方名称
 * @param allocPartnerCode 分账主体方编码
 * @param allocPartnerName 分账主体方名称
 * @param bizCode 业务编码
 * @param ruleConfig 规则配置(JSON格式)
 * @param enableFlag 启用标志
 * @author Cyborg
 * @since 2025/11/28
 */
public record AllocRuleEntity(
        String ruleCode,
        Integer bizType,
        String bizName,
        Integer allocType,
        String groupCode,
        String initiatorPartnerCode,
        String initiatorPartnerName,
        String createPartnerCode,
        String createPartnerName,
        String sourcePartnerCode,
        String sourcePartnerName,
        String allocPartnerCode,
        String allocPartnerName,
        String bizCode,
        String ruleConfig,
        Integer enableFlag
) {

    /**
     * 从扁平化规则项构造领域实体
     * <p>
     * ruleConfig 以 JSON 数组形式保存该分账方下所有收单商户信息
     * </p>
     */
    public static AllocRuleEntity from(AllocRuleFlattenedItem item, String groupCode,
            AllocRuleBaseInfo baseInfo, Integer enableFlag) {
        // ruleConfig = [{"acquiredPartnerCode":"xxx", "acquiredMerchantCode":"xxx", "allocRatio":0.5, ...}, ...]
        var ruleConfig = JacksonUtils.toJson(item.allocRuleItemList());
        return new AllocRuleEntity(
                UUIDUtils.createByTimestamp(),
                baseInfo.bizType(),
                baseInfo.bizName(),
                item.allocType(),
                groupCode,
                item.initiatorPartnerCode(),
                item.initiatorPartnerName(),
                baseInfo.createPartnerCode(),
                baseInfo.createPartnerName(),
                item.sourcePartnerCode(),
                item.sourcePartnerName(),
                item.allocPartnerCode(),
                item.allocPartnerName(),
                baseInfo.bizCode(),
                ruleConfig,
                enableFlag
        );
    }
}

