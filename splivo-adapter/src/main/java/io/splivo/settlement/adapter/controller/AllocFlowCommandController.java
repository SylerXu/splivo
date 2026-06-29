package io.splivo.settlement.adapter.controller;

import io.splivo.settlement.adapter.facade.AllocFlowFacade;
import io.splivo.settlement.adapter.log.ControllerLoggable;
import io.splivo.settlement.adapter.request.AllocOrderCreateAndPayRequestV2;
import io.splivo.settlement.adapter.request.DoAllocOrdersRequest;
import io.splivo.settlement.adapter.response.AllocOrderCreateAndPayResponseV2;
import io.splivo.settlement.adapter.response.DoAllocOrdersResponse;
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
 * 分账流程控制器
 * 提供分账订单创建等核心业务接口
 *
 * @author Cyborg
 * @since 2025/7/18 14:52
 */
@RestController
@RequestMapping("/allocFlow")
@RequiredArgsConstructor
@Validated
@Tag(name = "分账流程管理")
public class AllocFlowCommandController {

    private final AllocFlowFacade allocFlowFacade;

    /**
     * 创建分账订单并支付V2（支持动态支付方式选择）
     *
     * @param request 分账订单创建并支付请求V2
     * @return 分账订单创建并支付响应V2
     */
    @PostMapping("/createAndPayV2")
    @Operation(summary = "创建分账订单并支付V2")
    @ControllerLoggable
    public Result<AllocOrderCreateAndPayResponseV2> createAndPayAllocOrderV2(@Valid @RequestBody AllocOrderCreateAndPayRequestV2 request) {
        var response = allocFlowFacade.createAndPayAllocOrderV2(request);
        return Res.ok(response);
    }

    /**
     * 批量创建分账订单并调用Bill服务下单
     *
     * @param request 批量创建分账订单并下单请求
     * @return 批量创建分账订单并下单响应
     */
    @PostMapping("/doAllocOrders")
    @Operation(summary = "批量创建分账订单并下单")
    @ControllerLoggable
    public Result<DoAllocOrdersResponse> doAllocOrders(@Valid @RequestBody DoAllocOrdersRequest request) {
        var response = allocFlowFacade.doAllocOrders(request);
        return Res.ok(response);
    }
}