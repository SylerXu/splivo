package io.splivo.settlement.adapter.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 按分账订单号查询明细请求
 * <p>
 * 根据分账订单编码查询该订单下的所有分账明细信息
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Data
@Schema(description = "按分账订单号查询明细请求")
public class QueryAllocOrderItemByAllocOrderCodeRequest {

    /**
     * 分账订单编码
     */
    @NotBlank(message = "分账订单号不能为空")
    @Schema(description = "分账订单编码",
            example = "ALLOC_ORDER_20251030001",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String allocOrderCode;
}
