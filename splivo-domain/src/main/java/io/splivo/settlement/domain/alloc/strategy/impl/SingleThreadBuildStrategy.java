package io.splivo.settlement.domain.alloc.strategy.impl;

import java.time.LocalDateTime;
import java.util.List;

import io.splivo.settlement.common.util.UUIDUtils;
import io.splivo.settlement.domain.alloc.context.AllocPolicyResolveContext;
import io.splivo.settlement.domain.alloc.context.CreateAllocOrderContext;
import io.splivo.settlement.domain.alloc.strategy.AllocAmountAllocationStrategy;
import io.splivo.settlement.domain.alloc.strategy.AllocOrderItemBuildStrategy;
import io.splivo.settlement.domain.alloc.strategy.AllocPolicyResolver;
import io.splivo.settlement.domain.alloc.value.AllocOrderItem;
import io.splivo.settlement.domain.alloc.value.AllocOrderItemSplitter;
import io.splivo.settlement.domain.alloc.value.AllocRuleLookup;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Component;

/**
 * 单线程构建策略
 * <p>
 * 适用于小量订单场景，避免线程调度开销
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/15
 */
@Component
@RequiredArgsConstructor
public class SingleThreadBuildStrategy implements AllocOrderItemBuildStrategy {

    /**
     * 并发处理阈值：订单数量超过此值时使用并发处理
     */
    private static final int BUILD_ALLOC_ORDER_ITEM_CONCURRENT_THRESHOLD = 100;

    /**
     * 分配策略解析器
     */
    private final AllocPolicyResolver allocPolicyResolver;

    @Override
    public boolean match(CreateAllocOrderContext command) {
        return command.getSourceOrderItems().size() <= BUILD_ALLOC_ORDER_ITEM_CONCURRENT_THRESHOLD;
    }

    @Override
    public List<AllocOrderItem> build(
            CreateAllocOrderContext command,
            AllocRuleLookup ruleLookup,
            LocalDateTime currentTime) {

        AllocAmountAllocationStrategy allocAmountStrategy = allocPolicyResolver.resolve(new AllocPolicyResolveContext());

        // 创建拆分器，单线程场景使用时间戳生成明细编码
        var splitter = new AllocOrderItemSplitter(
                ruleLookup,
                currentTime,
                UUIDUtils::createByTimestamp,
                allocAmountStrategy
        );

        // 遍历源订单条目，拆分并扁平化结果列表
        return command.getSourceOrderItems().stream().map(splitter::split).flatMap(List::stream).toList();
    }
}