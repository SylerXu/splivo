package io.splivo.settlement.adapter.vo;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 根据源订单编码列表查询分账明细及规则VO
 * <p>
 * 用于查询分账明细信息的响应数据，包含分账规则配置信息
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "根据源订单编码列表查询分账明细及规则VO")
public class PageQueryAllocOrderItemBySourceOrderCodeVo {

    @Schema(description = "分账时间", example = "2025-01-24T10:30:00")
    private LocalDateTime allocDateTime;

    @Schema(description = "源订单编码", example = "ORDER_001")
    private String sourceOrderCode;

    @Schema(description = "分账主体方编码", example = "ALLOC_PARTNER_001")
    private String allocPartnerCode;

    @Schema(description = "分账主体方名称", example = "分账主体方A")
    private String allocPartnerName;

    @Schema(description = "分账金额", example = "100.50")
    private BigDecimal allocAmount;

    @Schema(description = "分账规则配置", example = "包含分账比例等配置信息")
    private AllocRuleConfigVo allocRuleConfig;

    /**
     * 分账规则配置VO
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @Schema(description = "分账规则配置")
    public static class AllocRuleConfigVo {

        @Schema(description = "订单来源方编码", example = "SOURCE_PARTNER_001")
        private String sourcePartnerCode;

        @Schema(description = "分账商户列表", example = "包含分账比例、分账公司编码和名称")
        private List<AllocPartnerMerchantVo> allocPartnerMerchantList;
    }

    /**
     * 分账商户信息VO
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @Schema(description = "分账商户信息")
    public static class AllocPartnerMerchantVo {

        @Schema(description = "分账比例", example = "0.5")
        private BigDecimal allocRatio;

        @Schema(description = "分账公司编码", example = "ALLOC_PARTNER_001")
        private String allocPartnerCode;

        @Schema(description = "分账公司名称", example = "分账公司A")
        private String allocPartnerName;
    }
}
