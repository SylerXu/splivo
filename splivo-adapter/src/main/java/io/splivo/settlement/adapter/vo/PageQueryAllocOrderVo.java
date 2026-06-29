package io.splivo.settlement.adapter.vo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 分页查询分账订单VO
 * <p>
 * 用于分页查询分账订单的响应数据，包含分账订单的完整信息。
 * 使用 record 类型提供不可变的数据传输对象。
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Schema(description = "分页查询分账订单VO")
public record PageQueryAllocOrderVo(
        @Schema(description = "渠道订单时间", example = "2025-01-24T10:30:00")
        LocalDateTime channelOrderDate,

        @Schema(description = "分账订单编码", example = "ALLOC_ORDER_20250124001")
        String allocOrderCode,

        @Schema(description = "收款方公司编码", example = "ACQUIRED_PARTNER_001")
        String acquiredPartnerCode,

        @Schema(description = "收款方公司名称", example = "收款方公司A")
        String acquiredPartnerName,

        @Schema(description = "收款方商户编码", example = "ACQUIRED_MERCHANT_001")
        String acquiredMerchantCode,

        @Schema(description = "收款方商户名称", example = "收款方商户A")
        String acquiredMerchantName,

        @Schema(description = "分账金额", example = "100.50")
        BigDecimal allocAmount,

        @Schema(description = "渠道订单ID", example = "CHANNEL_ORDER_123456")
        String channelOrderId,

        @Schema(description = "充值编码", example = "RECHARGE_20250124001")
        String rechargeCode,

        @Schema(description = "来源批次订单编码", example = "BATCH_ORDER_20250124001")
        String sourceBatchOrderCode,

        @Schema(description = "分账公司编码", example = "ALLOC_PARTNER_001")
        String allocPartnerCode,

        @Schema(description = "分账公司名称", example = "分账公司A")
        String allocPartnerName) {

    /**
     * 从DTO转换为VO（内聚转换逻辑）
     *
     * @param dto 应用层DTO
     * @return VO对象
     */
    public static PageQueryAllocOrderVo from(io.splivo.settlement.app.alloc.dto.PageQueryAllocOrderDto dto) {
        return new PageQueryAllocOrderVo(
                dto.getChannelOrderDate(),
                dto.getAllocOrderCode(),
                dto.getAcquiredPartnerCode(),
                dto.getAcquiredPartnerName(),
                dto.getAcquiredMerchantCode(),
                dto.getAcquiredMerchantName(),
                dto.getAllocAmount(),
                dto.getChannelOrderId(),
                dto.getRechargeCode(),
                dto.getSourceBatchOrderCode(),
                dto.getAllocPartnerCode(),
                dto.getAllocPartnerName()
        );
    }

    /**
     * 批量转换DTO列表为VO列表
     *
     * @param dtos 应用层DTO列表
     * @return VO列表
     */
    public static java.util.List<PageQueryAllocOrderVo> fromList(
            java.util.List<io.splivo.settlement.app.alloc.dto.PageQueryAllocOrderDto> dtos) {
        return dtos.stream()
                .map(PageQueryAllocOrderVo::from)
                .toList();
    }
}
