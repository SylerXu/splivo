package io.splivo.settlement.adapter.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 查询支付发起方分账规则详情请求
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Data
@Schema(description = "查询支付发起方分账规则详情请求")
public class QueryInitiatorAllocRuleDetailRequest {

    @NotBlank(message = "分组编码不能为空")
    @Schema(description = "分组编码", example = "GROUP_001", requiredMode = Schema.RequiredMode.REQUIRED)
    private String groupCode;

    @NotBlank(message = "支付发起方编码不能为空")
    @Schema(description = "支付发起方编码", example = "INITIATOR_001", requiredMode = Schema.RequiredMode.REQUIRED)
    private String initiatorPartnerCode;
}
