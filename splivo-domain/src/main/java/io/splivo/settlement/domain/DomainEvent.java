package io.splivo.settlement.domain;

import java.time.LocalDateTime;

public interface DomainEvent {

    /**
     * 事件唯一标识（用于幂等、审计）
     */
    String eventId();

    /**
     * 聚合根 ID
     */
    String aggregateId();

    /**
     * 事件发生时间
     */
    LocalDateTime occurredAt();
}
