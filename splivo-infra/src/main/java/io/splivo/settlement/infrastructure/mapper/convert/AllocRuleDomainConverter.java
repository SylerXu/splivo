package io.splivo.settlement.infrastructure.mapper.convert;

import java.util.List;

import io.splivo.settlement.infrastructure.entity.AllocRulePO;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

/**
 * 分账规则基础设施实体与领域对象转换器
 * 使用MapStruct进行高性能对象映射
 * <p>
 * 职责：将基础设施层的数据库实体转换为领域层的值对象
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/24
 */
@Mapper(
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface AllocRuleDomainConverter {

    AllocRuleDomainConverter INSTANCE = Mappers.getMapper(AllocRuleDomainConverter.class);

    /**
     * 基础设施实体列表转换为领域对象列表
     *
     * @param infraEntities 基础设施层分账规则实体列表
     * @return 领域层分账规则值对象列表
     */
    List<io.splivo.settlement.domain.alloc.value.AllocRule> toDomainValue(List<AllocRulePO> infraEntities);
}
