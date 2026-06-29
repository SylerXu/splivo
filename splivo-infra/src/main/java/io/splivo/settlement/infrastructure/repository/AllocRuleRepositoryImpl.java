package io.splivo.settlement.infrastructure.repository;

import java.time.LocalDateTime;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import io.splivo.settlement.common.enums.DeleteFlagEnum;
import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.error.AllocRuleErrorCodeEnum;
import io.splivo.settlement.domain.rule.repository.AllocRuleRepository;
import io.splivo.settlement.domain.rule.value.AllocRuleDbInfo;
import io.splivo.settlement.domain.rule.value.AllocRuleEntity;
import io.splivo.settlement.domain.rule.value.AllocRuleGroupEnableInfo;
import io.splivo.settlement.infrastructure.assembler.AllocRuleInfraAssembler;
import io.splivo.settlement.infrastructure.cache.rule.AllocRuleCacheInvalidateEvent;
import io.splivo.settlement.infrastructure.entity.AllocRulePO;
import io.splivo.settlement.infrastructure.mapper.logic.command.AllocRuleLogicCommandMapper;
import io.splivo.settlement.infrastructure.mapper.manual.query.AllocRuleManualQueryMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.collections4.IterableUtils;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 * 分账规则仓库实现（基础设施层）
 * <p>
 * 职责：实现领域接口，使用MyBatis进行数据访问
 * </p>
 *
 * @author Cyborg
 * @since 2025/11/14
 */
@Slf4j
@Repository
@RequiredArgsConstructor
public class AllocRuleRepositoryImpl implements AllocRuleRepository {

    private final AllocRuleManualQueryMapper mapper;

    private final AllocRuleLogicCommandMapper allocRuleLogicCommandMapper;

    private final ApplicationEventPublisher eventPublisher;

    @Override
    public AllocRuleGroupEnableInfo findExistingGroupInfo(Integer bizType, String bizCode, String createPartnerCode) {
        return mapper.findExistingGroupInfo(
                bizType,
                bizCode,
                createPartnerCode,
                DeleteFlagEnum.NOT_DELETED.getCode()
        );
    }

    @Override
    public boolean existsInitiatorPartner(Integer bizType, String bizCode, String createPartnerCode, String initiatorPartnerCode) {
        var count = mapper.countExistingInitiatorPartner(
                bizType,
                bizCode,
                createPartnerCode,
                initiatorPartnerCode,
                DeleteFlagEnum.NOT_DELETED.getCode()
        );
        return count > 0;
    }

    @Override
    public void batchSaveAllocRules(List<AllocRuleEntity> allocRuleEntities) {
        if (CollectionUtils.isEmpty(allocRuleEntities)) {
            return;
        }

        var allocRules = AllocRuleInfraAssembler.toEntityList(allocRuleEntities);
        int insertedCount = allocRuleLogicCommandMapper.insertBatch(allocRules);

        if (insertedCount > 0) {
            // 数据变更后发布领域事件（事务提交后触发缓存失效）
            var firstRule = IterableUtils.first(allocRuleEntities);
            var dimension = AllocRuleInfraAssembler.toCacheDimension(firstRule);
            eventPublisher.publishEvent(new AllocRuleCacheInvalidateEvent(dimension));
        }
    }

