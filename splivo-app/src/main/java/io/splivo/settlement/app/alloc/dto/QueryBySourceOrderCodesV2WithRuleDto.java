package io.splivo.settlement.app.alloc.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 根据源订单编码列表查询分账明细及规则DTO（应用层）
 * <p>
 * 用于应用层内部传递查询结果数据，包含分账规则配置信息
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QueryBySourceOrderCodesV2WithRuleDto {

    /**
     * 分账时间
     */
    private LocalDateTime allocDateTime;

    /**
     * 源订单编码
     */
    private String sourceOrderCode;

    /**
     * 分账主体方编码
     */
    private String allocPartnerCode;

    /**
     * 分账主体方名称
     */
    private String allocPartnerName;

    /**
     * 分账金额
     */
    private BigDecimal allocAmount;

    /**
     * 分账规则配置
     */
    private AllocRuleConfigDto allocRuleConfig;
}
