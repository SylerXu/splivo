package io.splivo.settlement.infrastructure.mapper.convert;

import java.util.List;

import io.splivo.settlement.domain.rule.value.AllocRuleDbInfo;
import io.splivo.settlement.domain.rule.value.QueryAllocPartnerQueryResult;
import io.splivo.settlement.domain.rule.value.QueryAllocRuleGroupQueryResult;
import io.splivo.settlement.domain.rule.value.QueryInitiatorAllocRuleDetailQueryResult;
import io.splivo.settlement.infrastructure.entity.AllocRulePO;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

/**
 * 分账规则查询结果转换器
 * 使用MapStruct进行高性能对象映射
 * <p>
 * 职责：将基础设施层的查询结果转换为领域层的值对象
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/24
 */
@Mapper(
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface AllocRuleQueryDomainConverter {

    AllocRuleQueryDomainConverter INSTANCE = Mappers.getMapper(AllocRuleQueryDomainConverter.class);

    /**
     * 基础设施查询结果列表转换为领域值对象列表（查询分账方）
     *
     * @param infraResults 基础设施层查询结果列表
     * @return 领域层查询结果值对象列表
     */
    List<QueryAllocPartnerQueryResult> toQueryAllocPartnerDomainValue(List<AllocRulePO> infraResults);

    /**
     * 基础设施查询结果列表转换为领域值对象列表（查询支付发起方分账规则详情）
     *
     * @param infraResults 基础设施层查询结果列表
     * @return 领域层查询结果值对象列表
     */
    List<QueryInitiatorAllocRuleDetailQueryResult> toQueryInitiatorAllocRuleDetailDomainValue(
            List<AllocRulePO> infraResults);


    /**
     * Entity列表转换为QueryResult列表
     *
     * @param entities 分账规则Entity列表
     * @return 分账规则查询结果列表
     */
    List<AllocRuleDbInfo> toQueryResultList(List<AllocRulePO> entities);

    /**
     * 基础设施查询结果列表转换为领域值对象列表(查询分账规则组)
     *
     * @param infraResults 基础设施层查询结果列表
     * @return 领域层查询结果值对象列表
     */
    List<QueryAllocRuleGroupQueryResult> toQueryAllocRuleGroupDomainValue(List<AllocRulePO> infraResults);
}
