package io.splivo.settlement.infrastructure.cache.rule;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 分账规则缓存失效消息
 * <p>
 * 通过Redis Pub/Sub广播，通知所有实例清除本地缓存
 *
 * @author cyborgee
 * @since 2025-12-17
 */
@Getter
@AllArgsConstructor
public final class AllocRuleCacheInvalidationMessage implements Serializable {

    @Serial
    private static final long serialVersionUID = -4573829037162558473L;

    /**
     * 失效的缓存维度列表
     */
    private final List<AllocRuleCacheDimension> dimensions;

    /**
     * 消息时间戳
     */
    private final long timestamp;
}

