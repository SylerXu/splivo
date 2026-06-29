package io.splivo.settlement.infrastructure.mapper.convert;

import java.util.List;

import io.splivo.settlement.infrastructure.entity.AllocOrderItemPO;
import io.splivo.settlement.infrastructure.entity.AllocOrderPO;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

/**
 * 分账订单领域对象与基础设施实体转换器
 * 使用MapStruct进行高性能对象映射
 * <p>
 * 职责：将领域层的值对象转换为基础设施层的数据库实体
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/24
 */
@Mapper(
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface AllocOrderDomainConverter {

    AllocOrderDomainConverter INSTANCE = Mappers.getMapper(AllocOrderDomainConverter.class);

    /**
     * 领域对象列表转换为基础设施实体列表
     *
     * @param domainOrders 领域层分账订单值对象列表
     * @return 基础设施层分账订单实体列表
     */
    List<AllocOrderPO> toInfraEntity(List<io.splivo.settlement.domain.alloc.value.AllocOrder> domainOrders);

    /**
     * 领域对象列表转换为基础设施实体列表
     *
     * @param domainItems 领域层分账订单明细值对象列表
     * @return 基础设施层分账订单明细实体列表
     */
    List<AllocOrderItemPO> toInfraEntityItems(List<io.splivo.settlement.domain.alloc.value.AllocOrderItem> domainItems);

    /**
     * 基础设施实体列表转换为领域对象列表
     *
     * @param infraEntities 基础设施层分账订单明细实体列表
     * @return 领域层分账订单明细值对象列表
     */
    List<io.splivo.settlement.domain.alloc.value.AllocOrderItem> toDomainItems(List<AllocOrderItemPO> infraEntities);
}
