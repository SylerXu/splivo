package io.splivo.settlement.domain.alloc.event;

import java.math.BigDecimal;

import io.splivo.settlement.domain.AbstractDomainEvent;
import lombok.AllArgsConstructor;

/**
 * 分账订单已创建领域事件
 * <p>
 * DDD原则：领域事件是对"已经发生的业务事实"的不可变记录。
 * 后续的支付触发、通知等通过监听事件驱动，实现限界上下文解耦。
 * </p>
 *
 * @param allocOrderCode   分账订单编码
 * @param allocPartnerCode 分账方编码
 * @param allocAmount      分账总金额
 * @param occurredAt       事件发生时间
 * @author Cyborg
 * @since 2026/2/9
 */
@AllArgsConstructor
public final class AllocOrderCreatedEvent extends AbstractDomainEvent {

    private final String allocOrderCode;

    private final String allocPartnerCode;

    private final BigDecimal allocAmount;


    @Override
    public String aggregateId() {
        return allocOrderCode;
    }
}

