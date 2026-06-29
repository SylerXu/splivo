package io.splivo.settlement.app.alloc.internal;


import io.splivo.settlement.app.alloc.assembler.AllocAppAssembler;
import io.splivo.settlement.app.alloc.command.CreateAllocOrderCommand;
import io.splivo.settlement.app.alloc.event.AllocOrderAggregatesCreatedEvent;
import io.splivo.settlement.domain.alloc.bo.AllocDataResultBo;
import io.splivo.settlement.domain.alloc.context.AllocEntryRouteContext;
import io.splivo.settlement.domain.alloc.context.AllocRuleMatchContext;
import io.splivo.settlement.domain.alloc.service.AllocEntryRouteDomainService;
import io.splivo.settlement.domain.alloc.service.AllocOrderDomainService;
import io.splivo.settlement.domain.rule.repository.AllocRuleLocalRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

/**
 * 分账订单路由和创建协调器（应用层内部协调组件）
 * <p>
 * <b>职责：</b>
 * 封装分账订单创建流程的前5个步骤，协调路由、规则匹配、订单创建和持久化。
 * 用于消除应用服务之间的重复代码。
 * </p>
 *
 * <p><b>执行流程：</b></p>
 * <ol>
 *   <li>步骤1：路由分账入口，确定分账发起方</li>
 *   <li>步骤2：组装分账规则匹配上下文</li>
 *   <li>步骤3：查询匹配的分账规则（带缓存）</li>
 *   <li>步骤4：领域服务创建分账订单聚合列表</li>
 *   <li>步骤5：发布创建事件，由 {@link AllocOrderAggregatesPersistenceListener} 监听并执行持久化</li>
 * </ol>
 *
 * @author Cyborg
 * @since 2026/1/16
 */
@Component
@RequiredArgsConstructor
public class AllocOrderRoutingAndCreationCoordinator {

    private final AllocEntryRouteDomainService allocEntryRouteDomainService;

    private final AllocRuleLocalRepository allocRuleLocalRepository;

    private final AllocOrderDomainService allocOrderDomainService;

    private final ApplicationEventPublisher eventPublisher;

    /**
     * 执行分账订单路由和创建流程（前5步）
     *
     * @param command 创建分账订单命令
     * @return 包含分账订单聚合及规则的结果（AllocDataResultBo）
     */
    public AllocDataResultBo execute(CreateAllocOrderCommand command) {
        // 步骤1：路由分账入口，确定分账发起方
        AllocEntryRouteContext allocEntryRouteContext =
                allocEntryRouteDomainService.route(AllocAppAssembler.toAllocEntryRouteIntent(command));

        // 步骤2：组装分账规则匹配上下文
        AllocRuleMatchContext allocRuleMatchContext =
                AllocAppAssembler.createAllocRuleMatchContext(allocEntryRouteContext, command);

        // 步骤3：查询匹配的分账规则（带缓存）
        var matchingAllocRules = allocRuleLocalRepository.findMatchingRulesWithCache(allocRuleMatchContext);

        // 步骤3.5：将命令转换为创建分账订单上下文
        var createAllocOrderContext = AllocAppAssembler.toCreateAllocOrderContext(command);

        // 步骤4：领域服务 → 跨聚合校验 + 工厂创建聚合
        var aggregates = allocOrderDomainService.createAllocOrderAggregates(createAllocOrderContext, matchingAllocRules);

        // 步骤5：发布聚合创建事件，由 AllocOrderAggregatesPersistenceListener 监听并执行持久化
        eventPublisher.publishEvent(new AllocOrderAggregatesCreatedEvent(aggregates));

        return AllocDataResultBo.fromAggregates(matchingAllocRules, aggregates);
    }
}
