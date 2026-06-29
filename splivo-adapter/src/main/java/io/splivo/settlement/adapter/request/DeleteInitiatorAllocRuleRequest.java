package io.splivo.settlement.adapter.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

/**
 * 删除支付发起方分账规则请求
 * <p>
 * 用于删除指定分组编码和支付发起方编码下的分账规则
 * </p>
 *
 * @param groupCode 分组编码
 * @param initiatorPartnerCode 支付发起方编码
 * @author Cyborg
 * @since 2025/11/28 16:16
 */
@Schema(description = "删除支付发起方分账规则请求")
public record DeleteInitiatorAllocRuleRequest(
        @NotBlank(message = "分组编码不能为空")
        @Schema(description = "分组编码，用于对分账规则进行分组管理", example = "GROUP_001", requiredMode = Schema.RequiredMode.REQUIRED)
        String groupCode,

        @NotBlank(message = "支付发起方编码不能为空")
        @Schema(description = "支付发起方编码", example = "INITIATOR_001", requiredMode = Schema.RequiredMode.REQUIRED)
        String initiatorPartnerCode
) {
}
