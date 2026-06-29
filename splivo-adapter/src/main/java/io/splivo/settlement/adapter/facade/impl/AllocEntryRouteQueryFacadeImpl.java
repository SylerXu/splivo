package io.splivo.settlement.adapter.facade.impl;

import io.splivo.settlement.adapter.facade.AllocEntryRouteQueryFacade;
import io.splivo.settlement.adapter.facade.assembler.QueryMPRecoverSiteFacadeAssembler;
import io.splivo.settlement.adapter.request.QueryMPRecoverSiteRequest;
import io.splivo.settlement.adapter.vo.QueryMPRecoverSiteVo;
import io.splivo.settlement.app.rule.service.AllocEntryRouteQueryApplicationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

/**
 * 分账入口路由查询门面实现类
 * <p>
 * 协调Service完成分账入口路由相关的查询业务流程，负责数据转换
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/28
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AllocEntryRouteQueryFacadeImpl implements AllocEntryRouteQueryFacade {

    private final AllocEntryRouteQueryApplicationService allocEntryRouteQueryApplicationService;

    @Override
    public QueryMPRecoverSiteVo queryMPRecoverSite(QueryMPRecoverSiteRequest request) {
        // 1. 使用Assembler将Request转换为Query对象
        var query = QueryMPRecoverSiteFacadeAssembler.toQuery(request);

        // 2. 调用应用层服务查询（防腐层）
        var dto = allocEntryRouteQueryApplicationService.queryMPRecoverSite(query);

        // 3. 使用Assembler进行DTO到VO的转换
        return QueryMPRecoverSiteFacadeAssembler.toVo(dto);
    }
}
