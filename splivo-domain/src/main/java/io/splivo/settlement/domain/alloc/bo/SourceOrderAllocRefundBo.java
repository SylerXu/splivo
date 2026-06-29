package io.splivo.settlement.domain.alloc.bo;

import java.math.BigDecimal;

/**
 * 源订单分账退款业务对象
 * <p>
 * 领域层业务对象，封装源订单分账退款统计信息
 * </p>
 *
 * @param allocOrderItemCode    分账明细编码
 * @param allocOrderCode        分账订单编码
 * @param allocPartnerCode      分账伙伴编码
 * @param allocPartnerName      分账伙伴名称
 * @param acquiredPartnerCode   收款公司编码
 * @param acquiredPartnerName   收款公司名称
 * @param acquiredMerchantCode  收款商户编码
 * @param acquiredMerchantName  收款商户名称
 * @param ratio                 分账比例
 * @param orderAmount           订单金额
 * @param allocAmount           分账金额
 * @param refundedAmount        已退款金额
 * @param refundingAmount       退款中金额
 * @param availableRefundAmount 可退款金额
 * @author Cyborg
 * @since 2025/10/28
 */
public record SourceOrderAllocRefundBo(
        String allocOrderItemCode,
        String allocOrderCode,
        String allocPartnerCode,
        String allocPartnerName,
        String acquiredPartnerCode,
        String acquiredPartnerName,
        String acquiredMerchantCode,
        String acquiredMerchantName,
        BigDecimal ratio,
        BigDecimal orderAmount,
        BigDecimal allocAmount,
        BigDecimal refundedAmount,
        BigDecimal refundingAmount,
        BigDecimal availableRefundAmount) {
}
