package io.splivo.settlement.domain.alloc.strategy;


import io.splivo.settlement.domain.alloc.context.AllocEntryRouteContext;
import io.splivo.settlement.domain.alloc.value.AllocEntryRouteIntent;

/**
 * 分账入口路由器接口（策略模式）
 *
 * @author Cyborg
 * @since 2026/1/15
 */
public interface AllocEntryRouter {

    /**
     * 判断该路由器是否匹配给定的路由意图
     *
     * @param intent 路由意图
     * @return true 表示匹配，false 表示不匹配
     */
    boolean match(AllocEntryRouteIntent intent);

    /**
     * 执行路由，返回分账入口路由上下文
     *
     * @param intent 路由意图
     * @return 分账入口路由上下文
     */
    AllocEntryRouteContext route(AllocEntryRouteIntent intent);
}
