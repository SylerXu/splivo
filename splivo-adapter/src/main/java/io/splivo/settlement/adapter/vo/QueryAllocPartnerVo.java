package io.splivo.settlement.adapter.vo;

import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 查询分账方VO
 * <p>
 * 用于查询分账方信息的响应数据，包含分账规则的基本信息。
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "查询分账方VO")
public class QueryAllocPartnerVo {

    @Schema(description = "规则主键", example = "1")
    private Long id;

    @Schema(description = "创建时间", example = "2025-10-26T10:30:00")
    private LocalDateTime inputDate;

    @Schema(description = "更新时间", example = "2025-10-26T10:30:00")
    private LocalDateTime updateDate;

    @Schema(description = "规则编码", example = "RULE_20251026001")
    private String ruleCode;

    @Schema(description = "业务类型", example = "1")
    private Integer bizType;

    @Schema(description = "业务名称", example = "联合追缴")
    private String bizName;

    @Schema(description = "分账类型", example = "1")
    private Integer allocType;

    @Schema(description = "规则组编码", example = "GROUP_20251026001")
    private String groupCode;

    @Schema(description = "支付发起方编码", example = "INITIATOR_001")
    private String initiatorPartnerCode;

    @Schema(description = "支付发起方名称", example = "支付发起方A")
    private String initiatorPartnerName;

    @Schema(description = "分账规则创建方编码", example = "CREATE_001")
    private String createPartnerCode;

    @Schema(description = "分账规则创建方名称", example = "创建方A")
    private String createPartnerName;

    @Schema(description = "支付来源方编码", example = "SOURCE_001")
    private String sourcePartnerCode;

    @Schema(description = "支付来源方名称", example = "来源方A")
    private String sourcePartnerName;

    @Schema(description = "分账主体方编码", example = "ALLOC_001")
    private String allocPartnerCode;

    @Schema(description = "分账主体方名称", example = "分账方A")
    private String allocPartnerName;

    @Schema(description = "业务关联编码", example = "BIZ_001")
    private String bizCode;

    @Schema(description = "启用标识", example = "1", allowableValues = {"0", "1"})
    private Integer enableFlag;

    @Schema(description = "删除标识", example = "0", allowableValues = {"0", "1"})
    private Integer deleteFlag;
}
