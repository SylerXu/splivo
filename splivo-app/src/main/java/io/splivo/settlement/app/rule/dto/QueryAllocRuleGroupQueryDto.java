package io.splivo.settlement.app.rule.dto;

import lombok.Builder;
import lombok.Data;

/**
 * 查询分账规则组查询DTO
 * <p>
 * 用于封装查询分账规则组的查询条件
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/28
 */
@Data
@Builder
public class QueryAllocRuleGroupQueryDto {

    /**
     * 分组编码
     */
    private String groupCode;
}
