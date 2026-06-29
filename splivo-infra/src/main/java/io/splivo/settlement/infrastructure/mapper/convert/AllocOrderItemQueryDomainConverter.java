package io.splivo.settlement.infrastructure.mapper.convert;

import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

/**
 * 分账订单明细查询结果转换器
 * 使用MapStruct进行高性能对象映射
 * <p>
 * 职责：将基础设施层的查询结果转换为领域层的值对象
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Mapper(
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface AllocOrderItemQueryDomainConverter {

    AllocOrderItemQueryDomainConverter INSTANCE = Mappers.getMapper(AllocOrderItemQueryDomainConverter.class);

}
