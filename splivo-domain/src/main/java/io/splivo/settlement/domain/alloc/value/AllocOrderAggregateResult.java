package io.splivo.settlement.domain.alloc.value;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 分账订单聚合查询结果（领域层值对象）
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AllocOrderAggregateResult {

    /**
     * 记录总数
     */
    private Long count;

    /**
     * 金额总和
     */
    private BigDecimal totalAmount;
}
