package io.splivo.settlement.adapter.controller;

import java.util.List;

import io.splivo.settlement.adapter.facade.AllocOrderItemQueryFacade;
import io.splivo.settlement.adapter.request.PageQueryAllocOrderItemBySourceOrderCodeRequestV2;
import io.splivo.settlement.adapter.request.PageQueryAllocOrderItemRequestV2;
import io.splivo.settlement.adapter.request.QueryAllocOrderItemByAllocOrderCodeRequest;
import io.splivo.settlement.adapter.vo.AllocOrderItemQueryVo;
import io.splivo.settlement.adapter.vo.PageQueryAllocOrderItemBySourceOrderCodeVo;
import io.splivo.settlement.adapter.vo.PageQueryAllocOrderItemVo;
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
 * 分账订单明细管理控制器
 *
 * @author Cyborg
 * @since 2025/7/17 20:25
 */
@RestController
@RequestMapping("/allocOrderItem")
@RequiredArgsConstructor
@Validated
@Tag(name = "分账订单明细查询")
public class AllocOrderItemQueryController {

    private final AllocOrderItemQueryFacade allocOrderItemQueryFacade;

    /**
     * 分页查询分账订单明细V2
     *
     * @param request 分页查询分账订单明细请求V2
     * @return 分页查询结果
     */
    @PostMapping("/pageV2")
    @Operation(summary = "分页查询分账订单明细V2")
    public Result<PageResult<PageQueryAllocOrderItemVo>> pageQueryAllocOrderItemV2(
            @Valid @RequestBody PageQueryAllocOrderItemRequestV2 request) {
        PageResult<PageQueryAllocOrderItemVo> response = allocOrderItemQueryFacade.pageQueryAllocOrderItemV2(request);
        return Res.ok(response);
    }

    /**
     * 按分账订单号查询明细
     *
     * @param request 查询请求
     * @return 分账明细列表
     */
    @PostMapping("/queryByAllocOrderCode")
    @Operation(summary = "按分账订单号查询明细")
    public Result<List<AllocOrderItemQueryVo>> queryByAllocOrderCode(
            @Valid @RequestBody QueryAllocOrderItemByAllocOrderCodeRequest request) {
        List<AllocOrderItemQueryVo> response = allocOrderItemQueryFacade.queryByAllocOrderCode(request);
        return Res.ok(response);
    }

    /**
     * 根据源订单编码列表分页查询分账明细及规则V2
     *
     * @param request 查询请求参数
     * @return 分页查询分账明细及规则响应（精简版）
     */
    @PostMapping("/queryBySourceOrderCodesV2")
    @Operation(summary = "根据源订单编码列表分页查询分账明细及规则V2")
    public Result<PageResult<PageQueryAllocOrderItemBySourceOrderCodeVo>> queryBySourceOrderCodesV2(
            @Valid @RequestBody PageQueryAllocOrderItemBySourceOrderCodeRequestV2 request) {
        PageResult<PageQueryAllocOrderItemBySourceOrderCodeVo> response = allocOrderItemQueryFacade.queryBySourceOrderCodesV2(request);
        return Res.ok(response);
    }
}