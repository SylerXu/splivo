package io.splivo.settlement.app.alloc.dto;

import java.time.LocalDateTime;

import io.splivo.settlement.common.core.PageParam;
import lombok.Builder;
import lombok.Data;

/**
 * 分页查询分账退款查询参数DTO
 * <p>
 * 应用层查询参数对象，用于在应用层和领域层之间传递查询条件
 * </p>
 *
 * @author Cyborg
 * @since 2025/10/28
 */
@Data
@Builder
public class PageQueryAllocRefundQueryDto {

    /**
     * 公司编码
     */
    private String partnerCode;

    /**
     * 分账伙伴编码
     */
    private String allocPartnerCode;

    /**
     * 分账退款编码
     */
    private String allocRefundCode;

    /**
     * 退款时间开始
     */
    private LocalDateTime allocRefundTimeStart;

    /**
     * 退款时间结束
     */
    private LocalDateTime allocRefundTimeEnd;

    /**
     * 分页参数
     */
    private PageParam pageParam;
}
