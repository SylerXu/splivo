package io.splivo.settlement.app.alloc.dto;

import java.math.BigDecimal;
import java.util.List;

import io.splivo.settlement.domain.alloc.bo.SourceOrderAllocRefundBo;

/**
 * 查询源订单分账退款DTO
 * <p>
 * 应用层数据传输对象，用于在应用层和适配器层之间传递数据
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
public record QuerySourceOrderAllocRefundDto(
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

    /**
     * 从领域对象转换为DTO
     *
     * @param bo 领域业务对象
     * @return QuerySourceOrderAllocRefundDto
     */
    public static QuerySourceOrderAllocRefundDto from(SourceOrderAllocRefundBo bo) {
        return new QuerySourceOrderAllocRefundDto(
                bo.allocOrderItemCode(),
                bo.allocOrderCode(),
                bo.allocPartnerCode(),
                bo.allocPartnerName(),
                bo.acquiredPartnerCode(),
                bo.acquiredPartnerName(),
                bo.acquiredMerchantCode(),
                bo.acquiredMerchantName(),
                bo.ratio(),
                bo.orderAmount(),
                bo.allocAmount(),
                bo.refundedAmount(),
                bo.refundingAmount(),
                bo.availableRefundAmount()
        );
    }

    /**
     * 从领域对象列表转换为DTO列表
     *
     * @param bos 领域对象列表
     * @return DTO列表
     */
    public static List<QuerySourceOrderAllocRefundDto> fromList(List<SourceOrderAllocRefundBo> bos) {
        return bos.stream()
                .map(QuerySourceOrderAllocRefundDto::from)
                .toList();
    }
}
