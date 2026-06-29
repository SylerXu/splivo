package io.splivo.settlement.adapter.request;

import java.time.LocalDateTime;

import io.splivo.settlement.common.core.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 分页查询分账退款请求
 * <p>
 * 用于分页查询分账退款记录，支持按公司编码、分账伙伴编码、退款编码和时间范围进行过滤查询。
 * </p>
 *
 * @author Cyborg
 * @since 2025/10/28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "分页查询分账退款请求")
public class PageQueryAllocRefundRequest extends PageParam {

    /**
     * 公司编码
     */
    @Schema(description = "公司编码", example = "PARTNER_001", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "公司编码不能为空")
    private String partnerCode;

    /**
     * 分账伙伴编码（可选）
     */
    @Schema(description = "分账伙伴编码", example = "ALLOC_PARTNER_001")
    private String allocPartnerCode;

    /**
     * 分账退款编码（可选）
     */
    @Schema(description = "分账退款编码", example = "ALLOC_REFUND_20251028001")
    private String allocRefundCode;

    /**
     * 退款时间开始（可选）
     */
    @Schema(description = "退款时间开始", example = "2025-10-01T00:00:00")
    private LocalDateTime allocRefundTimeStart;

    /**
     * 退款时间结束（可选）
     */
    @Schema(description = "退款时间结束", example = "2025-10-28T23:59:59")
    private LocalDateTime allocRefundTimeEnd;
}
