package io.splivo.settlement.app.alloc.dto;

import java.time.LocalDateTime;

import io.splivo.settlement.common.core.PageParam;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 分页查询分账订单查询参数DTO（应用层）
 * <p>
 * 用于应用层内部传递查询参数，便于后续扩展
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageQueryAllocOrderQueryDto {

    /**
     * 公司编码（必传）
     */
    private String partnerCode;

    /**
     * 分账主体方编码（可选）
     */
    private String allocPartnerCode;

    /**
     * 分账订单编码（可选）
     */
    private String allocOrderCode;

    /**
     * 分账状态（可选）
     */
    private Integer status;

    /**
     * 分账时间开始（可选）
     */
    private LocalDateTime allocTimeStart;

    /**
     * 分账时间结束（可选）
     */
    private LocalDateTime allocTimeEnd;

    /**
     * 是否只进行聚合查询（可选，默认false）
     */
    private Boolean isSum;

    /**
     * 分页参数
     */
    private PageParam pageParam;
}
