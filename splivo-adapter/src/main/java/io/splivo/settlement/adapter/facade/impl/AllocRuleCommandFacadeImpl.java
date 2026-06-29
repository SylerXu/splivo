package io.splivo.settlement.adapter.facade.impl;

import io.splivo.settlement.adapter.facade.AllocRuleCommandFacade;
import io.splivo.settlement.adapter.facade.assembler.AllocRuleFacadeAssembler;
import io.splivo.settlement.adapter.request.AddInitiatorAllocRuleRequest;
import io.splivo.settlement.adapter.request.DeleteInitiatorAllocRuleRequest;
import io.splivo.settlement.adapter.request.EditInitiatorAllocRuleRequest;
import io.splivo.settlement.adapter.request.EnableAllocRuleRequest;
import io.splivo.settlement.app.rule.service.AllocRuleCommandApplicationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

/**
 * 分账规则命令门面实现类
 * <p>
 * 专门处理分账规则的命令操作（增、删、改）
 * </p>
 *
 * @author Cyborg
 * @since 2025/11/28
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AllocRuleCommandFacadeImpl implements AllocRuleCommandFacade {

    private final AllocRuleCommandApplicationService allocRuleCommandApplicationService;

    @Override
    public void addInitiatorAllocRule(AddInitiatorAllocRuleRequest request) {
        // 1. 转换Request为Command
        var command = AllocRuleFacadeAssembler.toCommand(request);

        // 2. 调用应用层服务处理业务逻辑
        allocRuleCommandApplicationService.addInitiatorAllocRule(command);
    }

    @Override
    public void editInitiatorAllocRule(EditInitiatorAllocRuleRequest request) {
        // 1. 转换Request为Command
        var command = AllocRuleFacadeAssembler.toEditCommand(request);

        // 2. 调用应用层服务处理业务逻辑
        allocRuleCommandApplicationService.editInitiatorAllocRule(command);
    }

    @Override
    public void deleteInitiatorAllocRule(DeleteInitiatorAllocRuleRequest request) {
        // 1. 转换Request为Command
        var command = AllocRuleFacadeAssembler.toDeleteCommand(request);

        // 2. 调用应用层服务处理业务逻辑
        allocRuleCommandApplicationService.deleteInitiatorAllocRule(command);
    }


    @Override
    public void enableAllocRule(EnableAllocRuleRequest request) {
        // 1. 转换Request为Command
        var command = AllocRuleFacadeAssembler.toEnableCommand(request);

        // 2. 调用应用层服务处理业务逻辑
        allocRuleCommandApplicationService.enableAllocRule(command);
    }

}