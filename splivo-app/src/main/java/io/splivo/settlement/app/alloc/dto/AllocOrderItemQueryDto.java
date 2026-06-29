package io.splivo.settlement.app.alloc.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 分账订单明细查询DTO（应用层）
 * <p>
 * 用于应用层内部传递查询结果数据
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AllocOrderItemQueryDto {

    /**
     * 分账时间
     */
    private LocalDateTime allocDateTime;

    /**
     * 分账明细编码
     */
    private String allocOrderItemCode;

    /**
     * 分账金额
     */
    private BigDecimal allocAmount;

    /**
     * 分账方编码
     */
    private String allocPartnerCode;

    /**
     * 分账方名称
     */
    private String allocPartnerName;

    /**
     * 来源方编码
     */
    private String sourcePartnerCode;

    /**
     * 来源方名称
     */
    private String sourcePartnerName;

    /**
     * 来源订单编码
     */
    private String sourceOrderCode;

    /**
     * 来源订单金额
     */
    private BigDecimal sourceOrderAmount;
}
