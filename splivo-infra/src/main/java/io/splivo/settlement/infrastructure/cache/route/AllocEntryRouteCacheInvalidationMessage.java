package io.splivo.settlement.infrastructure.cache.route;

import java.io.Serial;
import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 分账入口路由缓存失效消息
 * <p>
 * 通过Redis Pub/Sub广播，通知所有实例清除本地缓存
 * <p>
 * 设计说明：
 * - 由于alloc_entry_route数量少（约10个），直接全部清空缓存
 * - 消息不包含维度信息，接收方直接清空所有缓存
 *
 * @author Cyborg
 * @since 2026/1/15
 */
@Getter
@AllArgsConstructor
public final class AllocEntryRouteCacheInvalidationMessage implements Serializable {

    @Serial
    private static final long serialVersionUID = -4573829037162558474L;

    /**
     * 消息时间戳
     */
    private final long timestamp;
}
