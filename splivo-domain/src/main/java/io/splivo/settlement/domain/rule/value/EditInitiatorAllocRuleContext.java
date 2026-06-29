package io.splivo.settlement.domain.rule.value;

import java.time.LocalDateTime;
import java.util.List;


/**
 * 编辑支付发起方分账规则上下文（领域层上下文）
 * <p>
 * 封装编辑场景下的所有领域数据，统一传递给领域服务，减少参数传递
 * </p>
 *
 * @param oldRuleCodes 旧规则的ruleCode列表，用于归档操作
 * @param flattenedItems 扁平化的分账规则项列表
 * @param baseInfo 分账规则基础信息
 * @param groupCode 分组编码（复用旧的）
 * @param enableFlag 启用标志（来自命令）
 * @param createTime 创建时间（复用旧的创建时间，避免编辑后创建时间被更新为当前时间）
 * @author Cyborg
 * @since 2025/11/28
 */
public record EditInitiatorAllocRuleContext(
        List<String> oldRuleCodes,
        List<AllocRuleFlattenedItem> flattenedItems,
        AllocRuleBaseInfo baseInfo,
        String groupCode,
        Integer enableFlag,
        LocalDateTime createTime
) {
}

