package io.splivo.settlement.adapter.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 删除分账入口路由请求
 *
 * @param entryCode 用户触达入口编码
 * @param createPartnerCode 规则创建方/平台方编码
 * @param bizType 业务类型
 * @param bizCode 业务子编码
 * @author Cyborg
 * @since 2026/1/28
 */
@Schema(description = "删除分账入口路由请求")
public record DeleteAllocEntryRouteRequest(
        @NotBlank(message = "用户触达入口编码不能为空")
        @Schema(description = "用户触达入口编码",
                example = "MP",
                requiredMode = Schema.RequiredMode.REQUIRED)
        String entryCode,

        @NotBlank(message = "规则创建方/平台方编码不能为空")
        @Schema(description = "规则创建方/平台方编码",
                example = "PARTNER_001",
                requiredMode = Schema.RequiredMode.REQUIRED)
        String createPartnerCode,

        @NotNull(message = "业务类型不能为空")
        @Schema(description = "业务类型",
                example = "1",
                requiredMode = Schema.RequiredMode.REQUIRED)
        Integer bizType,

        @NotBlank(message = "业务子编码不能为空")
        @Schema(description = "业务子编码",
                example = "BIZ_SUB_001",
                requiredMode = Schema.RequiredMode.REQUIRED)
        String bizCode
) {
}
