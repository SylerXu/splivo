package io.splivo.settlement.adapter.controller;

import java.util.List;

import io.splivo.settlement.adapter.facade.AllocRefundQueryFacade;
import io.splivo.settlement.adapter.request.PageQueryAllocRefundRequest;
import io.splivo.settlement.adapter.request.QuerySourceOrderAllocRefundRequest;
import io.splivo.settlement.adapter.vo.PageQueryAllocRefundVo;
import io.splivo.settlement.adapter.vo.QuerySourceOrderAllocRefundVo;
import io.splivo.settlement.common.core.PageResult;
import io.splivo.settlement.common.core.Res;
import io.splivo.settlement.common.core.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 分账退款查询控制器
 *
 * @author Cyborg
 * @since 2025/10/28
 */
@RestController
@RequestMapping("/allocRefund")
@RequiredArgsConstructor
@Validated
@Tag(name = "分账退款查询")
public class AllocRefundQueryController {

    private final AllocRefundQueryFacade allocRefundQueryFacade;

    /**
     * 分页查询分账退款记录
     *
     * @param request 分页查询请求
     * @return 分页查询结果
     */
    @PostMapping("/pageQuery")
    @Operation(summary = "分页查询分账退款记录")
    public Result<PageResult<PageQueryAllocRefundVo>> pageQueryAllocRefund(
            @Valid @RequestBody PageQueryAllocRefundRequest request) {
        PageResult<PageQueryAllocRefundVo> result = allocRefundQueryFacade.pageQueryAllocRefund(request);
        return Res.ok(result);
    }

    /**
     * 查询源订单分账退款信息
     *
     * @param request 查询请求
     * @return 分账明细退款信息列表
     */
    @PostMapping("/querySourceOrder")
    @Operation(summary = "查询源订单分账退款信息")
    public Result<List<QuerySourceOrderAllocRefundVo>> querySourceOrderAllocRefund(
            @Valid @RequestBody QuerySourceOrderAllocRefundRequest request) {
        List<QuerySourceOrderAllocRefundVo> result = allocRefundQueryFacade.querySourceOrderAllocRefund(request);
        return Res.ok(result);
    }
}
