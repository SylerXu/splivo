package io.splivo.settlement.adapter.request;

import java.util.List;

import io.splivo.settlement.common.core.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 根据源订单编码列表分页查询分账明细请求V2
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Schema(description = "根据源订单编码列表分页查询分账明细请求V2")
public class PageQueryAllocOrderItemBySourceOrderCodeRequestV2 extends PageParam {

    @NotEmpty(message = "源订单编码列表不能为空")
    @Schema(description = "源订单编码列表", example = "[\"ORDER_001\", \"ORDER_002\"]", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<String> sourceOrderCodeList;

    @NotBlank(message = "合作方编码不能为空")
    @Schema(description = "合作方编码", example = "PARTNER_001", requiredMode = Schema.RequiredMode.REQUIRED)
    private String partnerCode;

    @Schema(description = "状态", example = "1")
    private Integer status = 1;
}
