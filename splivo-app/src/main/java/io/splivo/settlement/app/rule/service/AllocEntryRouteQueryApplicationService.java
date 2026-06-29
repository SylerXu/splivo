package io.splivo.settlement.app.rule.service;

import io.splivo.settlement.app.rule.assembler.QueryMPRecoverSiteAppAssembler;
import io.splivo.settlement.app.rule.dto.QueryMPRecoverSiteDto;
import io.splivo.settlement.app.rule.query.QueryMPRecoverSiteQuery;
import io.splivo.settlement.domain.alloc.context.AllocEntryRouteContext;
import io.splivo.settlement.domain.alloc.repository.AllocEntryRouteLocalRepository;
import io.splivo.settlement.domain.alloc.value.AllocEntryRouteResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

/**
 * 分账入口路由查询应用服务（Application层）
 * <p>
 * 职责：编排分账入口路由查询流程，协调仓库完成数据查询和转换
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/28
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AllocEntryRouteQueryApplicationService {

    private final AllocEntryRouteLocalRepository allocEntryRouteLocalRepository;

    /**
     * 查询MP追缴站点
     *
     * @param query 查询MP追缴站点查询对象
     * @return MP追缴站点DTO
     */
    public QueryMPRecoverSiteDto queryMPRecoverSite(QueryMPRecoverSiteQuery query) {
        // 1. 构建查询上下文（用于查询场景，initiatorPartnerCode为null）
        AllocEntryRouteContext context = AllocEntryRouteContext.forEntryRouteQuery(
                query.getEntryCode(),
                query.getCreatePartnerCode(),
                query.getBizType(),
                query.getBizCode()
        );

        // 2. 使用本地缓存仓库查询到对应的result
        AllocEntryRouteResult result = allocEntryRouteLocalRepository.findByEntryRouteUniqueKeyWithCache(context);

        // 3. 使用assembler转成dto
        return QueryMPRecoverSiteAppAssembler.toDto(result);
    }
}
