package io.splivo.settlement.infrastructure.dto.query;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 分页查询分账订单Result（基础设施层）
 * <p>
 * 用于封装数据库查询结果
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageQueryAllocOrderInfraRow {

    /**
     * 渠道订单时间
     */
    private LocalDateTime channelOrderDate;

    /**
     * 分账订单编码
     */
    private String allocOrderCode;

    /**
     * 收款方公司编码
     */
    private String acquiredPartnerCode;

    /**
     * 收款方商户编码
     */
    private String acquiredMerchantCode;

    /**
     * 备注（JSON格式，包含acquiredPartnerMerchant等信息）
     */
    private String remark;

    /**
     * 分账金额
     */
    private BigDecimal allocAmount;

    /**
     * 渠道订单ID
     */
    private String channelOrderId;

    /**
     * 充值编码
     */
    private String rechargeCode;

    /**
     * 来源批次订单编码
     */
    private String sourceBatchOrderCode;

    /**
     * 分账公司编码
     */
    private String allocPartnerCode;
}
