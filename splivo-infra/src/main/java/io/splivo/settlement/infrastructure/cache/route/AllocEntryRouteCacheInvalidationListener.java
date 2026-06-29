package io.splivo.settlement.infrastructure.cache.route;


import com.github.benmanes.caffeine.cache.Cache;
import io.splivo.settlement.common.util.BizExceptionUtils;
import io.splivo.settlement.domain.alloc.value.AllocEntryRouteResult;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RedissonClient;
import org.redisson.api.listener.MessageListener;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

/**
 * 分账入口路由缓存失效监听器
 * <p>
 * 职责：订阅Redis Pub/Sub消息，清空本地Caffeine缓存
 * <p>
 * 生命周期：Spring容器启动完成后自动订阅Redis主题
 * <p>
 * 设计说明：
 * - 由于alloc_entry_route数量少（约10个），直接全部清空缓存
 *
 * @author Cyborg
 * @since 2026/1/15
 */
@Component
@Slf4j
public class AllocEntryRouteCacheInvalidationListener implements ApplicationListener<ContextRefreshedEvent> {

    private static final String TOPIC = "settlement:alloc-entry-route:invalidation";

    private final RedissonClient redissonClient;

    private final Cache<String, AllocEntryRouteResult> cache;

    public AllocEntryRouteCacheInvalidationListener(
            RedissonClient redissonClient,
            @Qualifier("allocEntryRouteCache") Cache<String, AllocEntryRouteResult> cache) {
        this.redissonClient = redissonClient;
        this.cache = cache;
    }

    /**
     * Spring容器刷新完成后订阅Redis主题
     *
     * @param event 容器刷新事件
     */
    @Override
    public void onApplicationEvent(@NonNull ContextRefreshedEvent event) {
        subscribeToInvalidationTopic();
    }

    /**
     * 订阅缓存失效主题
     */
    private void subscribeToInvalidationTopic() {
        redissonClient.getTopic(TOPIC).addListener(AllocEntryRouteCacheInvalidationMessage.class, new CacheInvalidationMessageListener());
        log.info("已订阅分账入口路由缓存失效主题: {}", TOPIC);
    }

    /**
     * 缓存失效消息监听器
     */
    private final class CacheInvalidationMessageListener implements MessageListener<AllocEntryRouteCacheInvalidationMessage> {

        @Override
        public void onMessage(CharSequence channel, AllocEntryRouteCacheInvalidationMessage message) {
            try {
                long sizeBefore = cache.estimatedSize();
                // 直接清空所有缓存
                cache.invalidateAll();

                log.info("执行分账入口路由缓存全部失效 | 清空前大小={}", sizeBefore);
            }
            catch (Exception e) {
                log.error("处理缓存失效消息异常: {}",
                        BizExceptionUtils.formatException(e));
            }
        }
    }
}
