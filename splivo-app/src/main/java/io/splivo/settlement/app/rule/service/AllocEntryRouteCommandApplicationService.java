package io.splivo.settlement.app.rule.service;

import io.splivo.settlement.app.rule.command.AddAllocEntryRouteCommand;
import io.splivo.settlement.app.rule.command.DeleteAllocEntryRouteCommand;
import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.error.AllocEntryRouteErrorCodeEnum;
import io.splivo.settlement.domain.alloc.context.AddAllocEntryRouteContext;
import io.splivo.settlement.domain.alloc.repository.AllocEntryRouteRepository;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.BooleanUtils;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 分账入口路由命令应用服务（Application层）
 * <p>
 * 职责：处理分账入口路由的命令操作，编排业务流程
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/28
 */
@Slf4j
@Service
public class AllocEntryRouteCommandApplicationService {

    private final AllocEntryRouteRepository allocEntryRouteRepository;

    public AllocEntryRouteCommandApplicationService(AllocEntryRouteRepository allocEntryRouteRepository) {
        this.allocEntryRouteRepository = allocEntryRouteRepository;
    }

    /**
     * 新增分账入口路由
     * <p>
     * 业务流程：
     * 1. 校验entry_code枚举值
     * 2. 检查是否已存在（根据唯一键）
     * 3. 保存到数据库（Repository会自动发布缓存失效事件）
     * </p>
     *
     * @param command 新增分账入口路由命令
     */
    @Transactional(rollbackFor = Exception.class)
    public void addAllocEntryRoute(AddAllocEntryRouteCommand command) {
        // 1. 校验命令参数
        command.validate();

        // 2. 检查是否已存在（根据唯一键）
        var existing = allocEntryRouteRepository.findByEntryRouteUniqueKey(
                command.getEntryCode(),
                command.getCreatePartnerCode(),
                command.getBizType(),
                command.getBizCode()
        );

        if (existing != null) {
            throw new BizException(AllocEntryRouteErrorCodeEnum.ALLOC_ENTRY_ROUTE_ALREADY_EXISTS);
        }

        // 3. 构建实体并保存（Repository会自动发布缓存失效事件）
        var context = AddAllocEntryRouteContext.builder()
                .entryCode(command.getEntryCode())
                .createPartnerCode(command.getCreatePartnerCode())
                .bizType(command.getBizType())
                .bizCode(command.getBizCode())
                .initiatorPartnerCode(command.getInitiatorPartnerCode())
                .initiatorPartnerName(command.getInitiatorPartnerName())
                .build();

        boolean save = allocEntryRouteRepository.save(context);
        if (BooleanUtils.isFalse(save)) {
            throw new BizException(AllocEntryRouteErrorCodeEnum.SAVE_ALLOC_ENTRY_ROUTE_FAILED);
        }


        log.info("新增分账入口路由成功 | entryCode={}, createPartnerCode={}, bizType={}, bizCode={}, initiatorPartnerCode={}",
                command.getEntryCode(), command.getCreatePartnerCode(), command.getBizType(),
                command.getBizCode(), command.getInitiatorPartnerCode());
    }

    /**
     * 删除分账入口路由
     * <p>
     * 业务流程：
     * 1. 校验entry_code枚举值
     * 2. 检查是否存在
     * 3. 逻辑删除（Repository会自动发布缓存失效事件）
     * </p>
     *
     * @param command 删除分账入口路由命令
     */
    @Transactional(rollbackFor = Exception.class)
    public void deleteAllocEntryRoute(DeleteAllocEntryRouteCommand command) {
        // 1. 校验命令参数
        command.validate();

        // 2. 检查是否存在
        var existing = allocEntryRouteRepository.findByEntryRouteUniqueKey(
                command.getEntryCode(),
                command.getCreatePartnerCode(),
                command.getBizType(),
                command.getBizCode()
        );

        if (existing == null) {
            throw new BizException(AllocEntryRouteErrorCodeEnum.ALLOC_ENTRY_ROUTE_NOT_FOUND);
        }

        // 3. 逻辑删除（Repository会自动发布缓存失效事件）
        boolean deleted = allocEntryRouteRepository.deleteByUniqueKey(
                command.getEntryCode(),
                command.getCreatePartnerCode(),
                command.getBizType(),
                command.getBizCode()
        );

        if (BooleanUtils.isFalse(deleted)) {
            throw new BizException(AllocEntryRouteErrorCodeEnum.DELETE_ALLOC_ENTRY_ROUTE_FAILED);
        }

        log.info("删除分账入口路由成功 | entryCode={}, createPartnerCode={}, bizType={}, bizCode={}",
                command.getEntryCode(), command.getCreatePartnerCode(), command.getBizType(), command.getBizCode());
    }
}
