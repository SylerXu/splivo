package io.splivo.settlement.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import lombok.Getter;

/**
 * @author Cyborg
 * @since 2026/2/10 9:54
 */
public abstract class AbstractAggregateRoot<ID> {

    /**
     * 聚合唯一标识
     */
    @Getter
    protected final ID id;

    /**
     * 领域事件列表（仅在事务内有效）
     */
    private final List<DomainEvent> domainEvents = new ArrayList<>();

    protected AbstractAggregateRoot(ID id) {
        this.id = Objects.requireNonNull(id, "aggregate id must not be null");
    }

    /**
     * 注册领域事件（仅供子类使用）
     */
    protected void registerEvent(DomainEvent event) {
        domainEvents.add(event);
    }

    /**
     * 拉取并清空领域事件
     * 由应用层在持久化成功后调用
     */
    public List<DomainEvent> pullDomainEvents() {
        if (domainEvents.isEmpty()) {
            return List.of();
        }
        List<DomainEvent> events = List.copyOf(domainEvents);
        domainEvents.clear();
        return events;
    }

    /**
     * 是否存在未发布事件
     */
    public boolean hasDomainEvents() {
        return !domainEvents.isEmpty();
    }
}
