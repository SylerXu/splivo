package io.splivo.settlement.domain.alloc.repository;

import java.time.LocalDateTime;
import java.util.List;

import io.splivo.settlement.common.core.PageParam;
import io.splivo.settlement.common.core.PageResult;
import io.splivo.settlement.domain.alloc.value.AllocOrderItem;
import io.splivo.settlement.domain.alloc.value.AllocRefund;
import io.splivo.settlement.domain.alloc.value.AllocRefundQuery;

/**
 * 分账退款查询仓储接口
 * <p>
 * 领域层仓储接口，定义分账退款查询的数据访问契约
 * 职责：只负责数据查询，返回领域值对象，不包含业务逻辑
 * </p>
 *
 * @author Cyborg
 * @since 2025/10/28
 */
public interface AllocRefundQueryRepository {

    /**
     * 查询源订单下所有已支付的分账明细
     *
     * @param sourceOrderCode 源订单编码
     * @return 分账明细列表
     */
    List<AllocOrderItem> queryPaidAllocOrderItems(String sourceOrderCode);

    /**
     * 查询指定分账明细下的所有退款记录
     *
     * @param allocOrderItemCode 分账明细编码
     * @return 退款记录列表
     */
    List<AllocRefund> queryRefundsByItemCode(String allocOrderItemCode);

    /**
     * 分页查询分账退款记录
     * <p>
     * 返回原始查询结果，不包含业务逻辑处理
     * </p>
     *
     * @param partnerCode           公司编码
     * @param allocPartnerCode      分账伙伴编码
     * @param allocRefundCode       分账退款编码
     * @param allocRefundTimeStart  退款时间开始
     * @param allocRefundTimeEnd    退款时间结束
     * @param pageParam             分页参数
     * @return 分页查询结果
     */
    PageResult<AllocRefundQuery> pageQueryAllocRefund(
            String partnerCode,
            String allocPartnerCode,
            String allocRefundCode,
            LocalDateTime allocRefundTimeStart,
            LocalDateTime allocRefundTimeEnd,
            PageParam pageParam
    );
}
