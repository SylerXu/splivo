package io.splivo.settlement.adapter.facade;

import java.util.List;

import io.splivo.settlement.adapter.request.PageQueryAllocRefundRequest;
import io.splivo.settlement.adapter.request.QuerySourceOrderAllocRefundRequest;
import io.splivo.settlement.adapter.vo.PageQueryAllocRefundVo;
import io.splivo.settlement.adapter.vo.QuerySourceOrderAllocRefundVo;
import io.splivo.settlement.common.core.PageResult;
import jakarta.validation.Valid;

/**
 * 分账退款查询门面接口
 *
 * @author Cyborg
 * @since 2025/10/28
 */
public interface AllocRefundQueryFacade {

    /**
     * 查询源订单分账退款信息
     * <p>
     * 根据源订单编码查询所有已支付分账明细的退款统计信息，
     * 包括已退款金额、退款中金额和可退款金额。
     * </p>
     *
     * @param request 查询请求，包含源订单编码
     * @return 分账明细退款信息列表
     */
    List<QuerySourceOrderAllocRefundVo> querySourceOrderAllocRefund(@Valid QuerySourceOrderAllocRefundRequest request);

    /**
     * 分页查询分账退款记录
     * <p>
     * 根据公司编码和分账伙伴编码查询退款记录，支持按退款编码和时间范围过滤。
     * </p>
     *
     * @param request 分页查询请求
     * @return 分页查询结果
     */
    PageResult<PageQueryAllocRefundVo> pageQueryAllocRefund(@Valid PageQueryAllocRefundRequest request);
}
