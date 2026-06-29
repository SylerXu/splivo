package io.splivo.settlement.adapter.facade.impl;

import java.util.List;

import io.splivo.settlement.adapter.facade.AllocRuleQueryFacade;
import io.splivo.settlement.adapter.facade.assembler.AllocRuleQueryFacadeAssembler;
import io.splivo.settlement.adapter.request.GroupCodeQueryRequest;
import io.splivo.settlement.adapter.request.PageQueryAllocRuleListRequest;
import io.splivo.settlement.adapter.request.QueryAllocPartnerRequest;
import io.splivo.settlement.adapter.request.QueryInitiatorAllocRuleDetailRequest;
import io.splivo.settlement.adapter.vo.PageQueryAllocRuleListVo;
import io.splivo.settlement.adapter.vo.QueryAllocPartnerVo;
import io.splivo.settlement.adapter.vo.QueryAllocRuleGroupVo;
import io.splivo.settlement.adapter.vo.QueryInitiatorAllocRuleDetailVo;
import io.splivo.settlement.app.rule.service.AllocRuleQueryApplicationService;
import io.splivo.settlement.common.core.PageResult;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Component;

/**
 * 分账规则查询门面实现类
 * <p>
 * 专门处理分账规则的查询操作
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/24 17:09
 */
@Component
@RequiredArgsConstructor
public class AllocRuleQueryFacadeImpl implements AllocRuleQueryFacade {

    private final AllocRuleQueryApplicationService allocRuleQueryApplicationService;

    @Override
    public PageResult<PageQueryAllocRuleListVo> pageQueryAllocRuleList(PageQueryAllocRuleListRequest request) {
        // 1. 转换Request参数
        // 2. 调用应用层服务进行查询
        var dtoPageResult = allocRuleQueryApplicationService.pageQueryAllocRuleList(
                request.getBizType(),
                request.getBizCode(),
                request.getCreatePartnerCode(),
                request.getInitiatorPartnerCode(),
                request.getPageNo(),
                request.getPageSize()
        );

        // 3. 构建VO并返回
        return AllocRuleQueryFacadeAssembler.buildPageQueryAllocRuleListPageResult(dtoPageResult);
    }

    @Override
    public List<QueryAllocPartnerVo> queryAllocPartner(QueryAllocPartnerRequest request) {
        // 1. 构建应用层查询参数DTO
        var queryDto = AllocRuleQueryFacadeAssembler.buildQueryAllocPartnerQueryDto(request);

        // 2. 调用应用层服务进行查询
        var dtoList = allocRuleQueryApplicationService.queryAllocPartner(queryDto);

        // 3. 构建VO并返回
        return AllocRuleQueryFacadeAssembler.buildQueryAllocPartnerVo(dtoList);
    }

    @Override
    public List<QueryInitiatorAllocRuleDetailVo> queryInitiatorAllocRuleDetail(
            QueryInitiatorAllocRuleDetailRequest request) {
        // 1. 构建应用层查询参数DTO
        var queryDto = AllocRuleQueryFacadeAssembler.buildQueryInitiatorAllocRuleDetailQueryDto(request);

        // 2. 调用应用层服务进行查询
        var dtoList = allocRuleQueryApplicationService.queryInitiatorAllocRuleDetail(queryDto);

        // 3. 构建VO并返回
        return AllocRuleQueryFacadeAssembler.buildQueryInitiatorAllocRuleDetailVo(dtoList);
    }

    @Override
    public QueryAllocRuleGroupVo queryAllocRuleGroup(GroupCodeQueryRequest request) {
        // 1. 构建应用层查询参数DTO
        var queryDto = AllocRuleQueryFacadeAssembler.buildQueryAllocRuleGroupQueryDto(request);

        // 2. 调用应用层服务进行查询
        var dto = allocRuleQueryApplicationService.queryAllocRuleGroup(queryDto);

        // 3. 构建VO并返回
        return AllocRuleQueryFacadeAssembler.buildQueryAllocRuleGroupVo(dto);
    }
}
