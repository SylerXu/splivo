package io.splivo.settlement.adapter.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 查询源订单分账退款请求
 * <p>
 * 根据源订单编码查询所有已支付分账明细的退款统计信息。
 * </p>
 *
 * @author Cyborg
 * @since 2025/10/28
 */
@Data
@Schema(description = "查询源订单分账退款请求")
public class QuerySourceOrderAllocRefundRequest {

    /**
     * 源订单编码
     */
    @Schema(description = "源订单编码", example = "SOURCE_ORDER_20251028001", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "源订单编码不能为空")
    private String sourceOrderCode;
}