    @Override
    public List<AllocRuleDbInfo> findExistingInitiatorAllocRules(String groupCode, String initiatorPartnerCode) {
        // 调用Mapper查询Entity
        var rules = mapper.findByGroupCodeAndInitiatorPartnerCode(
                groupCode,
                initiatorPartnerCode,
                DeleteFlagEnum.NOT_DELETED.getCode()
        );

        if (CollectionUtils.isEmpty(rules)) {
            log.error("支付发起方分账规则不存在 | groupCode={}, initiatorPartnerCode={}", groupCode, initiatorPartnerCode);
            throw new BizException(AllocRuleErrorCodeEnum.INITIATOR_ALLOC_RULE_NOT_FOUND);
        }

        // 转换为QueryResult，隔离Entity变更的影响
        return AllocRuleInfraAssembler.toQueryResultList(rules);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void archiveOldAndSaveNewAllocRules(List<String> oldRuleCodes, LocalDateTime createTime, List<AllocRuleEntity> newAllocRuleEntities) {
        // 1. 先查询待归档的旧规则（用于缓存失效）
        var oldRules = mapper.selectByRuleCodes(oldRuleCodes);

        // 2. 根据ruleCode列表归档旧规则（逻辑删除）
        allocRuleLogicCommandMapper.update(
                new LambdaUpdateWrapper<AllocRulePO>()
                        .in(AllocRulePO::getRuleCode, oldRuleCodes)
                        .eq(AllocRulePO::getDeleteFlag, DeleteFlagEnum.NOT_DELETED.getCode())
                        .set(AllocRulePO::getDeleteFlag, DeleteFlagEnum.DELETED.getCode())
        );

        // 3. 批量保存新的规则实体列表（复用旧的创建时间）
        var allocRules = AllocRuleInfraAssembler.toEntityList(newAllocRuleEntities, createTime);
        allocRuleLogicCommandMapper.insertBatch(allocRules);

        // 4. 数据变更后发布领域事件（事务提交后触发缓存失效）
        // 注意：应该驱逐旧规则的缓存，而不是新规则的缓存
        // 因为新规则刚插入，缓存中本来就没有，就算有也没关系因为他就是最新标准不是垃圾缓存；而旧规则在缓存中可能存在，需要清除
        var dimensions = AllocRuleInfraAssembler.toCacheDimensionList(oldRules);
        eventPublisher.publishEvent(new AllocRuleCacheInvalidateEvent(dimensions));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteByGroupCodeAndInitiatorPartnerCode(String groupCode, String initiatorPartnerCode) {
        // 1. 先查询待删除规则的维度信息（用于缓存失效）
        var existingRules = mapper.findByGroupCodeAndInitiatorPartnerCode(
                groupCode,
                initiatorPartnerCode,
                DeleteFlagEnum.NOT_DELETED.getCode());

        // 2. 执行逻辑删除
        allocRuleLogicCommandMapper.update(
                new LambdaUpdateWrapper<AllocRulePO>()
                        .eq(AllocRulePO::getGroupCode, groupCode)
                        .eq(AllocRulePO::getInitiatorPartnerCode, initiatorPartnerCode)
                        .eq(AllocRulePO::getDeleteFlag, DeleteFlagEnum.NOT_DELETED.getCode())
                        .set(AllocRulePO::getDeleteFlag, DeleteFlagEnum.DELETED.getCode())
        );

        // 3. 数据变更后发布领域事件（事务提交后触发缓存失效）
        if (CollectionUtils.isNotEmpty(existingRules)) {
            var firstRule = IterableUtils.first(existingRules);
            var dimension = AllocRuleInfraAssembler.toCacheDimension(firstRule);
            eventPublisher.publishEvent(new AllocRuleCacheInvalidateEvent(dimension));
        }
    }

    @Override
    public void updateEnableFlagByGroupCode(String groupCode, Integer enableFlag) {
        // 1. 先查询该 groupCode 下的所有规则（用于缓存失效和校验）
        var existingRules = allocRuleLogicCommandMapper.selectList(
                new LambdaQueryWrapper<AllocRulePO>()
                        .eq(AllocRulePO::getGroupCode, groupCode)
                        .eq(AllocRulePO::getDeleteFlag, DeleteFlagEnum.NOT_DELETED.getCode())
        );

        if (CollectionUtils.isEmpty(existingRules)) {
            log.error("分账规则分组不存在 | groupCode={}", groupCode);
            throw new BizException(AllocRuleErrorCodeEnum.GROUP_CODE_RULE_NOT_FOUND);
        }

        // 2. 执行启用/禁用更新
        allocRuleLogicCommandMapper.update(
                new LambdaUpdateWrapper<AllocRulePO>()
                        .eq(AllocRulePO::getGroupCode, groupCode)
                        .eq(AllocRulePO::getDeleteFlag, DeleteFlagEnum.NOT_DELETED.getCode())
                        .set(AllocRulePO::getEnableFlag, enableFlag)
        );

        // 3. 数据变更后发布领域事件（事务提交后触发缓存失效）
        // 注意：启用/禁用操作会影响缓存，需要清除相关缓存
        var dimensions = AllocRuleInfraAssembler.toCacheDimensionList(existingRules);
        eventPublisher.publishEvent(new AllocRuleCacheInvalidateEvent(dimensions));
    }

    @Override
    public List<AllocRuleDbInfo> queryAllocRulesByGroupCode(String groupCode) {
        // 调用Mapper查询Entity
        var rules = mapper.findByGroupCode(groupCode, DeleteFlagEnum.NOT_DELETED.getCode());
        // 转换为QueryResult，隔离Entity变更的影响
        return AllocRuleInfraAssembler.toQueryResultList(rules);
    }
}