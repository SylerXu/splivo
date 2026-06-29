package io.splivo.settlement.infrastructure.mapper.convert;

import io.splivo.settlement.domain.alloc.value.PageQueryAllocOrderQueryResult;
import io.splivo.settlement.infrastructure.dto.query.PageQueryAllocOrderInfraRow;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

/**
 * 分账订单查询结果转换器
 * 使用MapStruct进行高性能对象映射
 * <p>
 * 职责：将基础设施层的查询结果转换为领域层的值对象（纯属性映射）
 * 业务逻辑（如remark JSON解析）由Assembler处理
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Mapper(
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface AllocOrderQueryDomainConverter {

    AllocOrderQueryDomainConverter INSTANCE = Mappers.getMapper(AllocOrderQueryDomainConverter.class);

    /**
     * 基础设施查询结果转换为领域值对象（纯属性映射）
     * <p>
     * 忽略需要从remark JSON中解析的字段，这些字段由Assembler处理
     * </p>
     *
     * @param infraResult 基础设施层查询结果
     * @return 领域层查询结果值对象
     */
    @Mapping(target = "acquiredPartnerName", ignore = true)
    @Mapping(target = "acquiredMerchantName", ignore = true)
    @Mapping(target = "allocPartnerName", ignore = true)
    PageQueryAllocOrderQueryResult toDomainValue(PageQueryAllocOrderInfraRow infraResult);
}
