package io.splivo.settlement.app.alloc.assembler;

import java.util.List;

import io.splivo.settlement.app.alloc.assembler.convert.AllocOrderQueryAppConverter;
import io.splivo.settlement.app.alloc.dto.PageQueryAllocOrderDto;
import io.splivo.settlement.domain.alloc.value.PageQueryAllocOrderQueryResult;

/**
 * 分账订单查询应用层组装器
 * <p>
 * 职责：负责领域层值对象到应用层DTO的转换
 * 使用MapStruct处理相同字段，Assembler只处理差异化字段（当前无差异化字段）
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
public final class AllocOrderQueryAppAssembler {

    private AllocOrderQueryAppAssembler() {
        // 工具类，禁止实例化
    }

    /**
     * 将领域层查询结果转换为应用层DTO
     * <p>
     * 使用MapStruct自动映射所有字段（字段完全一致）
     * </p>
     *
     * @param queryResult 领域层查询结果值对象
     * @return 应用层DTO
     */
    public static PageQueryAllocOrderDto toDto(PageQueryAllocOrderQueryResult queryResult) {
        return AllocOrderQueryAppConverter.INSTANCE.toDto(queryResult);
    }

    /**
     * 将领域层查询结果列表转换为应用层DTO列表
     *
     * @param queryResults 领域层查询结果值对象列表
     * @return 应用层DTO列表
     */
    public static List<PageQueryAllocOrderDto> toDto(List<PageQueryAllocOrderQueryResult> queryResults) {
        return AllocOrderQueryAppConverter.INSTANCE.toDto(queryResults);
    }
}
