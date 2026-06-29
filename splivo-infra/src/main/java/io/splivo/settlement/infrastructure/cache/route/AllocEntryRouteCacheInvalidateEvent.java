package io.splivo.settlement.infrastructure.cache.route;

import io.splivo.settlement.common.exception.CommonCode;
import lombok.Getter;
import org.slf4j.MDC;

/**
 * 分账入口路由缓存失效领域事件
 * <p>
 * 职责：标识分账入口路由数据变更，触发全部缓存失效操作
 * <p>
 * 设计说明：
 * - 使用Spring现代事件模型（不继承ApplicationEvent）
 * - 使用 @TransactionalEventListener(AFTER_COMMIT) 确保事务提交后才发布缓存失效
 * - 由于alloc_entry_route数量少（约10个），直接全部清空缓存，不需要按维度失效
 *
 * @author Cyborg
 * @since 2026/1/15
 */
@Getter
public class AllocEntryRouteCacheInvalidateEvent {

    /**
     * 链路追踪ID
     */
    private final String traceId;

    /**
     * 构造分账入口路由缓存失效事件
     * <p>
     * 注意：该事件表示需要清空所有缓存，不包含具体的维度信息
     */
    public AllocEntryRouteCacheInvalidateEvent() {
        this.traceId = MDC.get(CommonCode.TRACE_ID);
    }
}