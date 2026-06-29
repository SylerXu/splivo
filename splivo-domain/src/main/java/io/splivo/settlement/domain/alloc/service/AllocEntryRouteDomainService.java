package io.splivo.settlement.domain.alloc.service;

import java.util.List;

import com.google.common.base.Strings;
import io.splivo.settlement.common.exception.CustomMessageBizException;
import io.splivo.settlement.domain.alloc.context.AllocEntryRouteContext;
import io.splivo.settlement.domain.alloc.strategy.AllocEntryRouter;
import io.splivo.settlement.domain.alloc.value.AllocEntryRouteIntent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

/**
 * 分账入口路由领域服务（领域层）
 * <p>
 * 职责：根据路由意图，使用路由器策略执行路由，返回分账入口路由上下文
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/15 15:55
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AllocEntryRouteDomainService {

    private final List<AllocEntryRouter> routers;

    /**
     * 根据路由意图进行分账入口路由
     * <p>
     * 使用策略模式，通过路由器注册表选择合适的路由器执行路由
     *
     * @param intent 路由意图
     * @return 分账入口路由上下文
     */
    public AllocEntryRouteContext route(AllocEntryRouteIntent intent) {
        for (AllocEntryRouter router : routers) {
            if (router.match(intent)) {
                return router.route(intent);
            }
        }

        // 没有匹配的路由器，抛出异常
        String message = Strings.lenientFormat("分账入口路由参数不完整 | initiatorPartnerCode=%s, createPartnerCode=%s, allocEntryCode=%s, bizType=%s, bizCode=%s",
                intent.initiatorPartnerCode(),
                intent.createPartnerCode(),
                intent.allocEntryCode(),
                intent.bizType(),
                intent.bizCode());
        throw new CustomMessageBizException(message);
    }
}
