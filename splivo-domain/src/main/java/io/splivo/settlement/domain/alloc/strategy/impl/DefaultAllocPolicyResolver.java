package io.splivo.settlement.domain.alloc.strategy.impl;

import com.google.common.collect.ImmutableMap;
import io.splivo.settlement.domain.alloc.context.AllocPolicyResolveContext;
import io.splivo.settlement.domain.alloc.enums.AllocAllocationPolicyType;
import io.splivo.settlement.domain.alloc.strategy.AllocAmountAllocationStrategy;
import io.splivo.settlement.domain.alloc.strategy.AllocPolicyResolver;

import org.springframework.stereotype.Component;

/**
 * @author Cyborg
 * @since 2026/2/2 16:59
 */
@Component
public class DefaultAllocPolicyResolver implements AllocPolicyResolver {

    /**
     * 策略映射表
     */
    private final ImmutableMap<AllocAllocationPolicyType, AllocAmountAllocationStrategy> allocAmountAllocationStrategyMap;

    /**
     * 默认策略
     */
    private final AllocAmountAllocationStrategy defaultAllocAmountAllocationStrategy;

    public DefaultAllocPolicyResolver() {
        allocAmountAllocationStrategyMap = ImmutableMap.<AllocAllocationPolicyType, AllocAmountAllocationStrategy>builder()
                .put(AllocAllocationPolicyType.PRIORITY_BEARER, new PriorityBearerStrategy())
                .put(AllocAllocationPolicyType.PRE_CONSTRAINT, new PreConstraintStrategy())
                .put(AllocAllocationPolicyType.TAIL_DIFFERENCE, new TailDifferenceStrategy())
                .build();
        defaultAllocAmountAllocationStrategy = new LargestRemainderStrategy();
    }

    @Override
    public AllocAmountAllocationStrategy resolve(AllocPolicyResolveContext context) {
        return allocAmountAllocationStrategyMap.getOrDefault(null, defaultAllocAmountAllocationStrategy);
    }
}
