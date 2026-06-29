package io.splivo.settlement.adapter.facade.impl;

import io.splivo.settlement.adapter.facade.AllocEntryRouteCommandFacade;
import io.splivo.settlement.adapter.facade.assembler.AllocEntryRouteFacadeAssembler;
import io.splivo.settlement.adapter.request.AddAllocEntryRouteRequest;
import io.splivo.settlement.adapter.request.DeleteAllocEntryRouteRequest;
import io.splivo.settlement.app.rule.service.AllocEntryRouteCommandApplicationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

/**
 * 分账入口路由命令门面实现类
 * <p>
 * 专门处理分账入口路由的命令操作（增、删）
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/28
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AllocEntryRouteCommandFacadeImpl implements AllocEntryRouteCommandFacade {

    private final AllocEntryRouteCommandApplicationService allocEntryRouteCommandApplicationService;

    @Override
    public void addAllocEntryRoute(AddAllocEntryRouteRequest request) {
        // 1. 转换Request为Command
        var command = AllocEntryRouteFacadeAssembler.toCommand(request);

        // 2. 调用应用层服务处理业务逻辑
        allocEntryRouteCommandApplicationService.addAllocEntryRoute(command);
    }

    @Override
    public void deleteAllocEntryRoute(DeleteAllocEntryRouteRequest request) {
        // 1. 转换Request为Command
        var command = AllocEntryRouteFacadeAssembler.toDeleteCommand(request);

        // 2. 调用应用层服务处理业务逻辑
        allocEntryRouteCommandApplicationService.deleteAllocEntryRoute(command);
    }
}
