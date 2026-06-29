package io.splivo.settlement.app.rule.assembler.convert;

import io.splivo.settlement.app.rule.command.AddInitiatorAllocRuleCommand;
import io.splivo.settlement.app.rule.command.EditInitiatorAllocRuleCommand;
import io.splivo.settlement.domain.rule.entity.InitiatorAllocRule;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

/**
 * 分账规则应用层转换器
 * <p>
 * 使用MapStruct进行高性能对象映射，负责Command到领域实体的转换
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/24 12:03
 */
@Mapper(
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface AllocRuleAppConverter {

    AllocRuleAppConverter INSTANCE = Mappers.getMapper(AllocRuleAppConverter.class);

    /**
     * 将Command转换为InitiatorAllocRule
     *
     * @param command 新增支付发起方分账规则命令
     * @return 支付发起方分账规则实体
     */
    InitiatorAllocRule toInitiatorAllocRule(AddInitiatorAllocRuleCommand command);

    /**
     * 将Command转换为InitiatorAllocRule（编辑场景）
     * <p>
     * EditInitiatorAllocRuleCommand 比 InitiatorAllocRule 多了 groupCode 和 enableFlag 字段，
     * MapStruct 会自动忽略这些字段（unmappedTargetPolicy = ReportingPolicy.IGNORE）
     * </p>
     *
     * @param command 编辑支付发起方分账规则命令
     * @return 支付发起方分账规则实体
     */
    InitiatorAllocRule toInitiatorAllocRule(EditInitiatorAllocRuleCommand command);
}
