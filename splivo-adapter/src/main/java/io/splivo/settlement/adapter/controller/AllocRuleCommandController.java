package io.splivo.settlement.adapter.controller;

import io.splivo.settlement.adapter.facade.AllocRuleCommandFacade;
import io.splivo.settlement.adapter.log.ControllerLoggable;
import io.splivo.settlement.adapter.request.AddInitiatorAllocRuleRequest;
import io.splivo.settlement.adapter.request.DeleteInitiatorAllocRuleRequest;
import io.splivo.settlement.adapter.request.EditInitiatorAllocRuleRequest;
import io.splivo.settlement.adapter.request.EnableAllocRuleRequest;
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
 * 分账规则管理控制器
 * 专门处理分账规则的增删改操作，与查询逻辑分离
 * 使用SpringBoot3现代注解和语法
 *
 * @author Cyborg
 * @since 2025/7/17 21:30
 */
@RestController
@RequestMapping("/allocRuleManagement")
@RequiredArgsConstructor
@Validated
@Tag(name = "分账规则管理")
public class AllocRuleCommandController {

    private final AllocRuleCommandFacade allocRuleCommandFacade;

    /**
     * 新增支付发起方分账规则（增量添加）
     *
     * @param request 新增支付发起方分账规则请求
     * @return 成功响应
     */
    @PostMapping("/addInitiatorAllocRule")
    @Operation(summary = "新增支付发起方分账规则（增量添加）")
    @ControllerLoggable
    public Result<Void> addInitiatorAllocRule(@Valid @RequestBody AddInitiatorAllocRuleRequest request) {
        allocRuleCommandFacade.addInitiatorAllocRule(request);
        return Res.ok();
    }

    /**
     * 编辑支付发起方分账规则
     *
     * @param request 编辑支付发起方分账规则请求
     * @return 成功响应
     */
    @PostMapping("/editInitiatorAllocRule")
    @Operation(summary = "编辑支付发起方分账规则")
    @ControllerLoggable
    public Result<Void> editInitiatorAllocRule(@Valid @RequestBody EditInitiatorAllocRuleRequest request) {
        allocRuleCommandFacade.editInitiatorAllocRule(request);
        return Res.ok();
    }


    /**
     * 删除支付发起方分账规则
     *
     * @param request 删除支付发起方分账规则请求
     * @return 成功响应
     */
    @PostMapping("/deleteInitiatorAllocRule")
    @Operation(summary = "删除支付发起方分账规则")
    @ControllerLoggable
    public Result<Void> deleteInitiatorAllocRule(@Valid @RequestBody DeleteInitiatorAllocRuleRequest request) {
        allocRuleCommandFacade.deleteInitiatorAllocRule(request);
        return Res.ok();
    }

    /**
     * 根据分组编码启用/禁用分账规则
     *
     * @param request 启用/禁用分账规则请求
     * @return 无返回内容
     */
    @PostMapping("/enable")
    @Operation(summary = "根据分组编码启用/禁用分账规则")
    public Result<Void> enableAllocRule(@Valid @RequestBody EnableAllocRuleRequest request) {
        allocRuleCommandFacade.enableAllocRule(request);
        return Res.ok();
    }
}