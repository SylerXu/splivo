package io.splivo.settlement.adapter.vo;

import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 查询支付发起方分账规则详情VO
 * <p>
 * 用于查询支付发起方分账规则详情的响应数据
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "查询支付发起方分账规则详情VO")
public class QueryInitiatorAllocRuleDetailVo {

    @Schema(description = "主键ID", example = "1")
    private Long id;

    @Schema(description = "录入日期", example = "2024-01-01T10:00:00")
    private LocalDateTime inputDate;

    @Schema(description = "更新日期", example = "2024-01-01T10:00:00")
    private LocalDateTime updateDate;

    @Schema(description = "规则编码", example = "RULE_001")
    private String ruleCode;

    @Schema(description = "业务类型", example = "1", allowableValues = {"1", "2", "3"})
    private Integer bizType;

    @Schema(description = "业务名称", example = "name")
    private String bizName;

    @Schema(description = "分配类型", example = "1", allowableValues = {"1", "2", "3"})
    private Integer allocType;

    @Schema(description = "分组编码", example = "GROUP_001")
    private String groupCode;

    @Schema(description = "发起方伙伴编码", example = "PARTNER_001")
    private String initiatorPartnerCode;

    @Schema(description = "发起方伙伴名称", example = "合作方A")
    private String initiatorPartnerName;

    @Schema(description = "创建方伙伴编码", example = "PARTNER_001")
    private String createPartnerCode;

    @Schema(description = "创建方伙伴名称", example = "创建方A")
    private String createPartnerName;

    @Schema(description = "支付来源方编码", example = "SOURCE_001")
    private String sourcePartnerCode;

    @Schema(description = "支付来源方名称", example = "来源方A")
    private String sourcePartnerName;

    @Schema(description = "分账主体方编码", example = "ALLOC_001")
    private String allocPartnerCode;

    @Schema(description = "分账主体方名称", example = "分账方A")
    private String allocPartnerName;

    @Schema(description = "业务编码", example = "BIZ_001")
    private String bizCode;

    @Schema(description = "规则配置(JSON格式)", example = "{\"type\":\"percentage\",\"value\":0.6}")
    private String ruleConfig;

    @Schema(description = "启用标志", example = "1", allowableValues = {"0", "1"})
    private Integer enableFlag;

    @Schema(description = "删除标志", example = "0", allowableValues = {"0", "1"})
    private Integer deleteFlag;
}
