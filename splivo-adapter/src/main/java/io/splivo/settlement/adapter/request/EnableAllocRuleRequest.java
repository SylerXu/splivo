package io.splivo.settlement.adapter.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 启用/禁用分账规则请求
 *
 * @author Cyborg
 * @since 2025/7/17 18:10
 */
@Data
@Accessors(chain = true)
@Schema(description = "启用/禁用分账规则请求")
public class EnableAllocRuleRequest {

    /**
     * 分组编码（必传）
     */
    @NotBlank(message = "分组编码不能为空")
    @Schema(description = "分组编码", example = "GROUP_001", requiredMode = Schema.RequiredMode.REQUIRED)
    private String groupCode;

    /**
     * 启用标志（必传）
     * 0-禁用 1-启用
     */
    @NotNull(message = "启用标志不能为空")
    @Schema(description = "启用标志", example = "1", allowableValues = {"0", "1"}, requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer enableFlag;
} 