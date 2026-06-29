package io.splivo.settlement.domain.rule;

import java.util.List;

import io.splivo.settlement.domain.rule.value.AllocRuleBaseInfo;
import io.splivo.settlement.domain.rule.value.AllocRuleEntity;
import io.splivo.settlement.domain.rule.value.AllocRuleFlattenedItem;
import io.splivo.settlement.domain.rule.value.AllocRuleGroupEnableInfo;
import io.splivo.settlement.domain.rule.value.EditInitiatorAllocRuleContext;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

/**
 * 分账规则领域服务
 * <p>
 * 职责：处理分账规则的核心业务逻辑和校验
 * </p>
 *
 * @author Cyborg
 * @since 2025/11/28
 */
@Service
@RequiredArgsConstructor
public class AllocRuleDomainService {

    /**
     * 生成分账规则实体列表
     * <p>
     * 编排逻辑：决定 groupCode 和 enableFlag 的来源，构造委托给 AllocRuleEntity.from()
     * </p>
     *
     * @param flattenedItems 扁平化的分账规则项列表
     * @param baseInfo 分账规则基础信息
     * @param existingGroupInfo 已存在的分组信息（如果为null表示首次添加）
     * @return 分账规则实体列表
     */
    public List<AllocRuleEntity> generateAllocRuleEntities(
            List<AllocRuleFlattenedItem> flattenedItems,
            AllocRuleBaseInfo baseInfo,
            AllocRuleGroupEnableInfo existingGroupInfo) {
        var groupCode = existingGroupInfo.resolveGroupCode();
        var enableFlag = existingGroupInfo.resolveEnableFlag();
        return flattenedItems.stream()
                .map(item -> AllocRuleEntity.from(item, groupCode, baseInfo, enableFlag))
                .toList();
    }

    /**
     * 生成编辑场景的分账规则实体列表
     * <p>
     * 编辑场景直接复用上下文中的 groupCode 和 enableFlag，构造委托给 AllocRuleEntity.from()
     * </p>
     *
     * @param context 编辑支付发起方分账规则上下文
     * @return 分账规则实体列表
     */
    public List<AllocRuleEntity> generateEditAllocRuleEntities(EditInitiatorAllocRuleContext context) {
        return context.flattenedItems().stream()
                .map(item -> AllocRuleEntity.from(item, context.groupCode(), context.baseInfo(), context.enableFlag()))
                .toList();
    }
}