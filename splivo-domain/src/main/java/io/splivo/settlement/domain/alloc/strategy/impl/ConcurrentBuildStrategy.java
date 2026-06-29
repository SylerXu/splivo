package io.splivo.settlement.domain.alloc.strategy.impl;

import java.time.LocalDateTime;
import java.util.List;

import com.pivovarit.collectors.ParallelCollectors;
import io.splivo.settlement.common.util.UUIDUtils;
import io.splivo.settlement.domain.alloc.context.AllocPolicyResolveContext;
import io.splivo.settlement.domain.alloc.context.CreateAllocOrderContext;
import io.splivo.settlement.domain.alloc.strategy.AllocAmountAllocationStrategy;
import io.splivo.settlement.domain.alloc.strategy.AllocOrderItemBuildStrategy;
import io.splivo.settlement.domain.alloc.strategy.AllocPolicyResolver;
import io.splivo.settlement.domain.alloc.value.AllocOrderItem;
import io.splivo.settlement.domain.alloc.value.AllocOrderItemSplitter;
import io.splivo.settlement.domain.alloc.value.AllocRuleLookup;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Component;

/**
 * 并发构建策略
 * <p>
 * 适用于大量订单场景，提升I/O并发性能
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/15
 */
@Component
public class ConcurrentBuildStrategy implements AllocOrderItemBuildStrategy {

    /**
     * 并发处理阈值：订单数量超过此值时使用并发处理
     */
    private static final int BUILD_ALLOC_ORDER_ITEM_CONCURRENT_THRESHOLD = 100;

    /**
     * 分账流程专用线程池
     */
    private final ThreadPoolTaskExecutor allocFlowExecutor;

    /**
     * 分配策略解析器
     */
    private final AllocPolicyResolver allocPolicyResolver;

    @Autowired
    public ConcurrentBuildStrategy(@Qualifier("allocFlowExecutor") ThreadPoolTaskExecutor allocFlowExecutor,
            AllocPolicyResolver allocPolicyResolver) {
        this.allocFlowExecutor = allocFlowExecutor;
        this.allocPolicyResolver = allocPolicyResolver;
    }

    @Override
    public boolean match(CreateAllocOrderContext command) {
        return command.getSourceOrderItems().size() > BUILD_ALLOC_ORDER_ITEM_CONCURRENT_THRESHOLD;
    }

    @Override
    public List<AllocOrderItem> build(
            CreateAllocOrderContext command,
            AllocRuleLookup ruleLookup,
            LocalDateTime currentTime) {

        AllocAmountAllocationStrategy allocAmountStrategy = allocPolicyResolver.resolve(new AllocPolicyResolveContext());

        // 创建拆分器，并发场景使用雪花算法生成明细编码
        var splitter = new AllocOrderItemSplitter(
                ruleLookup,
                currentTime,
                UUIDUtils::createSnowFlakeId,
                allocAmountStrategy
        );

        // 并行拆分源订单条目并收集结果
        var sourceOrderItemStreamCollector = ParallelCollectors.parallelToStream(
                splitter::split,
                allocFlowExecutor,
                allocFlowExecutor.getCorePoolSize()
        );

        // 扁平化所有拆分后的子条目并返回
        return command.getSourceOrderItems().stream().collect(sourceOrderItemStreamCollector).flatMap(List::stream).toList();
    }
}
