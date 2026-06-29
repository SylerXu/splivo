package io.splivo.settlement.app.rule.service;

import java.util.Objects;

import io.splivo.settlement.app.rule.assembler.AllocRuleAppAssembler;
import io.splivo.settlement.app.rule.command.AddInitiatorAllocRuleCommand;
import io.splivo.settlement.app.rule.command.DeleteInitiatorAllocRuleCommand;
import io.splivo.settlement.app.rule.command.EditInitiatorAllocRuleCommand;
import io.splivo.settlement.app.rule.command.EnableAllocRuleCommand;
import io.splivo.settlement.app.rule.strategy.ExternalServiceEnableStrategy;
import io.splivo.settlement.app.rule.strategy.ExternalServiceEnableStrategySelector;
import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.error.AllocRuleErrorCodeEnum;
import io.splivo.settlement.domain.rule.AllocRuleDomainService;
import io.splivo.settlement.domain.rule.repository.AllocRuleRepository;
import io.splivo.settlement.domain.rule.value.AllocRuleGroupEnableInfo;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections4.IterableUtils;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 分账规则命令应用服务（Application层）
 * <p>
 * 职责：处理分账规则的命令操作，编排业务流程
 * </p>
 *
 * @author Cyborg
 * @since 2025/11/28
 */
@Service
@RequiredArgsConstructor
public class AllocRuleCommandApplicationService {


    private final AllocRuleDomainService allocRuleDomainService;

    private final AllocRuleRepository allocRuleRepository;

    private final ExternalServiceEnableStrategySelector externalServiceEnableStrategySelector;

    /**
     * 新增支付发起方分账规则（增量添加）
     * <p>
     * 支持在已有维度（bizType、bizCode、createPartnerCode）下增量添加支付发起方及其分账规则。
     * 首次添加时生成新的groupCode，后续添加复用已有groupCode。
     * </p>
     *
     * @param command 新增支付发起方分账规则命令
     */
    @Transactional(rollbackFor = Exception.class)
    public void addInitiatorAllocRule(AddInitiatorAllocRuleCommand command) {
        // 1. 将Command转换为InitiatorAllocRule
        var initiatorAllocRule = AllocRuleAppAssembler.toInitiatorAllocRule(command);

        // 2. 领域规则校验（提前校验，失败则直接返回，避免无效查询）
        initiatorAllocRule.validateForAdd();

        // 3. 校验支付发起方是否已存在（不允许重复添加同一个支付发起方）
        if (allocRuleRepository.existsInitiatorPartner(
                command.getBizType(),
                command.getBizCode(),
                command.getCreatePartnerCode(),
                command.getInitiatorPartner().getInitiatorPartnerCode())) {
            throw new BizException(AllocRuleErrorCodeEnum.INITIATOR_ALLOC_RULE_ALREADY_EXISTS);
        }

        // 4. 查询是否已存在分组信息（判断首次添加还是增量添加，以及确定启用标志）
        var existingGroupInfo = allocRuleRepository.findExistingGroupInfo(
                command.getBizType(),
                command.getBizCode(),
                command.getCreatePartnerCode()
        );

        // 5. 生成分账规则实体列表（调用领域服务）
        var allocRuleEntities = allocRuleDomainService.generateAllocRuleEntities(
                AllocRuleAppAssembler.toFlattenedItems(command),
                AllocRuleAppAssembler.toBaseInfo(command),
                Objects.requireNonNullElse(existingGroupInfo, AllocRuleGroupEnableInfo.empty())
        );

        // 6. 批量保存分账规则（调用仓库）
        allocRuleRepository.batchSaveAllocRules(allocRuleEntities);
    }

    /**
     * 编辑支付发起方分账规则
     * <p>
     * 支持编辑指定支付发起方的分账规则，采用版本化管理方式：
     * 1. 校验编辑命令（调用领域服务）
     * 2. 查询旧规则（调用仓库接口，根据groupCode查询）
     * 3. 将Command转换为扁平化的领域层值对象
     * 4. 将Command转换为分账规则基础信息
     * 5. 生成新的分账规则实体列表（调用领域服务，复用旧的groupCode）
     * 6. 仓库进行事务操作：逻辑删除旧规则，然后批量保存新规则
     * </p>
     *
     * @param command 编辑支付发起方分账规则命令
     */
    public void editInitiatorAllocRule(EditInitiatorAllocRuleCommand command) {
        // 1. 将Command转换为InitiatorAllocRule
        var initiatorAllocRule = AllocRuleAppAssembler.toInitiatorAllocRule(command);

        // 2. 校验命令
        initiatorAllocRule.validateForEdit();

        // 2. 查询已存在的支付发起方分账规则（调用仓库接口，根据groupCode和initiatorPartnerCode查询）
        var existingRules = allocRuleRepository.findExistingInitiatorAllocRules(
                command.getGroupCode(),
                command.getInitiatorPartner().getInitiatorPartnerCode()
        );

        // 3. 将Command和查询结果转换为编辑上下文
        var context = AllocRuleAppAssembler.toEditContext(command, existingRules);

        // 4. 生成新的分账规则实体列表（调用领域服务）
        var newAllocRuleEntities = allocRuleDomainService.generateEditAllocRuleEntities(context);

        // 5. 仓库进行事务操作：归档旧规则，然后批量保存新规则
        allocRuleRepository.archiveOldAndSaveNewAllocRules(context.oldRuleCodes(), context.createTime(), newAllocRuleEntities);
    }

    /**
     * 删除支付发起方分账规则
     * <p>
     * 逻辑简单，直接调用仓库接口进行逻辑删除。
     * </p>
     *
     * @param command 删除支付发起方分账规则命令
     */
    @Transactional(rollbackFor = Exception.class)
    public void deleteInitiatorAllocRule(DeleteInitiatorAllocRuleCommand command) {
        // 直接调用仓库接口进行逻辑删除
        allocRuleRepository.deleteByGroupCodeAndInitiatorPartnerCode(
                command.getGroupCode(),
                command.getInitiatorPartnerCode()
        );
    }

    /**
     * 启用/禁用分账规则
     * <p>
     * 完整流程：
     * 1. 查询分账规则信息，获取bizType和bizCode
     * 2. 根据bizType路由到对应的外部服务调用（策略模式）
     * 3. 外部服务调用成功后，更新本地数据库状态
     * </p>
     *
     * @param command 启用/禁用分账规则命令
     */
    @Transactional(rollbackFor = Exception.class)
    public void enableAllocRule(EnableAllocRuleCommand command) {
        // 1. 查询分账规则信息，获取bizType和bizCode
        var allocRules = allocRuleRepository.queryAllocRulesByGroupCode(command.getGroupCode());
        if (allocRules.isEmpty()) {
            throw new BizException(AllocRuleErrorCodeEnum.GROUP_CODE_RULE_NOT_FOUND);
        }

        // 使用第一个规则的信息（同一分组的bizType和bizCode相同）
        var firstRule = IterableUtils.first(allocRules);
        ExternalServiceEnableStrategy strategy = externalServiceEnableStrategySelector.getStrategy(firstRule.getBizType());
        strategy.enableExternalService(firstRule.getBizCode(), command.getEnableFlag());

        // 3. 外部服务调用成功后，更新本地数据库状态
        allocRuleRepository.updateEnableFlagByGroupCode(command.getGroupCode(), command.getEnableFlag());
    }
}