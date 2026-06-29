package io.splivo.settlement.adapter.facade;

import java.util.List;

import io.splivo.settlement.adapter.request.PageQueryAllocOrderItemBySourceOrderCodeRequestV2;
import io.splivo.settlement.adapter.request.PageQueryAllocOrderItemRequestV2;
import io.splivo.settlement.adapter.request.QueryAllocOrderItemByAllocOrderCodeRequest;
import io.splivo.settlement.adapter.vo.AllocOrderItemQueryVo;
import io.splivo.settlement.adapter.vo.PageQueryAllocOrderItemBySourceOrderCodeVo;
import io.splivo.settlement.adapter.vo.PageQueryAllocOrderItemVo;
import io.splivo.settlement.common.core.PageResult;
import jakarta.validation.Valid;

/**
 * 分账订单明细查询门面接口
 *
 * @author Cyborg
 * @since 2026/1/26
 */
public interface AllocOrderItemQueryFacade {

    /**
     * 分页查询分账订单明细V2
     * <p>
     * 查询策略：双维度查询 (partner_code = ? OR alloc_partner_code = ?)
     * </p>
     *
     * @param request 分页查询分账订单明细请求V2
     * @return 分页查询结果
     */
    PageResult<PageQueryAllocOrderItemVo> pageQueryAllocOrderItemV2(@Valid PageQueryAllocOrderItemRequestV2 request);

    /**
     * 按分账订单号查询明细
     * <p>
     * 根据分账订单编码查询该订单下的所有分账明细信息
     * </p>
     *
     * @param request 查询请求参数
     * @return 分账明细列表
     */
    List<AllocOrderItemQueryVo> queryByAllocOrderCode(@Valid QueryAllocOrderItemByAllocOrderCodeRequest request);

    /**
     * 根据源订单编码列表分页查询分账明细及规则V2
     * <p>
     * 查询条件：partner_code = partnerCode AND source_order_code IN (sourceOrderCodeList)
     * 返回结果包含分账规则配置信息
     * </p>
     *
     * @param request 查询请求参数
     * @return 分页查询结果（包含分账规则配置）
     */
    PageResult<PageQueryAllocOrderItemBySourceOrderCodeVo> queryBySourceOrderCodesV2(
            @Valid PageQueryAllocOrderItemBySourceOrderCodeRequestV2 request);
}
