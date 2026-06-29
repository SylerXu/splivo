package io.splivo.settlement.adapter.vo;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import io.splivo.settlement.app.alloc.dto.PageQueryAllocRefundDto;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 分页查询分账退款响应VO
 * <p>
 * 用于返回分账退款记录的详细信息，包括退款基本信息、关联订单信息和退款金额等。
 * </p>
 *
 * @param refundDate          退款日期
 * @param allocRefundCode     分账退款编码
 * @param refundAmount        退款金额
 * @param bizType             业务类型
 * @param bizTypeName         业务类型名称
 * @param bizName             业务名称
 * @param bizCode             业务编码
 * @param allocOrderCode      分账订单编码
 * @param allocOrderItemCode  分账明细编码
 * @param allocDateTime       分账时间
 * @param allocAmount         分账金额
 * @param sourcePartnerCode   来源伙伴编码
 * @param sourcePartnerName   来源伙伴名称
 * @param sourceOrderAmount   源订单金额
 * @param allocPartnerName    分账伙伴名称
 * @author Cyborg
 * @since 2025/10/28
 */
@Schema(description = "分账退款信息")
public record PageQueryAllocRefundVo(

        @Schema(description = "退款日期", example = "2025-10-28T15:30:00")
        LocalDateTime refundDate,

        @Schema(description = "分账退款编码", example = "ALLOC_REFUND_20251028001")
        String allocRefundCode,

        @Schema(description = "退款金额", example = "50.00")
        BigDecimal refundAmount,

        @Schema(description = "业务类型", example = "1")
        String bizType,

        @Schema(description = "业务类型名称", example = "联合追缴")
        String bizTypeName,

        @Schema(description = "业务名称", example = "停车缴费")
        String bizName,

        @Schema(description = "业务编码", example = "BIZ_PARKING_001")
        String bizCode,

        @Schema(description = "分账订单编码", example = "ALLOC_ORDER_20251028001")
        String allocOrderCode,

        @Schema(description = "分账明细编码", example = "ALLOC_ITEM_20251028001")
        String allocOrderItemCode,

        @Schema(description = "分账时间", example = "2025-10-28T10:00:00")
        LocalDateTime allocDateTime,

        @Schema(description = "分账金额", example = "100.00")
        BigDecimal allocAmount,

        @Schema(description = "来源伙伴编码", example = "SOURCE_PARTNER_001")
        String sourcePartnerCode,

        @Schema(description = "来源伙伴名称", example = "杭州停车公司")
        String sourcePartnerName,

        @Schema(description = "源订单金额", example = "200.00")
        BigDecimal sourceOrderAmount,

        @Schema(description = "分账伙伴名称", example = "温岭停车公司")
        String allocPartnerName) {

    /**
     * 从 DTO 转换为 VO
     *
     * @param dto 分页查询分账退款DTO
     * @return PageQueryAllocRefundVo
     */
    public static PageQueryAllocRefundVo from(PageQueryAllocRefundDto dto) {
        return new PageQueryAllocRefundVo(
                dto.refundDate(),
                dto.allocRefundCode(),
                dto.refundAmount(),
                dto.bizType(),
                dto.bizTypeName(),
                dto.bizName(),
                dto.bizCode(),
                dto.allocOrderCode(),
                dto.allocOrderItemCode(),
                dto.allocDateTime(),
                dto.allocAmount(),
                dto.sourcePartnerCode(),
                dto.sourcePartnerName(),
                dto.sourceOrderAmount(),
                dto.allocPartnerName()
        );
    }

    /**
     * 从 DTO 列表转换为 VO 列表
     *
     * @param dtos DTO列表
     * @return VO列表
     */
    public static List<PageQueryAllocRefundVo> fromList(List<PageQueryAllocRefundDto> dtos) {
        return dtos.stream()
                .map(PageQueryAllocRefundVo::from)
                .toList();
    }
}
