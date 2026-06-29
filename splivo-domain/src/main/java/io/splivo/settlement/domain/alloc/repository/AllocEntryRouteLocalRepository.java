package io.splivo.settlement.domain.alloc.repository;

import io.splivo.settlement.domain.alloc.context.AllocEntryRouteContext;
import io.splivo.settlement.domain.alloc.value.AllocEntryRouteResult;

/**
 * 分账入口路由本地缓存查询仓储接口（领域层定义）
 * <p>
 * 职责：提供基于本地缓存的分账入口路由查询能力
 * <p>
 * 设计说明：
 * - 领域层定义接口契约，基础设施层提供具体实现
 * - 缓存策略对领域层透明，由基础设施层决定
 * - 查询失败时自动降级到数据库直查
 *
 * @author Cyborg
 * @since 2026-01-15
 */
public interface AllocEntryRouteLocalRepository {

    /**
     * 根据路由唯一键查询分账入口路由（带本地缓存）
     * <p>
     * 查询流程：
     * 1. 根据路由维度生成缓存Key
     * 2. 先查询本地缓存
     * 3. 缓存未命中则查询数据库并缓存
     *
     * @param context 分账入口路由上下文
     * @return 分账入口路由结果，如果不存在返回null
     */
    AllocEntryRouteResult findByEntryRouteUniqueKeyWithCache(AllocEntryRouteContext context);
}