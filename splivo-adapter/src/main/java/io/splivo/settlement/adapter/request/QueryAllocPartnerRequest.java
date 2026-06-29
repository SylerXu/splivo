package io.splivo.settlement.adapter.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 查询分账方请求
 * <p>
 * 用于查询指定合作方下的分账方信息。
 * 根据合作方编码查询其关联的所有分账方公司信息。
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Data
@Schema(description = "查询分账方请求")
public class QueryAllocPartnerRequest {

    /**
     * 合作方编码
     * <p>
     * 必传参数，用于查询该合作方下的所有分账方信息。
     * </p>
     */
    @NotBlank(message = "合作方编码不能为空")
    @Schema(description = "合作方编码", example = "PARTNER_001", requiredMode = Schema.RequiredMode.REQUIRED)
    private String partnerCode;
}
