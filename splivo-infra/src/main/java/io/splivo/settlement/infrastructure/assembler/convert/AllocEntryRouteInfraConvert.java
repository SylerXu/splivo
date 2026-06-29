package io.splivo.settlement.infrastructure.assembler.convert;

import io.splivo.settlement.domain.alloc.context.AddAllocEntryRouteContext;
import io.splivo.settlement.domain.alloc.value.AllocEntryRouteResult;
import io.splivo.settlement.infrastructure.entity.AllocEntryRoutePO;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

/**
 * @author Cyborg
 * @since 2026/1/27 12:36
 */
@Mapper(
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface AllocEntryRouteInfraConvert {

    AllocEntryRouteInfraConvert INSTANCE = Mappers.getMapper(AllocEntryRouteInfraConvert.class);


    AllocEntryRouteResult toResult(AllocEntryRoutePO entity);


    AllocEntryRoutePO toPO(AddAllocEntryRouteContext context);
}
