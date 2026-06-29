package io.splivo.settlement.infrastructure.cache.rule;

import java.util.List;

import io.splivo.settlement.common.util.BizExceptionUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.redisson.api.RedissonClient;

import org.springframework.stereotype.Component;

/**
 * 分账规则缓存失效广播器
 * <p>
 * 职责：发布Redis Pub/Sub消息，通知所有应用实例失效本地缓存
 * <p>
 * 设计说明：
 * - Redis宕机不影响业务正常运行，仅影响缓存同步
 * - 缓存设置24小时TTL作为兜底保障
 *
 * @author cyborgee
 * @since 2025-12-17
 */
@Component
@Slf4j
public class AllocRuleCacheInvalidationBroadcaster {

    private static final String TOPIC = "settlement:alloc-rule:invalidation";

    private final RedissonClient redissonClient;

    public AllocRuleCacheInvalidationBroadcaster(RedissonClient redissonClient) {
        this.redissonClient = redissonClient;
    }

    /**
     * 广播单个维度缓存失效
     * <p>
     * 场景：新增、编辑、删除规则时使用
     *
     * @param dimension 缓存维度
     */
    public void broadcastInvalidation(AllocRuleCacheDimension dimension) {
        broadcastBatchInvalidation(List.of(dimension));
    }

    /**
     * 广播批量维度缓存失效
     * <p>
     * 场景：启用/禁用规则组时使用
     *
     * @param dimensions 缓存维度列表
     */
    public void broadcastBatchInvalidation(List<AllocRuleCacheDimension> dimensions) {
        if (CollectionUtils.isEmpty(dimensions)) {
            log.warn("缓存失效维度列表为空，跳过广播");
            return;
        }

        var message = new AllocRuleCacheInvalidationMessage(dimensions, System.currentTimeMillis());
        publish(message);

        log.info("广播分账规则缓存失效 | 失效维度数={}", dimensions.size());
    }

    /**
     * 发布失效消息到Redis
     *
     * @param message 失效消息
     */
    private void publish(AllocRuleCacheInvalidationMessage message) {
        try {
            redissonClient.getTopic(TOPIC).publish(message);
        }
        catch (Exception e) {
            log.error("Redis缓存失效消息发布失败（不影响业务）: {}",
                    BizExceptionUtils.formatException(e));
        }
    }
}

