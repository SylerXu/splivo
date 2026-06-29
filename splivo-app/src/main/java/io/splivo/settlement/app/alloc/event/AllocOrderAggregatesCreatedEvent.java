package io.splivo.settlement.app.alloc.event;

import java.util.Collections;
import java.util.List;

import io.splivo.settlement.common.util.StreamUtils;
import io.splivo.settlement.domain.alloc.aggregate.AllocOrderAggregate;
import io.splivo.settlement.domain.alloc.value.AllocOrder;
import io.splivo.settlement.domain.alloc.value.AllocOrderItem;
import org.apache.commons.collections4.CollectionUtils;

/**
 * 分账订单聚合已创建应用事件
 * <p>
 * 职责：标识分账订单聚合已创建完成，用于驱动持久化等后续操作。
 * </p>
 *
 * @author Cyborg
 * @since 2026/2/10
 */
public record AllocOrderAggregatesCreatedEvent(List<AllocOrderAggregate> aggregates) {

    public AllocOrderAggregatesCreatedEvent(List<AllocOrderAggregate> aggregates) {
        this.aggregates = aggregates != null ? List.copyOf(aggregates) : Collections.emptyList();
    }

    public boolean isEmpty() {
        return CollectionUtils.isEmpty(aggregates);
    }

    public List<AllocOrder> getOrders() {
        return StreamUtils.mapToList(aggregates, AllocOrderAggregate::getOrder);
    }

    public List<AllocOrderItem> getItems() {
        return StreamUtils.flatMapToList(aggregates, AllocOrderAggregate::getItems);
    }
}

