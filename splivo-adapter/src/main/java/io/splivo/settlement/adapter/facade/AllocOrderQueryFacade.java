package io.splivo.settlement.adapter.facade;

import io.splivo.settlement.adapter.request.PageQueryAllocOrderRequestV2;
import io.splivo.settlement.adapter.vo.PageQueryAllocOrderVo;
import io.splivo.settlement.common.core.PageResult;
import jakarta.validation.Valid;

/**
 * 分账订单查询门面接口
 *
 * @author Cyborg
 * @since 2026/1/26
 */
public interface AllocOrderQueryFacade {

    /**
     * 分页查询分账订单V2
     * <p>
     * 查询策略：双维度查询 (partner_code = ? OR alloc_partner_code = ?)
     * </p>
     *
     * @param request 分页查询分账订单请求V2
     * @return 分页查询结果
     */
    PageResult<PageQueryAllocOrderVo> pageQueryAllocOrderV2(@Valid PageQueryAllocOrderRequestV2 request);
}
