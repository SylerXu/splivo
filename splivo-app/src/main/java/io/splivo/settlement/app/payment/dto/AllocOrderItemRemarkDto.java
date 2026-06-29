package io.splivo.settlement.app.payment.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Cyborg
 * @since 2026/1/23 17:59
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AllocOrderItemRemarkDto {
    /**
     * 收款机构
     */
    private String acquiredChannelOrg;
}
