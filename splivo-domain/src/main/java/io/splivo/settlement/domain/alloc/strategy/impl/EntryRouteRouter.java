package io.splivo.settlement.domain.alloc.strategy.impl;

import io.splivo.settlement.common.enums.AllocEntryRouteEntryCodeEnum;
import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.error.AllocEntryRouteErrorCodeEnum;
import io.splivo.settlement.domain.alloc.context.AllocEntryRouteContext;
import io.splivo.settlement.domain.alloc.repository.AllocEntryRouteLocalRepository;
import io.splivo.settlement.domain.alloc.strategy.AllocEntryRouter;
import io.splivo.settlement.domain.alloc.value.AllocEntryRouteIntent;
import io.splivo.settlement.domain.alloc.value.AllocEntryRouteResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;

import org.springframework.stereotype.Component;

/**
 * 入口路由路由器
 * <p>
 * 当路由意图中包含 createPartnerCode、allocEntryCode、bizType、bizCode 时使用此路由器
 * 需要查询 alloc_entry_route 表获取 initiatorPartnerCode
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/15
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class EntryRouteRouter implements AllocEntryRouter {

    private final AllocEntryRouteLocalRepository allocEntryRouteLocalRepository;

    @Override
    public boolean match(AllocEntryRouteIntent intent) {
        return ObjectUtils.allNotNull(
                intent.createPartnerCode(),
                intent.allocEntryCode(),
                intent.bizType(),
                intent.bizCode()
        );
    }

    @Override
    public AllocEntryRouteContext route(AllocEntryRouteIntent intent) {
        log.debug("使用路由模式 | allocEntryCode={}, createPartnerCode={}, bizType={}, bizCode={}",
                intent.allocEntryCode(), intent.createPartnerCode(),
                intent.bizType(), intent.bizCode());

        // 校验 allocEntryCode 的合法性
        if (AllocEntryRouteEntryCodeEnum.isInvalid(intent.allocEntryCode())) {
            throw new BizException(AllocEntryRouteErrorCodeEnum.ENTRY_CODE_INVALID);
        }

        // 构建查询上下文用于查询缓存（initiatorPartnerCode 待查询）
        AllocEntryRouteContext queryContext = AllocEntryRouteContext.forEntryRouteQuery(
                intent.allocEntryCode(),
                intent.createPartnerCode(),
                intent.bizType(),
                intent.bizCode()
        );

        AllocEntryRouteResult routeResult = allocEntryRouteLocalRepository.findByEntryRouteUniqueKeyWithCache(queryContext);

        if (routeResult == null) {
            throw new BizException(AllocEntryRouteErrorCodeEnum.ALLOC_ENTRY_ROUTE_NOT_FOUND);
        }

        log.debug("查询到分账入口路由 | initiatorPartnerCode={}", routeResult.getInitiatorPartnerCode());

        return AllocEntryRouteContext.ofRoute(
                routeResult.getEntryCode(),
                routeResult.getCreatePartnerCode(),
                routeResult.getBizType(),
                routeResult.getBizCode(),
                routeResult.getInitiatorPartnerCode()
        );
    }
}