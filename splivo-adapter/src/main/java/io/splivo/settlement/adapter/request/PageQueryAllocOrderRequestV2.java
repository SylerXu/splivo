package io.splivo.settlement.adapter.request;

import java.time.LocalDateTime;

import io.splivo.settlement.common.core.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 分页查询分账订单请求V2
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@Schema(description = "分页查询分账订单请求V2")
public class PageQueryAllocOrderRequestV2 extends PageParam {

    /**
     * 公司编码（必填）
     */
    @NotBlank(message = "公司编码不能为空")
    @Schema(description = "公司编码（双维度查询：先按alloc_order.partner_code查询，查询不到时再按alloc_partner_code查询）",
            example = "PARTNER_001",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String partnerCode;

    /**
     * 分账主体方编码（可选）
     */
    @Schema(description = "分账主体方编码",
            example = "ALLOC_PARTNER_001")
    private String allocPartnerCode;

    /**
     * 分账订单编码（可选）
     */
    @Schema(description = "分账订单编码",
            example = "ALLOC_ORDER_20250124001")
    private String allocOrderCode;

    /**
     * 分账状态（可选，默认2-已分账）
     */
    @Schema(description = "分账状态（1-待分账, 2-已分账）",
            example = "2")
    private Integer status = 2;

    /**
     * 分账时间开始（可选）
     */
    @Schema(description = "分账时间开始",
            example = "2025-06-09 00:00:00")
    private LocalDateTime allocTimeStart;

    /**
     * 分账时间结束（可选）
     */
    @Schema(description = "分账时间结束",
            example = "2025-07-10 00:00:00")
    private LocalDateTime allocTimeEnd;

    /**
     * 是否只进行聚合查询（可选，默认false）
     * 当为true时，只返回count和totalAmount，不返回列表数据
     */
    @Schema(description = "是否只进行聚合查询（true-只返回聚合数据，false-返回列表+聚合数据）",
            example = "false")
    private Boolean isSum = false;
}
