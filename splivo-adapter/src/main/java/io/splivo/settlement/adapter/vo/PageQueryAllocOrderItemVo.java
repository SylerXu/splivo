package io.splivo.settlement.adapter.vo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import io.splivo.settlement.common.enums.BizTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 分页查询分账订单明细VO
 * <p>
 * 用于分页查询分账订单明细的响应数据，包含分账订单明细的完整信息。
 * 使用 record 类型提供不可变的数据传输对象。
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Schema(description = "分页查询分账订单明细VO")
public record PageQueryAllocOrderItemVo(
        @Schema(description = "分账时间", example = "2025-01-24T10:30:00")
        LocalDateTime allocDateTime,

        @Schema(description = "分账订单明细编码", example = "ALLOC_ITEM_20250124001")
        String allocOrderItemCode,

        @Schema(description = "业务类型", example = "1")
        String bizType,

        @Schema(description = "业务类型名称", example = "联合追缴")
        String bizTypeName,

        @Schema(description = "分账金额", example = "100.50")
        BigDecimal allocAmount,

        @Schema(description = "订单金额", example = "200.00")
        BigDecimal orderAmount,

        @Schema(description = "分账主体方编码", example = "ALLOC_PARTNER_001")
        String allocPartnerCode,

        @Schema(description = "分账主体方名称", example = "分账主体方A")
        String allocPartnerName,

        @Schema(description = "支付来源方编码", example = "SOURCE_PARTNER_001")
        String sourcePartnerCode,

        @Schema(description = "支付来源方名称", example = "支付来源方A")
        String sourcePartnerName,

        @Schema(description = "来源订单编码", example = "SOURCE_ORDER_001")
        String sourceOrderCode,

        @Schema(description = "收款方公司编码", example = "ACQUIRED_PARTNER_001")
        String acquiredPartnerCode,

        @Schema(description = "收款方公司名称", example = "收款方公司A")
        String acquiredPartnerName,

        @Schema(description = "收款方商户编码", example = "ACQUIRED_MERCHANT_001")
        String acquiredMerchantCode,

        @Schema(description = "收款方商户名称", example = "收款方商户A")
        String acquiredMerchantName,

        @Schema(description = "分账订单编码", example = "ALLOC_ORDER_20250124001")
        String allocOrderCode,

        @Schema(description = "分账规则编码", example = "RULE_20250124001")
        String ruleCode) {

    /**
     * 从DTO转换为VO（内聚转换逻辑）
     *
     * @param dto 应用层DTO
     * @return VO对象
     */
    public static PageQueryAllocOrderItemVo from(io.splivo.settlement.app.alloc.dto.PageQueryAllocOrderItemDto dto) {
        // 使用BizTypeEnum转换业务类型名称
        var bizTypeEnum = BizTypeEnum.getByCode(dto.getBizType());
        var bizTypeName = bizTypeEnum != null ? bizTypeEnum.getName() : "未知";

        return new PageQueryAllocOrderItemVo(
                dto.getAllocDateTime(),
                dto.getAllocOrderItemCode(),
                dto.getBizType() != null ? dto.getBizType().toString() : null,
                bizTypeName,
                dto.getAllocAmount(),
                dto.getOrderAmount(),
                dto.getAllocPartnerCode(),
                dto.getAllocPartnerName(),
                dto.getSourcePartnerCode(),
                dto.getSourcePartnerName(),
                dto.getSourceOrderCode(),
                dto.getAcquiredPartnerCode(),
                dto.getAcquiredPartnerName(),
                dto.getAcquiredMerchantCode(),
                dto.getAcquiredMerchantName(),
                dto.getAllocOrderCode(),
                dto.getAllocRuleCode()
        );
    }

    /**
     * 批量转换DTO列表为VO列表
     *
     * @param dtos 应用层DTO列表
     * @return VO列表
     */
    public static java.util.List<PageQueryAllocOrderItemVo> fromList(
            java.util.List<io.splivo.settlement.app.alloc.dto.PageQueryAllocOrderItemDto> dtos) {
        return dtos.stream()
                .map(PageQueryAllocOrderItemVo::from)
                .toList();
    }
}
