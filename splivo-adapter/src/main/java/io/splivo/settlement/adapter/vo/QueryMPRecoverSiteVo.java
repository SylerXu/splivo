package io.splivo.settlement.adapter.vo;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 查询MP追缴站点视图对象
 * <p>
 * 用于返回分账入口路由信息，包含业务核心字段和元数据
 *
 * @param id 主键ID
 * @param entryCode 用户触达入口编码，如 PARK、ETC、MP、MINI_APP、SMS、API
 *                  {@link io.splivo.settlement.common.enums.AllocEntryRouteEntryCodeEnum}
 * @param createPartnerCode 规则归属方/平台方编码
 * @param bizType 业务类型
 * @param bizCode 业务子编码
 * @param initiatorPartnerCode 支付发起主体编码
 * @param initiatorPartnerName 支付发起主体名称
 * @param routeExt 路由扩展信息（灰度、条件、标签等）(JSON格式)
 * @param inputDate 创建时间
 * @param updateDate 更新时间
 * @author Cyborg
 * @since 2026/1/28
 */
@Schema(description = "查询MP追缴站点视图对象")
public record QueryMPRecoverSiteVo(
        @Schema(description = "主键ID", example = "1")
        Long id,

        @Schema(description = "用户触达入口编码，如 PARK、ETC、MP、MINI_APP、SMS、API",
                example = "MP",
                allowableValues = {"MP", "SMS", "API"})
        String entryCode,

        @Schema(description = "规则归属方/平台方编码", example = "PARTNER_001")
        String createPartnerCode,

        @Schema(description = "业务类型", example = "1")
        Integer bizType,

        @Schema(description = "业务子编码", example = "BIZ_SUB_001")
        String bizCode,

        @Schema(description = "支付发起主体编码", example = "PAY_INITIATOR_001")
        String initiatorPartnerCode,

        @Schema(description = "支付发起主体名称", example = "支付发起方A")
        String initiatorPartnerName,

        @Schema(description = "路由扩展信息（灰度、条件、标签等）(JSON格式)",
                example = "{\"gray\":true,\"tags\":[\"vip\"]}")
        String routeExt,

        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        @Schema(description = "创建时间", example = "2024-01-01 10:00:00")
        LocalDateTime inputDate,

        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        @Schema(description = "更新时间", example = "2024-01-01 10:00:00")
        LocalDateTime updateDate
) {
}
