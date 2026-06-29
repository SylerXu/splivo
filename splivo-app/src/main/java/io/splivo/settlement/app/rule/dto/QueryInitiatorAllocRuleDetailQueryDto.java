package io.splivo.settlement.app.rule.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 查询支付发起方分账规则详情查询参数DTO（应用层）
 * <p>
 * 用于封装查询参数，便于后续扩展
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QueryInitiatorAllocRuleDetailQueryDto {

    /**
     * 分组编码
     */
    private String groupCode;

    /**
     * 支付发起方编码
     */
    private String initiatorPartnerCode;
}
