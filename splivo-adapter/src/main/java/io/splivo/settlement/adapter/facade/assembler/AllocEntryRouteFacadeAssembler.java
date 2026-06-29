package io.splivo.settlement.adapter.facade.assembler;

import io.splivo.settlement.adapter.request.AddAllocEntryRouteRequest;
import io.splivo.settlement.adapter.request.DeleteAllocEntryRouteRequest;
import io.splivo.settlement.app.rule.command.AddAllocEntryRouteCommand;
import io.splivo.settlement.app.rule.command.DeleteAllocEntryRouteCommand;

/**
 * 分账入口路由命令门面组装器
 * <p>
 * 职责：负责Request→Command的转换（防腐层职责）
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/28
 */
public final class AllocEntryRouteFacadeAssembler {

    private AllocEntryRouteFacadeAssembler() {
        // 工具类，禁止实例化
    }

    /**
     * 将Request转换为Command（新增场景）
     *
     * @param request 新增分账入口路由请求
     * @return 新增分账入口路由命令
     */
    public static AddAllocEntryRouteCommand toCommand(AddAllocEntryRouteRequest request) {
        return AddAllocEntryRouteCommand.builder()
                .entryCode(request.entryCode())
                .createPartnerCode(request.createPartnerCode())
                .bizType(request.bizType())
                .bizCode(request.bizCode())
                .initiatorPartnerCode(request.initiatorPartnerCode())
                .initiatorPartnerName(request.initiatorPartnerName())
                .build();
    }

    /**
     * 将Request转换为Command（删除场景）
     *
     * @param request 删除分账入口路由请求
     * @return 删除分账入口路由命令
     */
    public static DeleteAllocEntryRouteCommand toDeleteCommand(DeleteAllocEntryRouteRequest request) {
        return DeleteAllocEntryRouteCommand.builder()
                .entryCode(request.entryCode())
                .createPartnerCode(request.createPartnerCode())
                .bizType(request.bizType())
                .bizCode(request.bizCode())
                .build();
    }
}
