package io.splivo.settlement.domain.rule.value;

/**
 * 分账规则基础信息（领域层值对象）
 * <p>
 * 包含分账规则的共性信息，用于生成分账规则实体
 * </p>
 *
 * @param bizType 业务类型
 * @param bizName 业务名称
 * @param bizCode 业务编码
 * @param createPartnerCode 创建方编码
 * @param createPartnerName 创建方名称
 * @author Cyborg
 * @since 2025/11/28
 */
public record AllocRuleBaseInfo(
        Integer bizType,
        String bizName,
        String bizCode,
        String createPartnerCode,
        String createPartnerName
) {
}

