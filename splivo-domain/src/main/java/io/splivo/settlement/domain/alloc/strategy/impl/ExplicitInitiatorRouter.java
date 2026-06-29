package io.splivo.settlement.domain.alloc.strategy.impl;

import io.splivo.settlement.domain.alloc.context.AllocEntryRouteContext;
import io.splivo.settlement.domain.alloc.strategy.AllocEntryRouter;
import io.splivo.settlement.domain.alloc.value.AllocEntryRouteIntent;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;

import org.springframework.stereotype.Component;

/**
 * 明确分账发起方路由器
 * <p>
 * 当路由意图中包含 initiatorPartnerCode、bizType、bizCode 时使用此路由器
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/15
 */
@Slf4j
@Component
public class ExplicitInitiatorRouter implements AllocEntryRouter {

    @Override
    public boolean match(AllocEntryRouteIntent intent) {
        return ObjectUtils.allNotNull(
                intent.initiatorPartnerCode(),
                intent.bizType(),
                intent.bizCode()
        );
    }

    @Override
    public AllocEntryRouteContext route(AllocEntryRouteIntent intent) {
        log.debug("使用明确分账发起方模式 | initiatorPartnerCode={}, bizType={}, bizCode={}",
                intent.initiatorPartnerCode(), intent.bizType(), intent.bizCode());

        return AllocEntryRouteContext.ofExplicitInitiator(
                intent.allocEntryCode(),
                intent.createPartnerCode(),
                intent.bizType(),
                intent.bizCode(),
                intent.initiatorPartnerCode()
        );
    }
}
