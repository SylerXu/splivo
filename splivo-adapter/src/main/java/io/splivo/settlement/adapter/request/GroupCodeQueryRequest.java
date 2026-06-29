package io.splivo.settlement.adapter.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 根据分组编码查询请求
 * <p>
 * 用于查询指定分组下的分账规则组详情。
 * 根据分组编码查询完整的四层嵌套结构数据。
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/28
 */
@Data
@Schema(description = "根据分组编码查询请求")
public class GroupCodeQueryRequest {

    /**
     * 分组编码
     * <p>
     * 必传参数，用于查询该分组下的所有分账规则信息。
     * </p>
     */
    @NotBlank(message = "分组编码不能为空")
    @Schema(description = "分组编码", example = "GROUP_JLZZ_WLLT_20250120_001", requiredMode = Schema.RequiredMode.REQUIRED)
    private String groupCode;
}
