package io.splivo.settlement.adapter.vo;

import java.math.BigDecimal;
import java.util.List;

import io.splivo.settlement.app.alloc.dto.QuerySourceOrderAllocRefundDto;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 查询源订单分账退款响应VO
 * <p>
 * 返回源订单下每个分账明细的退款统计信息，包括已退款金额和退款中金额。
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
 * @param refundedAmount        已退款金额（退款成功状态）
 * @param refundingAmount       退款中金额（待处理+处理中状态）
 * @param availableRefundAmount 可退款金额
 * @author Cyborg
 * @since 2025/10/28
 */
@Schema(description = "源订单分账退款信息")
public record QuerySourceOrderAllocRefundVo(

        @Schema(description = "分账明细编码", example = "ALLOC_ITEM_20251028001")
        String allocOrderItemCode,

        @Schema(description = "分账订单编码", example = "ALLOC_ORDER_20251028001")
        String allocOrderCode,

        @Schema(description = "分账伙伴编码", example = "PARTNER_001")
        String allocPartnerCode,

        @Schema(description = "分账伙伴名称", example = "浙江咪网")
        String allocPartnerName,

        @Schema(description = "收款公司编码", example = "ACQUIRED_PARTNER_001")
        String acquiredPartnerCode,

        @Schema(description = "收款公司名称", example = "收款公司A")
        String acquiredPartnerName,

        @Schema(description = "收款商户编码", example = "ACQUIRED_MERCHANT_001")
        String acquiredMerchantCode,

        @Schema(description = "收款商户名称", example = "收款商户A")
        String acquiredMerchantName,

        @Schema(description = "分账比例", example = "0.5000")
        BigDecimal ratio,

        @Schema(description = "订单金额", example = "100.00")
        BigDecimal orderAmount,

        @Schema(description = "分账金额", example = "50.00")
        BigDecimal allocAmount,

        @Schema(description = "已退款金额", example = "10.00")
        BigDecimal refundedAmount,

        @Schema(description = "退款中金额", example = "5.00")
        BigDecimal refundingAmount,

        @Schema(description = "可退款金额", example = "35.00")
        BigDecimal availableRefundAmount
) {

    /**
     * 从 DTO 转换为 VO
     *
     * @param dto 查询源订单分账退款DTO
     * @return QuerySourceOrderAllocRefundVo
     */
    public static QuerySourceOrderAllocRefundVo from(QuerySourceOrderAllocRefundDto dto) {
        return new QuerySourceOrderAllocRefundVo(
                dto.allocOrderItemCode(),
                dto.allocOrderCode(),
                dto.allocPartnerCode(),
                dto.allocPartnerName(),
                dto.acquiredPartnerCode(),
                dto.acquiredPartnerName(),
                dto.acquiredMerchantCode(),
                dto.acquiredMerchantName(),
                dto.ratio(),
                dto.orderAmount(),
                dto.allocAmount(),
                dto.refundedAmount(),
                dto.refundingAmount(),
                dto.availableRefundAmount()
        );
    }

    /**
     * 从 DTO 列表转换为 VO 列表
     *
     * @param dtos DTO列表
     * @return VO列表
     */
    public static List<QuerySourceOrderAllocRefundVo> fromList(List<QuerySourceOrderAllocRefundDto> dtos) {
        return dtos.stream()
                .map(QuerySourceOrderAllocRefundVo::from)
                .toList();
    }
}
