package io.splivo.settlement.app.alloc.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 分账规则配置DTO（应用层）
 * <p>
 * 包含订单来源方编码和对应的分账商户列表（包含分账比例信息）
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AllocRuleConfigDto {

    /**
     * 订单来源方编码
     */
    private String sourcePartnerCode;

    /**
     * 分账商户列表
     */
    private List<AllocPartnerMerchantDto> allocPartnerMerchantList;
}
