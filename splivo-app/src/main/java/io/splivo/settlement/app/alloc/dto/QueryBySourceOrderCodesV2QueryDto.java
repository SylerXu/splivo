package io.splivo.settlement.app.alloc.dto;

import java.util.List;

import io.splivo.settlement.common.core.PageParam;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 根据源订单编码列表查询分账明细查询参数DTO（应用层）
 * <p>
 * 用于封装查询参数，便于后续扩展
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QueryBySourceOrderCodesV2QueryDto {

    /**
     * 合作方编码
     */
    private String partnerCode;

    /**
     * 源订单编码列表
     */
    private List<String> sourceOrderCodeList;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 分页参数
     */
    private PageParam pageParam;
}
