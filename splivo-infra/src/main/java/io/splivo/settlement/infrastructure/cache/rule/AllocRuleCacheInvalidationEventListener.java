package io.splivo.settlement.infrastructure.cache.rule;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

/**
 * 分账规则缓存失效事件监听器
 * <p>
 * 职责：监听分账规则缓存失效事件，在事务提交后异步执行缓存失效操作
 * <p>
 * 设计说明：
 * - 使用 @TransactionalEventListener(AFTER_COMMIT) 确保事务提交成功后才发布缓存失效
 * - 使用 @Async 异步处理，避免阻塞主事务
 * - 使用专用线程池（cacheInvalidationExecutor），与业务线程池隔离
 * - 避免事务回滚时已经发布缓存失效消息，导致缓存不一致
 *
 * @author cyborgee
 * @since 2025-12-24
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AllocRuleCacheInvalidationEventListener {

    private final AllocRuleCacheInvalidationBroadcaster cacheInvalidationBroadcaster;

    /**
     * 监听分账规则缓存失效事件（事务提交后异步执行）
     * <p>
     * 说明：
     * - 仅在事务成功提交后执行，避免事务回滚时发布缓存失效
     * - 使用专用线程池异步执行，避免阻塞主事务
     * - 支持批量失效，提高效率
     *
     * @param event 缓存失效事件
     */
    @Async("cacheInvalidationExecutor")
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleCacheInvalidation(AllocRuleCacheInvalidateEvent event) {
        log.info("trace:{} | 接收到分账规则缓存失效事件 | 维度数={}, 线程={}",
                event.getTraceId(),
                event.getDimensions().size(),
                Thread.currentThread().getName());

        // 广播缓存失效消息
        cacheInvalidationBroadcaster.broadcastBatchInvalidation(event.getDimensions());
    }
}
