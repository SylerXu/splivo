package io.splivo.settlement.app.rule.assembler.convert;

import java.util.List;

import io.splivo.settlement.app.alloc.dto.PageQueryAllocRuleListDto;
import io.splivo.settlement.app.rule.dto.QueryAllocPartnerDto;
import io.splivo.settlement.app.rule.dto.QueryInitiatorAllocRuleDetailDto;
import io.splivo.settlement.domain.rule.value.PageQueryAllocRuleListQueryResult;
import io.splivo.settlement.domain.rule.value.QueryAllocPartnerQueryResult;
import io.splivo.settlement.domain.rule.value.QueryInitiatorAllocRuleDetailQueryResult;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

/**
 * 分账规则查询结果转换器（应用层）
 * 使用MapStruct进行高性能对象映射
 * <p>
 * 职责：将领域层的值对象转换为应用层DTO
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Mapper(
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface AllocRuleQueryAppConverter {

    AllocRuleQueryAppConverter INSTANCE = Mappers.getMapper(AllocRuleQueryAppConverter.class);

    /**
     * 领域值对象转换为应用层DTO（分页查询分账规则列表）
     *
     * @param domainValue 领域层值对象
     * @return 应用层DTO
     */
    PageQueryAllocRuleListDto toDto(PageQueryAllocRuleListQueryResult domainValue);

    /**
     * 领域值对象列表转换为应用层DTO列表（分页查询分账规则列表）
     *
     * @param domainValues 领域层值对象列表
     * @return 应用层DTO列表
     */
    List<PageQueryAllocRuleListDto> toDto(List<PageQueryAllocRuleListQueryResult> domainValues);

    /**
     * 领域值对象转换为应用层DTO（查询分账方）
     *
     * @param domainValue 领域层值对象
     * @return 应用层DTO
     */
    QueryAllocPartnerDto toQueryAllocPartnerDto(QueryAllocPartnerQueryResult domainValue);

    /**
     * 领域值对象列表转换为应用层DTO列表（查询分账方）
     *
     * @param domainValues 领域层值对象列表
     * @return 应用层DTO列表
     */
    List<QueryAllocPartnerDto> toQueryAllocPartnerDto(List<QueryAllocPartnerQueryResult> domainValues);

    /**
     * 领域值对象转换为应用层DTO（查询支付发起方分账规则详情）
     *
     * @param domainValue 领域层值对象
     * @return 应用层DTO
     */
    QueryInitiatorAllocRuleDetailDto toQueryInitiatorAllocRuleDetailDto(QueryInitiatorAllocRuleDetailQueryResult domainValue);

    /**
     * 领域值对象列表转换为应用层DTO列表（查询支付发起方分账规则详情）
     *
     * @param domainValues 领域层值对象列表
     * @return 应用层DTO列表
     */
    List<QueryInitiatorAllocRuleDetailDto> toQueryInitiatorAllocRuleDetailDto(List<QueryInitiatorAllocRuleDetailQueryResult> domainValues);
}
