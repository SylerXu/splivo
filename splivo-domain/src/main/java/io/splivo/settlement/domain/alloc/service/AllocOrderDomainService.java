package io.splivo.settlement.domain.alloc.service;

import java.util.List;

import io.splivo.settlement.domain.alloc.aggregate.AllocOrderAggregate;
import io.splivo.settlement.domain.alloc.context.CreateAllocOrderContext;
import io.splivo.settlement.domain.alloc.factory.AllocOrderAggregateFactory;
import io.splivo.settlement.domain.alloc.spec.AllSourcePartnersMatchedSpec;
import io.splivo.settlement.domain.alloc.value.AllocRule;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

/**
 * 分账订单领域服务
 * <p>
 * DDD原则：领域服务只处理<b>不属于任何单一聚合</b>的业务逻辑。
 * </p>
 *
 * <p><b>本服务职责：</b></p>
 * <ul>
 *   <li>跨聚合校验：规则聚合(AllocRule) 与 订单聚合(AllocOrderAggregate) 之间的约束</li>
 *   <li>委托工厂创建订单聚合</li>
 * </ul>
 *
 * <p><b>不包含（已下沉/上移）：</b></p>
 * <ul>
 *   <li>聚合内部逻辑（明细绑定、金额校验）→ 由聚合根 {@link AllocOrderAggregate} 管理</li>
 *   <li>复杂创建逻辑（拆分、聚合）→ 由工厂 {@link AllocOrderAggregateFactory} 负责</li>
 *   <li>持久化、事务管理 → 由应用层负责</li>
 * </ul>
 *
 * @author Cyborg
 * @since 2025/11/14
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AllocOrderDomainService {

    private final AllocOrderAggregateFactory factory;

    /**
     * 创建分账订单聚合列表
     * <p>
     * 纯领域逻辑：跨聚合校验 + 委托工厂创建，不涉及任何IO操作。
     * </p>
     *
     * @param command    创建分账订单命令
     * @param allocRules 已匹配的分账规则（由应用层从仓储查询后传入）
     * @return 分账订单聚合列表（每个聚合 = 一个分账方的订单 + 明细）
     */
    public List<AllocOrderAggregate> createAllocOrderAggregates(
            CreateAllocOrderContext command,
            List<AllocRule> allocRules) {

        // 1. 跨聚合校验：确保所有来源方都匹配到规则
        new AllSourcePartnersMatchedSpec(command).ensureAllMatched(allocRules);

        // 2. 委托工厂创建聚合（工厂封装：规则解析 → 明细拆分 → 订单聚合 → 不变量校验）
        return factory.create(command, allocRules);
    }
}
