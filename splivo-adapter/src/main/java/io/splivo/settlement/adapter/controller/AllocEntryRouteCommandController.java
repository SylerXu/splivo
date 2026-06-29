package io.splivo.settlement.adapter.controller;

import io.splivo.settlement.adapter.facade.AllocEntryRouteCommandFacade;
import io.splivo.settlement.adapter.request.AddAllocEntryRouteRequest;
import io.splivo.settlement.adapter.request.DeleteAllocEntryRouteRequest;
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
 * 分账入口路由管理控制器
 * 专门处理分账入口路由的增删操作
 *
 * @author Cyborg
 * @since 2026/1/28
 */
@RestController
@RequestMapping("/allocEntryRouteManagement")
@RequiredArgsConstructor
@Validated
@Tag(name = "分账入口路由管理")
public class AllocEntryRouteCommandController {

    private final AllocEntryRouteCommandFacade allocEntryRouteCommandFacade;

    /**
     * 新增分账入口路由
     *
     * @param request 新增分账入口路由请求
     * @return 成功响应
     */
    @PostMapping("/add")
    @Operation(summary = "新增分账入口路由")
    public Result<Void> addAllocEntryRoute(@Valid @RequestBody AddAllocEntryRouteRequest request) {
        allocEntryRouteCommandFacade.addAllocEntryRoute(request);
        return Res.ok();
    }

    /**
     * 删除分账入口路由
     *
     * @param request 删除分账入口路由请求
     * @return 成功响应
     */
    @PostMapping("/delete")
    @Operation(summary = "删除分账入口路由")
    public Result<Void> deleteAllocEntryRoute(@Valid @RequestBody DeleteAllocEntryRouteRequest request) {
        allocEntryRouteCommandFacade.deleteAllocEntryRoute(request);
        return Res.ok();
    }
}
