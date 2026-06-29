package io.splivo.settlement.infrastructure.cache.rule;

import java.util.List;

import com.github.benmanes.caffeine.cache.Cache;
import io.splivo.settlement.common.util.BizExceptionUtils;
import io.splivo.settlement.common.util.StreamUtils;
import io.splivo.settlement.infrastructure.entity.AllocRulePO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.redisson.api.RedissonClient;
import org.redisson.api.listener.MessageListener;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

/**
 * 分账规则缓存失效监听器
 * <p>
 * 职责：订阅Redis Pub/Sub消息，清除本地Caffeine缓存
 * <p>
 * 生命周期：Spring容器启动完成后自动订阅Redis主题
 *
 * @author cyborgee
 * @since 2025-12-17
 */
@Component
@Slf4j
public class AllocRuleCacheInvalidationListener implements ApplicationListener<ContextRefreshedEvent> {

    private static final String TOPIC = "settlement:alloc-rule:invalidation";

    private final RedissonClient redissonClient;

    private final Cache<String, List<AllocRulePO>> cache;

    public AllocRuleCacheInvalidationListener(
            RedissonClient redissonClient,
            @Qualifier("allocRuleCache") Cache<String, List<AllocRulePO>> cache) {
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
        redissonClient.getTopic(TOPIC).addListener(AllocRuleCacheInvalidationMessage.class, new CacheInvalidationMessageListener());
        log.info("已订阅分账规则缓存失效主题: {}", TOPIC);
    }

    /**
     * 缓存失效消息监听器
     */
    private final class CacheInvalidationMessageListener implements MessageListener<AllocRuleCacheInvalidationMessage> {

        @Override
        public void onMessage(CharSequence channel, AllocRuleCacheInvalidationMessage message) {
            try {
                var dimensions = message.getDimensions();
                if (CollectionUtils.isEmpty(dimensions)) {
                    log.warn("收到空的失效维度列表，跳过处理");
                    return;
                }

                // 根据维度列表生成需要失效的缓存Key
                var keysToInvalidate = StreamUtils.mapToSet(
                        dimensions,
                        AllocRuleCacheKeyGenerator::generateAllocRuleCacheDimensionKey
                );

                // 批量失效缓存
                cache.invalidateAll(keysToInvalidate);

                log.info("执行分账规则缓存失效 | 失效维度数={}, 失效Key数量={}",
                        dimensions.size(), keysToInvalidate.size());
            }
            catch (Exception e) {
                log.error("处理缓存失效消息异常: {}",
                        BizExceptionUtils.formatException(e));
            }
        }
    }
}

