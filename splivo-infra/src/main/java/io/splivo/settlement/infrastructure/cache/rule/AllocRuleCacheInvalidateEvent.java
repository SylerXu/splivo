package io.splivo.settlement.infrastructure.cache.rule;

import java.util.List;

import io.splivo.settlement.common.exception.CommonCode;
import lombok.Getter;
import org.slf4j.MDC;

/**
 * 分账规则缓存失效领域事件
 * <p>
 * 职责：标识分账规则数据变更，触发缓存失效操作
 * <p>
 * 设计说明：
 * - 使用Spring现代事件模型（不继承ApplicationEvent）
 * - 使用 @TransactionalEventListener(AFTER_COMMIT) 确保事务提交后才发布缓存失效
 *
 * @author cyborgee
 * @since 2025-12-24
 */
@Getter
public class AllocRuleCacheInvalidateEvent {

    /**
     * 缓存失效维度列表
     */
    private final List<AllocRuleCacheDimension> dimensions;

    /**
     * 链路追踪ID
     */
    private final String traceId;

    /**
     * 构造分账规则缓存失效事件
     *
     * @param dimensions 缓存失效维度列表
     */
    public AllocRuleCacheInvalidateEvent(List<AllocRuleCacheDimension> dimensions) {
        this.dimensions = dimensions;
        this.traceId = MDC.get(CommonCode.TRACE_ID);
    }

    /**
     * 构造单个维度的缓存失效事件
     *
     * @param dimension 缓存失效维度
     */
    public AllocRuleCacheInvalidateEvent(AllocRuleCacheDimension dimension) {
        this(List.of(dimension));
    }
}