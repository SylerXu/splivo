package io.splivo.settlement.infrastructure.cache.route;

import io.splivo.settlement.common.util.BizExceptionUtils;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RedissonClient;

import org.springframework.stereotype.Component;

/**
 * 分账入口路由缓存失效广播器
 * <p>
 * 职责：发布Redis Pub/Sub消息，通知所有应用实例清空本地缓存
 * <p>
 * 设计说明：
 * - Redis宕机不影响业务正常运行，仅影响缓存同步
 * - 缓存设置TTL作为兜底保障
 * - 由于alloc_entry_route数量少（约10个），直接全部清空缓存
 *
 * @author Cyborg
 * @since 2026/1/15
 */
@Component
@Slf4j
public class AllocEntryRouteCacheInvalidationBroadcaster {

    private static final String TOPIC = "settlement:alloc-entry-route:invalidation";

    private final RedissonClient redissonClient;

    public AllocEntryRouteCacheInvalidationBroadcaster(RedissonClient redissonClient) {
        this.redissonClient = redissonClient;
    }

    /**
     * 广播缓存全部失效
     * <p>
     * 场景：新增、删除路由时使用，通知所有实例清空所有缓存
     */
    public void broadcastInvalidation() {
        var message = new AllocEntryRouteCacheInvalidationMessage(System.currentTimeMillis());
        publish(message);

        log.info("广播分账入口路由缓存全部失效");
    }

    /**
     * 发布失效消息到Redis
     *
     * @param message 失效消息
     */
    private void publish(AllocEntryRouteCacheInvalidationMessage message) {
        try {
            redissonClient.getTopic(TOPIC).publish(message);
        }
        catch (Exception e) {
            log.error("Redis缓存失效消息发布失败（不影响业务）: {}", BizExceptionUtils.formatException(e));
        }
    }
}
