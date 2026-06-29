package io.splivo.settlement.adapter.request;

import java.time.LocalDateTime;

import io.splivo.settlement.common.core.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 分页查询分账订单明细请求V2
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@Schema(description = "分页查询分账订单明细请求v2")
public class PageQueryAllocOrderItemRequestV2 extends PageParam {

    /**
     * 公司编码（必传）
     */
    @NotBlank(message = "公司编码不能为空")
    @Schema(description = "公司编码（双维度查询：先按alloc_order.partner_code查询，查询不到时再按alloc_partner_code查询）",
            example = "PARTNER_001", requiredMode = Schema.RequiredMode.REQUIRED)
    private String partnerCode;

    /**
     * 分账公司编码（可选）
     */
    @Schema(description = "分账公司编码", example = "ALLOC_PARTNER_001")
    private String allocPartnerCode;

    /**
     * 分账明细单号（可选）
     */
    @Schema(description = "分账明细单号", example = "ALLOC_ITEM_001")
    private String allocOrderItemCode;

    /**
     * 状态：默认已支付
     */
    @Schema(description = "状态（默认已支付）", example = "1")
    private Integer status = 1;

    /**
     * 支付渠道/来源伙伴编码（可选）
     */
    @Schema(description = "支付渠道/来源伙伴编码", example = "SOURCE_PARTNER_001")
    private String sourcePartnerCode;

    /**
     * 分账时间开始（可选）
     */
    @Schema(description = "分账时间开始", example = "2025-06-09T00:00:00")
    private LocalDateTime allocTimeStart;

    /**
     * 分账时间结束（可选）
     */
    @Schema(description = "分账时间结束", example = "2025-07-10T00:00:00")
    private LocalDateTime allocTimeEnd;

    /**
     * 是否只进行聚合查询（可选，默认false）
     * 当为true时，只返回count和totalAmount，不返回列表数据
     */
    @Schema(description = "是否只进行聚合查询（true-只返回聚合数据，false-返回列表+聚合数据）",
            example = "false")
    private Boolean isSum = false;
}
