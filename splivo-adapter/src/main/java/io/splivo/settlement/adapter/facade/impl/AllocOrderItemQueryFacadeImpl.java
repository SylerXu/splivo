package io.splivo.settlement.adapter.facade.impl;

import java.util.List;

import io.splivo.settlement.adapter.facade.AllocOrderItemQueryFacade;
import io.splivo.settlement.adapter.facade.assembler.AllocOrderItemQueryFacadeAssembler;
import io.splivo.settlement.adapter.request.PageQueryAllocOrderItemBySourceOrderCodeRequestV2;
import io.splivo.settlement.adapter.request.PageQueryAllocOrderItemRequestV2;
import io.splivo.settlement.adapter.request.QueryAllocOrderItemByAllocOrderCodeRequest;
import io.splivo.settlement.adapter.vo.AllocOrderItemQueryVo;
import io.splivo.settlement.adapter.vo.PageQueryAllocOrderItemBySourceOrderCodeVo;
import io.splivo.settlement.adapter.vo.PageQueryAllocOrderItemVo;
import io.splivo.settlement.app.alloc.service.AllocOrderItemQueryApplicationService;
import io.splivo.settlement.common.core.PageResult;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Component;

/**
 * 分账订单明细查询门面实现类
 * <p>
 * 专门处理分账订单明细的查询操作
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Component
@RequiredArgsConstructor
public class AllocOrderItemQueryFacadeImpl implements AllocOrderItemQueryFacade {

    private final AllocOrderItemQueryApplicationService allocOrderItemQueryApplicationService;

    @Override
    public PageResult<PageQueryAllocOrderItemVo> pageQueryAllocOrderItemV2(PageQueryAllocOrderItemRequestV2 request) {
        // 1. 将Request转换为应用层查询参数DTO
        var queryDto = AllocOrderItemQueryFacadeAssembler.buildPageQueryAllocOrderItemQueryDtoFromRequest(request);

        // 2. 调用应用层服务进行查询
        var dtoPageResult = allocOrderItemQueryApplicationService.pageQueryAllocOrderItemV2(queryDto);

        // 3. 将DTO转换为VO并返回
        return AllocOrderItemQueryFacadeAssembler.toPageResult(dtoPageResult);
    }

    @Override
    public List<AllocOrderItemQueryVo> queryByAllocOrderCode(QueryAllocOrderItemByAllocOrderCodeRequest request) {
        // 1. 将Request转换为应用层查询参数DTO
        var queryDto = AllocOrderItemQueryFacadeAssembler.buildQueryAllocOrderItemByAllocOrderCodeQueryDtoFromRequest(request);

        // 2. 调用应用层服务进行查询
        var dtoList = allocOrderItemQueryApplicationService.queryByAllocOrderCode(queryDto);

        // 3. 将DTO转换为VO并返回
        return AllocOrderItemQueryFacadeAssembler.buildAllocOrderItemQueryVoList(dtoList);
    }

    @Override
    public PageResult<PageQueryAllocOrderItemBySourceOrderCodeVo> queryBySourceOrderCodesV2(
            PageQueryAllocOrderItemBySourceOrderCodeRequestV2 request) {
        // 1. 构建应用层查询参数DTO
        var queryDto = AllocOrderItemQueryFacadeAssembler.buildQueryBySourceOrderCodesV2QueryDto(request);

        // 2. 调用应用层服务进行查询
        var dtoPageResult = allocOrderItemQueryApplicationService.queryBySourceOrderCodesV2(queryDto);

        // 3. 构建VO并返回
        return AllocOrderItemQueryFacadeAssembler.buildPageQueryAllocOrderItemBySourceOrderCodePageResult(dtoPageResult);
    }
}
