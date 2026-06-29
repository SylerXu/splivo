package io.splivo.settlement.app.alloc.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 按分账订单号查询明细查询参数DTO（应用层）
 * <p>
 * 用于应用层内部传递查询参数，便于后续扩展
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QueryAllocOrderItemByAllocOrderCodeQueryDto {

    /**
     * 分账订单编码
     */
    private String allocOrderCode;
}
