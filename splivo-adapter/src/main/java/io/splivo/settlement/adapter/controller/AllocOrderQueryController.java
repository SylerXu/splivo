package io.splivo.settlement.adapter.controller;

import io.splivo.settlement.adapter.facade.AllocOrderQueryFacade;
import io.splivo.settlement.adapter.request.PageQueryAllocOrderRequestV2;
import io.splivo.settlement.adapter.vo.PageQueryAllocOrderVo;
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
 * 分账订单管理控制器
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@RestController
@RequestMapping("/allocOrder")
@RequiredArgsConstructor
@Validated
@Tag(name = "分账订单查询")
public class AllocOrderQueryController {

    private final AllocOrderQueryFacade allocOrderQueryFacade;

    /**
     * 分页查询分账订单V2
     *
     * @param request 分页查询分账订单请求V2
     * @return 分页查询结果
     */
    @PostMapping("/pageV2")
    @Operation(summary = "分页查询分账订单V2")
    public Result<PageResult<PageQueryAllocOrderVo>> pageQueryAllocOrderV2(
            @Valid @RequestBody PageQueryAllocOrderRequestV2 request) {
        PageResult<PageQueryAllocOrderVo> response = allocOrderQueryFacade.pageQueryAllocOrderV2(request);
        return Res.ok(response);
    }
}
