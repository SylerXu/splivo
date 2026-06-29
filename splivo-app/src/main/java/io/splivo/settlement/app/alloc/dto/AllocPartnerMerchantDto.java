package io.splivo.settlement.app.alloc.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 分账商户信息DTO（应用层）
 * <p>
 * 包含分账比例、分账公司编码和名称
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AllocPartnerMerchantDto {

    /**
     * 分账比例
     */
    private BigDecimal allocRatio;

    /**
     * 分账公司编码
     */
    private String allocPartnerCode;

    /**
     * 分账公司名称
     */
    private String allocPartnerName;
}
