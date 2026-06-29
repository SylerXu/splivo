package io.splivo.settlement.infrastructure.repository;

import java.util.Objects;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import io.splivo.settlement.domain.alloc.context.AddAllocEntryRouteContext;
import io.splivo.settlement.domain.alloc.repository.AllocEntryRouteRepository;
import io.splivo.settlement.domain.alloc.value.AllocEntryRouteResult;
import io.splivo.settlement.infrastructure.assembler.AllocEntryRouteInfraAssembler;
import io.splivo.settlement.infrastructure.assembler.convert.AllocEntryRouteInfraConvert;
import io.splivo.settlement.infrastructure.cache.route.AllocEntryRouteCacheInvalidateEvent;
import io.splivo.settlement.infrastructure.entity.AllocEntryRoutePO;
import io.splivo.settlement.infrastructure.mapper.logic.command.AllocEntryRouteLogicCommandMapper;
import io.splivo.settlement.infrastructure.mapper.logic.query.AllocEntryRouteLogicQueryMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Repository;

/**
 * 分账入口路由仓库实现（基础设施层）
 * <p>
 * 职责：实现领域接口，使用MyBatis进行数据访问
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/28
 */
@Slf4j
@Repository
@RequiredArgsConstructor
public class AllocEntryRouteRepositoryImpl implements AllocEntryRouteRepository {

    private final AllocEntryRouteLogicQueryMapper allocEntryRouteLogicQueryMapper;

    private final AllocEntryRouteLogicCommandMapper allocEntryRouteLogicCommandMapper;

    private final ApplicationEventPublisher eventPublisher;

    @Override
    public AllocEntryRouteResult findByEntryRouteUniqueKey(String entryCode, String createPartnerCode, Integer bizType, String bizCode) {
        // 构建查询条件
        LambdaQueryWrapper<AllocEntryRoutePO> wrapper = new LambdaQueryWrapper<AllocEntryRoutePO>()
                .eq(AllocEntryRoutePO::getEntryCode, entryCode)
                .eq(AllocEntryRoutePO::getCreatePartnerCode, createPartnerCode)
                .eq(AllocEntryRoutePO::getBizType, bizType)
                .eq(AllocEntryRoutePO::getBizCode, bizCode)
                .last("LIMIT 1");

        // 查询实体
        AllocEntryRoutePO entity = allocEntryRouteLogicQueryMapper.selectOne(wrapper);

        if (Objects.isNull(entity)) {
            return null;
        }
        else {
            return AllocEntryRouteInfraAssembler.toResult(entity);
        }
    }

    @Override
    public boolean save(AddAllocEntryRouteContext entity) {
        AllocEntryRoutePO po = AllocEntryRouteInfraConvert.INSTANCE.toPO(entity);
        int result = allocEntryRouteLogicCommandMapper.insert(po);
        log.info("保存分账入口路由 | entryCode={}, createPartnerCode={}, bizType={}, bizCode={}, result={}",
                entity.getEntryCode(), entity.getCreatePartnerCode(), entity.getBizType(), entity.getBizCode(), result > 0);

        // 数据变更后发布领域事件（事务提交后触发缓存失效）
        if (result > 0) {
            eventPublisher.publishEvent(new AllocEntryRouteCacheInvalidateEvent());
        }

        return result > 0;
    }

    @Override
    public boolean deleteByUniqueKey(String entryCode, String createPartnerCode, Integer bizType, String bizCode) {
        // 1. 先查询待删除的路由（用于缓存失效）
        var existing = findByEntryRouteUniqueKey(entryCode, createPartnerCode, bizType, bizCode);

        // 2. 使用逻辑删除（MyBatis-Plus会自动处理@TableLogic注解）
        LambdaUpdateWrapper<AllocEntryRoutePO> wrapper = new LambdaUpdateWrapper<AllocEntryRoutePO>()
                .eq(AllocEntryRoutePO::getEntryCode, entryCode)
                .eq(AllocEntryRoutePO::getCreatePartnerCode, createPartnerCode)
                .eq(AllocEntryRoutePO::getBizType, bizType)
                .eq(AllocEntryRoutePO::getBizCode, bizCode);

        int result = allocEntryRouteLogicCommandMapper.delete(wrapper);
        log.info("删除分账入口路由 | entryCode={}, createPartnerCode={}, bizType={}, bizCode={}, result={}",
                entryCode, createPartnerCode, bizType, bizCode, result > 0);

        // 3. 数据变更后发布领域事件（事务提交后触发缓存失效）
        if (result > 0 && existing != null) {
            eventPublisher.publishEvent(new AllocEntryRouteCacheInvalidateEvent());
        }

        return result > 0;
    }
}
