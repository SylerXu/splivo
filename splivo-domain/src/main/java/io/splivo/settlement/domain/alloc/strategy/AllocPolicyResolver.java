package io.splivo.settlement.domain.alloc.strategy;

import io.splivo.settlement.domain.alloc.context.AllocPolicyResolveContext;

public interface AllocPolicyResolver {

    /**
     * 根据分账策略上下文，解析出分账策略
     *
     * @param context 分账策略上下文
     * @return 分账策略
     */
    AllocAmountAllocationStrategy resolve(AllocPolicyResolveContext context);
}
