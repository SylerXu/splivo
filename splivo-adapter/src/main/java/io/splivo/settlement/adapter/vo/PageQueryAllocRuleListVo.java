package io.splivo.settlement.adapter.vo;

import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 分页查询分账规则列表VO
 * <p>
 * 用于分页查询分账规则列表的返回结果，按groupCode和initiatorPartnerCode分组统计
 * </p>
 *
 * @param bizTypeName 业务类型名称，如：联合追缴、包月
 * @param initiatorPartnerName 支付发起方名称
 * @param sourcePartnerCount 订单来源方数量（去重统计）
 * @param inputDate 创建时间（该分组下的最小创建时间）
 * @param updateDate 更新时间（该分组下的最大更新时间）
 * @param groupCode 分组编码，用于对分账规则进行分组管理
 * @param initiatorPartnerCode 支付发起方编码
 * @param enableFlag 启用标志，0-禁用 1-启用
 * @author Cyborg
 * @since 2025/11/27 10:56
 */
@Schema(description = "分页查询分账规则列表VO")
public record PageQueryAllocRuleListVo(
        @Schema(description = "业务类型名称，如：联合追缴、包月", example = "联合追缴")
        String bizTypeName,

        @Schema(description = "支付发起方名称", example = "支付发起方")
        String initiatorPartnerName,

        @Schema(description = "订单来源方数量（去重统计）", example = "3")
        Integer sourcePartnerCount,

        @Schema(description = "创建时间（该分组下的最小创建时间）", example = "2025-11-27T10:00:00")
        LocalDateTime inputDate,

        @Schema(description = "更新时间（该分组下的最大更新时间）", example = "2025-11-27T15:30:00")
        LocalDateTime updateDate,

        @Schema(description = "分组编码，用于对分账规则进行分组管理", example = "GROUP_001")
        String groupCode,

        @Schema(description = "支付发起方编码", example = "INITIATOR_001")
        String initiatorPartnerCode,

        @Schema(description = "启用标志，0-禁用 1-启用", example = "1")
        Integer enableFlag
) {
}