package io.splivo.settlement.app.alloc.assembler.convert;

import java.util.List;

import io.splivo.settlement.app.alloc.dto.PageQueryAllocOrderDto;
import io.splivo.settlement.domain.alloc.value.PageQueryAllocOrderQueryResult;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

/**
 * 分账订单查询结果转换器（应用层）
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
public interface AllocOrderQueryAppConverter {

    AllocOrderQueryAppConverter INSTANCE = Mappers.getMapper(AllocOrderQueryAppConverter.class);

    /**
     * 领域值对象转换为应用层DTO
     *
     * @param domainValue 领域层查询结果值对象
     * @return 应用层DTO
     */
    PageQueryAllocOrderDto toDto(PageQueryAllocOrderQueryResult domainValue);

    /**
     * 领域值对象列表转换为应用层DTO列表
     *
     * @param domainValues 领域层查询结果值对象列表
     * @return 应用层DTO列表
     */
    List<PageQueryAllocOrderDto> toDto(List<PageQueryAllocOrderQueryResult> domainValues);
}
