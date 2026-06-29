package io.splivo.settlement.adapter.controller;

import io.splivo.settlement.adapter.facade.AllocEntryRouteQueryFacade;
import io.splivo.settlement.adapter.request.QueryMPRecoverSiteRequest;
import io.splivo.settlement.adapter.vo.QueryMPRecoverSiteVo;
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
 * 分账入口路由查询控制器
 * 提供分账入口路由相关的查询接口
 *
 * @author Cyborg
 * @since 2026/1/28
 */
@RestController
@RequestMapping("/allocEntryRoute")
@RequiredArgsConstructor
@Validated
@Tag(name = "分账入口路由查询")
public class AllocEntryRouteQueryController {

    private final AllocEntryRouteQueryFacade allocEntryRouteQueryFacade;

    /**
     * 查询MP追缴站点
     * <p>
     * 根据用户触达入口编码、规则归属方编码、业务类型和业务编码查询MP追缴站点信息
     * </p>
     *
     * @param request 查询MP追缴站点请求
     * @return MP追缴站点信息
     */
    @PostMapping("/queryMPRecoverSite")
    @Operation(summary = "查询MP追缴站点")
    public Result<QueryMPRecoverSiteVo> queryMPRecoverSite(@Valid @RequestBody QueryMPRecoverSiteRequest request) {
        QueryMPRecoverSiteVo response = allocEntryRouteQueryFacade.queryMPRecoverSite(request);
        return Res.ok(response);
    }
}
