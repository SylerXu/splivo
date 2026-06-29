package io.splivo.settlement.adapter.vo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 分账订单明细查询响应VO
 * <p>
 * 返回某个分账订单下的明细信息，包括分账方、来源方、金额等核心信息
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Schema(description = "分账订单明细查询响应")
public record AllocOrderItemQueryVo(
        @Schema(description = "分账时间", example = "2025-10-30T14:30:00")
        LocalDateTime allocDateTime,

        @Schema(description = "分账明细编码", example = "ALLOC_ITEM_20251030001")
        String allocOrderItemCode,

        @Schema(description = "分账金额", example = "100.00")
        BigDecimal allocAmount,

        @Schema(description = "分账方编码", example = "ALLOC_PARTNER_001")
        String allocPartnerCode,

        @Schema(description = "分账方名称", example = "分账公司A")
        String allocPartnerName,

        @Schema(description = "来源方编码", example = "SOURCE_PARTNER_001")
        String sourcePartnerCode,

        @Schema(description = "来源方名称", example = "来源公司A")
        String sourcePartnerName,

        @Schema(description = "来源订单编码", example = "SOURCE_ORDER_20251030001")
        String sourceOrderCode,

        @Schema(description = "来源订单金额", example = "500.00")
        BigDecimal sourceOrderAmount) {

    /**
     * 从DTO转换为VO（内聚转换逻辑）
     *
     * @param dto 应用层DTO
     * @return VO对象
     */
    public static AllocOrderItemQueryVo from(io.splivo.settlement.app.alloc.dto.AllocOrderItemQueryDto dto) {
        return new AllocOrderItemQueryVo(
                dto.getAllocDateTime(),
                dto.getAllocOrderItemCode(),
                dto.getAllocAmount(),
                dto.getAllocPartnerCode(),
                dto.getAllocPartnerName(),
                dto.getSourcePartnerCode(),
                dto.getSourcePartnerName(),
                dto.getSourceOrderCode(),
                dto.getSourceOrderAmount()
        );
    }

    /**
     * 批量转换DTO列表为VO列表
     *
     * @param dtos 应用层DTO列表
     * @return VO列表
     */
    public static java.util.List<AllocOrderItemQueryVo> fromList(
            java.util.List<io.splivo.settlement.app.alloc.dto.AllocOrderItemQueryDto> dtos) {
        return dtos.stream()
                .map(AllocOrderItemQueryVo::from)
                .toList();
    }
}
