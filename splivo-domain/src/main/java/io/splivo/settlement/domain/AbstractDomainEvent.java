package io.splivo.settlement.domain;

import java.time.LocalDateTime;

import io.splivo.settlement.common.util.UUIDUtils;

/**
 * 领域事件抽象基类，实现DomainEvent接口
 * 提供领域事件的基本属性和功能，包括事件ID和发生时间
 */
public abstract class AbstractDomainEvent implements DomainEvent {

    /**
     * 事件唯一标识符
     */
    private final String eventId;

    /**
     * 事件发生时间
     */
    private final LocalDateTime occurredAt;

    /**
     * 构造函数，初始化事件ID和发生时间
     * 自动生成UUID作为事件ID，设置当前时间为发生时间
     */
    protected AbstractDomainEvent() {
        this.eventId = UUIDUtils.createJdkUuid();
        this.occurredAt = LocalDateTime.now();
    }

    /**
     * 获取事件唯一标识符
     *
     * @return 事件ID字符串
     */
    @Override
    public String eventId() {
        return eventId;
    }

    /**
     * 获取事件发生时间
     *
     * @return 事件发生的时间戳
     */
    @Override
    public LocalDateTime occurredAt() {
        return occurredAt;
    }
}