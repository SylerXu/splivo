package io.splivo.settlement.domain.alloc.repository;

import java.util.List;
import java.util.Map;

import io.splivo.settlement.domain.alloc.value.AllocOrder;
import io.splivo.settlement.domain.alloc.value.AllocOrderItem;

/**
 * 分账订单仓库接口（领域层定义） 这里初步设计没有将它按照CQRS架构拆分，因为这里操作太少了，等复杂起来最好按照CQRS架构拆分
 * <p>
 * 职责：提供分账订单和明细的数据访问能力，不依赖具体实现
 * </p>
 *
 * @author Cyborg
 * @since 2025/11/14
 */
public interface AllocOrderRepository {

    /**
     * 批量保存分账订单和明细
     *
     * @param orders 分账订单列表
     * @param items 分账明细列表
     */
    void saveAllOrdersAndItems(List<AllocOrder> orders, List<AllocOrderItem> items);

    /**
     * 批量更新outOrderCode
     *
     * @param allocOrderCodeToOutOrderCodeMap 分账订单编码到外部订单编码的映射
     */
    void batchUpdateOutOrderCode(Map<String, String> allocOrderCodeToOutOrderCodeMap);

    /**
     * 更新outOrderCode
     *
     * @param allocOrderCodes 分账订单编码列表
     * @param outOrderCode 外部订单编码
     */
    void updateOutOrderCode(List<String> allocOrderCodes, String outOrderCode);
}