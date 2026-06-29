package io.splivo.settlement.domain.alloc.factory;

import java.time.LocalDateTime;
import java.util.List;

import com.google.common.collect.Lists;
import io.splivo.settlement.common.util.StreamUtils;
import io.splivo.settlement.domain.alloc.aggregate.AllocOrderAggregate;
import io.splivo.settlement.domain.alloc.context.CreateAllocOrderContext;
import io.splivo.settlement.domain.alloc.strategy.AllocOrderItemBuildStrategy;
import io.splivo.settlement.domain.alloc.strategy.AllocOrderItemBuildStrategySelector;
import io.splivo.settlement.domain.alloc.value.AllocOrder;
import io.splivo.settlement.domain.alloc.value.AllocOrderItem;
import io.splivo.settlement.domain.alloc.value.AllocRule;
import io.splivo.settlement.domain.alloc.value.AllocRuleLookup;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Component;

/**
 * 分账订单聚合工厂
 * <p>
 * DDD原则：当聚合的创建逻辑过于复杂（拆分 + 聚合 + 绑定），
 * 不适合放在聚合根构造函数中时，使用 Factory 封装创建过程。
 * </p>
 *
 * <p><b>职责：</b></p>
 * <ul>
 *   <li>根据分账规则拆分来源订单为明细（AllocOrderItem）</li>
 *   <li>按分账方（allocPartnerCode）聚合明细为订单聚合（AllocOrderAggregate）</li>
 *   <li>确保创建出的聚合满足所有不变量</li>
 * </ul>
 *
 * <p><b>不包含：</b></p>
 * <ul>
 *   <li>跨聚合校验逻辑（属于领域服务）</li>
 *   <li>持久化逻辑（属于仓储/应用层）</li>
 * </ul>
 *
 * @author Cyborg
 * @since 2026/2/9
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AllocOrderAggregateFactory {

    /**
     * 分账订单明细构建策略选择器（复用已有策略模式）
     */
    private final AllocOrderItemBuildStrategySelector strategySelector;

    /**
     * 从命令和规则创建分账订单聚合列表
     * <p>
     * 核心流程：
     * <ol>
     *   <li>解析规则配置，建立索引</li>
     *   <li>按策略拆分来源订单为分账明细</li>
     *   <li>按 allocPartnerCode 聚合明细为订单</li>
     *   <li>通过聚合根绑定明细（维护不变量）</li>
     * </ol>
     * </p>
     *
     * @param command    创建分账订单命令
     * @param allocRules 匹配的分账规则列表
     * @return 分账订单聚合列表（每个聚合 = 一个分账方的订单 + 明细）
     */
    public List<AllocOrderAggregate> create(CreateAllocOrderContext command, List<AllocRule> allocRules) {
        // 1. 构建规则查找表（按多个维度预建索引）
        var ruleLookup = AllocRuleLookup.of(allocRules);

        // 2. 按策略拆分来源订单为分账明细
        var allItems = buildAllocOrderItems(command, ruleLookup);

        // 3. 按 allocPartnerCode 聚合为订单聚合
        return aggregateToOrderAggregates(command, ruleLookup, allItems);
    }


    /**
     * 构建分账明细（委托给策略）
     */
    private List<AllocOrderItem> buildAllocOrderItems(
            CreateAllocOrderContext command,
            AllocRuleLookup ruleLookup) {

        AllocOrderItemBuildStrategy strategy = strategySelector.select(command);

        return strategy.build(command, ruleLookup, LocalDateTime.now());
    }


    /**
     * 按 allocPartnerCode 聚合明细，创建聚合根列表
     */
    private List<AllocOrderAggregate> aggregateToOrderAggregates(
            CreateAllocOrderContext command,
            AllocRuleLookup ruleLookup,
            List<AllocOrderItem> allItems) {

        var itemGroups = StreamUtils.groupBy(allItems, AllocOrderItem::getAllocPartnerCode);
        List<AllocOrderAggregate> aggregates = Lists.newArrayListWithExpectedSize(itemGroups.size());

        for (var entry : itemGroups.entrySet()) {
            var groupItems = entry.getValue();
            var matchingRuleList = ruleLookup.getRulesByAllocPartner().get(entry.getKey());
            AllocOrder order = AllocOrder.from(command, matchingRuleList, groupItems);
            aggregates.add(AllocOrderAggregate.create(order, groupItems));
        }

        aggregates.forEach(AllocOrderAggregate::bindAllItems);

        return aggregates;
    }
}
