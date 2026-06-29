package io.splivo.settlement.adapter.facade.impl;

import java.util.List;

import io.splivo.settlement.adapter.facade.AllocRefundQueryFacade;
import io.splivo.settlement.adapter.facade.assembler.AllocRefundQueryFacadeAssembler;
import io.splivo.settlement.adapter.request.PageQueryAllocRefundRequest;
import io.splivo.settlement.adapter.request.QuerySourceOrderAllocRefundRequest;
import io.splivo.settlement.adapter.vo.PageQueryAllocRefundVo;
import io.splivo.settlement.adapter.vo.QuerySourceOrderAllocRefundVo;
import io.splivo.settlement.app.refund.AllocRefundQueryApplicationService;
import io.splivo.settlement.common.core.PageResult;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Component;

/**
 * 分账退款查询门面实现类
 * <p>
 * 专门处理分账退款的查询操作
 * </p>
 *
 * @author Cyborg
 * @since 2025/10/28
 */
@Component
@RequiredArgsConstructor
public class AllocRefundQueryFacadeImpl implements AllocRefundQueryFacade {

    private final AllocRefundQueryApplicationService allocRefundQueryApplicationService;

    @Override
    public List<QuerySourceOrderAllocRefundVo> querySourceOrderAllocRefund(
            QuerySourceOrderAllocRefundRequest request) {
        // 调用应用层服务进行查询
        var dtos = allocRefundQueryApplicationService.querySourceOrderAllocRefund(request.getSourceOrderCode());

        // 将DTO转换为VO并返回
        return AllocRefundQueryFacadeAssembler.toSourceOrderVoList(dtos);
    }

    @Override
    public PageResult<PageQueryAllocRefundVo> pageQueryAllocRefund(PageQueryAllocRefundRequest request) {
        // 1. 将Request转换为应用层查询参数DTO
        var queryDto = AllocRefundQueryFacadeAssembler.toQueryDto(request);

        // 2. 调用应用层服务进行查询
        var dtoPageResult = allocRefundQueryApplicationService.pageQueryAllocRefund(queryDto);

        // 3. 将DTO转换为VO并返回
        return AllocRefundQueryFacadeAssembler.toPageResult(dtoPageResult);
    }
}
