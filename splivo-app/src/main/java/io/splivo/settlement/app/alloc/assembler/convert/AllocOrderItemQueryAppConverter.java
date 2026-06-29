package io.splivo.settlement.app.alloc.assembler.convert;

import java.util.List;

import io.splivo.settlement.app.alloc.dto.AllocOrderItemQueryDto;
import io.splivo.settlement.app.alloc.dto.PageQueryAllocOrderItemDto;
import io.splivo.settlement.app.alloc.dto.QueryBySourceOrderCodesV2Dto;
import io.splivo.settlement.domain.alloc.value.AllocOrderItem;
import io.splivo.settlement.domain.alloc.value.PageQueryAllocOrderItemQueryResult;
import io.splivo.settlement.domain.alloc.value.QueryBySourceOrderCodesV2QueryResult;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

/**
 * 分账订单明细查询结果转换器（应用层）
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
public interface AllocOrderItemQueryAppConverter {

    AllocOrderItemQueryAppConverter INSTANCE = Mappers.getMapper(AllocOrderItemQueryAppConverter.class);

    /**
     * 领域值对象转换为应用层DTO（AllocOrderItem -> AllocOrderItemQueryDto）
     *
     * @param domainValue 领域层值对象
     * @return 应用层DTO
     */
    @Mapping(source = "inputDate", target = "allocDateTime")
    @Mapping(source = "amount", target = "allocAmount")
    @Mapping(source = "orderAmount", target = "sourceOrderAmount")
    AllocOrderItemQueryDto toAllocOrderItemQueryDtoFromDomainValue(AllocOrderItem domainValue);

    /**
     * 领域值对象列表转换为应用层DTO列表（AllocOrderItem -> AllocOrderItemQueryDto）
     *
     * @param domainValues 领域层值对象列表
     * @return 应用层DTO列表
     */
    List<AllocOrderItemQueryDto> toAllocOrderItemQueryDtoListFromDomainValueList(List<AllocOrderItem> domainValues);

    /**
     * 领域查询结果转换为应用层DTO（PageQueryAllocOrderItemQueryResult -> PageQueryAllocOrderItemDto）
     *
     * @param queryResult 领域层查询结果值对象
     * @return 应用层DTO
     */
    PageQueryAllocOrderItemDto toPageQueryAllocOrderItemDtoFromQueryResult(PageQueryAllocOrderItemQueryResult queryResult);

    /**
     * 领域查询结果列表转换为应用层DTO列表（PageQueryAllocOrderItemQueryResult -> PageQueryAllocOrderItemDto）
     *
     * @param queryResults 领域层查询结果值对象列表
     * @return 应用层DTO列表
     */
    List<PageQueryAllocOrderItemDto> toPageQueryAllocOrderItemDtoListFromQueryResultList(List<PageQueryAllocOrderItemQueryResult> queryResults);

    /**
     * 领域查询结果转换为应用层DTO（QueryBySourceOrderCodesV2QueryResult -> QueryBySourceOrderCodesV2Dto）
     *
     * @param queryResult 领域层查询结果值对象
     * @return 应用层DTO
     */
    QueryBySourceOrderCodesV2Dto toQueryBySourceOrderCodesV2DtoFromQueryResult(QueryBySourceOrderCodesV2QueryResult queryResult);

    /**
     * 领域查询结果列表转换为应用层DTO列表（QueryBySourceOrderCodesV2QueryResult -> QueryBySourceOrderCodesV2Dto）
     *
     * @param queryResults 领域层查询结果值对象列表
     * @return 应用层DTO列表
     */
    List<QueryBySourceOrderCodesV2Dto> toQueryBySourceOrderCodesV2DtoListFromQueryResultList(List<QueryBySourceOrderCodesV2QueryResult> queryResults);
}
