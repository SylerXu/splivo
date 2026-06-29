package io.splivo.settlement.app.alloc.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 分页查询分账订单DTO（应用层）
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
public class PageQueryAllocOrderDto {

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
     * 收款方公司名称（从remark JSON中解析）
     */
    private String acquiredPartnerName;

    /**
     * 收款方商户编码
     */
    private String acquiredMerchantCode;

    /**
     * 收款方商户名称（从remark JSON中解析）
     */
    private String acquiredMerchantName;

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

    /**
     * 分账公司名称（从remark JSON中解析）
     */
    private String allocPartnerName;
}
