package io.splivo.settlement.infrastructure.assembler;

import java.util.List;

import io.splivo.settlement.app.payment.dto.AllocOrderDto;
import io.splivo.settlement.app.payment.dto.AllocRuleDto;
import io.splivo.settlement.infrastructure.entity.AllocOrderPO;
import io.splivo.settlement.infrastructure.entity.AllocRulePO;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

/**
 * 支付回调消息转换器
 * <p>
 * 使用MapStruct进行高性能对象映射，将API层的消息对象转换为应用层的上下文对象。
 * </p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Mapper(
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface PaymentCallbackAssembler {

    PaymentCallbackAssembler INSTANCE = Mappers.getMapper(PaymentCallbackAssembler.class);

    /**
     * 将分配订单实体转换为DTO
     *
     * @param entity 分配订单实体
     * @return 分配订单DTO
     */
    AllocOrderDto toDto(AllocOrderPO entity);

    /**
     * 将分配订单实体列表转换为DTO列表
     *
     * @param entities 分配订单实体列表
     * @return 分配订单DTO列表
     */
    List<AllocOrderDto> toDtoList(List<AllocOrderPO> entities);

    /**
     * 将分配规则实体转换为DTO
     *
     * @param entity 分配规则实体
     * @return 分配规则DTO
     */
    AllocRuleDto toRuleDto(AllocRulePO entity);
}