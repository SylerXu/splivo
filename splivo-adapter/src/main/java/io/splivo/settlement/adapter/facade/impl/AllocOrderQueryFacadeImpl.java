package io.splivo.settlement.adapter.facade.impl;

import io.splivo.settlement.adapter.facade.AllocOrderQueryFacade;
import io.splivo.settlement.adapter.facade.assembler.AllocOrderQueryFacadeAssembler;
import io.splivo.settlement.adapter.request.PageQueryAllocOrderRequestV2;
import io.splivo.settlement.adapter.vo.PageQueryAllocOrderVo;
import io.splivo.settlement.app.alloc.service.AllocOrderQueryApplicationService;
import io.splivo.settlement.common.core.PageResult;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Component;

/**
 * 分账订单查询门面实现类
 * <p>
 * 专门处理分账订单的查询操作
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Component
@RequiredArgsConstructor
public class AllocOrderQueryFacadeImpl implements AllocOrderQueryFacade {

    private final AllocOrderQueryApplicationService allocOrderQueryApplicationService;

    @Override
    public PageResult<PageQueryAllocOrderVo> pageQueryAllocOrderV2(PageQueryAllocOrderRequestV2 request) {
        // 1. 将Request转换为应用层查询参数DTO
        var queryDto = AllocOrderQueryFacadeAssembler.toQueryDto(request);

        // 2. 调用应用层服务进行查询
        var dtoPageResult = allocOrderQueryApplicationService.pageQueryAllocOrderV2(queryDto);

        // 3. 将DTO转换为VO并返回
        return AllocOrderQueryFacadeAssembler.toPageResult(dtoPageResult);
    }
}
