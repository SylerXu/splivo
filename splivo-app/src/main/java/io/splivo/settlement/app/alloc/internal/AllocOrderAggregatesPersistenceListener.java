package io.splivo.settlement.app.alloc.internal;

import io.splivo.settlement.app.alloc.event.AllocOrderAggregatesCreatedEvent;
import io.splivo.settlement.domain.alloc.repository.AllocOrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * 分账订单聚合创建持久化监听器
 * <p>
 * 职责：监听 {@link AllocOrderAggregatesCreatedEvent}，执行分账订单和明细的持久化。
 * 实现 DDD 事件驱动：协调器发布创建事件后，由本监听器负责持久化，解耦编排与存储。
 * </p>
 *
 * @author Cyborg
 * @since 2026/2/10
 */
@Component
@Slf4j
@RequiredArgsConstructor
public class AllocOrderAggregatesPersistenceListener {

    private final AllocOrderRepository allocOrderRepository;

    @EventListener
    public void onAllocOrderAggregatesCreated(AllocOrderAggregatesCreatedEvent event) {
        if (event.isEmpty()) {
            return;
        }
        allocOrderRepository.saveAllOrdersAndItems(event.getOrders(), event.getItems());
        log.debug("分账订单持久化完成 | 订单数={}, 明细数={}", event.getOrders().size(), event.getItems().size());
    }
}
