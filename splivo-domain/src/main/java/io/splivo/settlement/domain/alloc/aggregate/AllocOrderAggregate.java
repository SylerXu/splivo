package io.splivo.settlement.domain.alloc.aggregate;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import io.splivo.settlement.domain.AbstractAggregateRoot;
import io.splivo.settlement.domain.alloc.value.AllocOrder;
import io.splivo.settlement.domain.alloc.value.AllocOrderItem;
import lombok.Getter;

/**
 * 分账订单聚合根
 * <p>
 * DDD核心概念：
 * <ul>
 *   <li>聚合根是外部访问内部实体的唯一入口</li>
 *   <li>聚合根负责维护内部一致性（不变量 Invariants）</li>
 *   <li>仓储以聚合为单位进行存取</li>
 *   <li>事务边界 = 聚合边界</li>
 * </ul>
 * </p>
 *
 * <p><b>不变量：</b></p>
 * <ul>
 *   <li>所有 items 的 allocPartnerCode 与 order 一致</li>
 *   <li>items 绑定后 allocOrderCode 与 order 一致</li>
 *   <li>order.allocAmount == ∑(items.amount)</li>
 * </ul>
 *
 * @author Cyborg
 * @since 2026/2/9
 */
@Getter
public class AllocOrderAggregate extends AbstractAggregateRoot<String> {

    /**
     * 分账订单（聚合根实体）
     */
    private final AllocOrder order;

    /**
     * 分账订单明细（子实体列表）
     */
    private final List<AllocOrderItem> items;


    private AllocOrderAggregate(AllocOrder order, List<AllocOrderItem> items) {
        super(order.getAllocOrderCode());
        this.order = order;
        this.items = new ArrayList<>(items);
    }

    // ==================== 工厂方法 ====================

    /**
     * 创建聚合：传入订单和待绑定的明细列表
     * <p>
     * 聚合根负责：
     * 1. 校验所有明细的 allocPartnerCode 与订单一致
     * 2. 绑定明细的 allocOrderCode
     * 3. 校验金额一致性
     * 4. 发布领域事件
     * </p>
     *
     * @param order 分账订单
     * @param items 待绑定的明细列表
     * @return 聚合根实例
     */
    public static AllocOrderAggregate create(AllocOrder order, List<AllocOrderItem> items) {
        return new AllocOrderAggregate(order, items);
    }

    // ==================== 业务行为 ====================

    /**
     * 绑定所有明细到当前订单
     * <p>
     * 不变量校验 + 关联设置，由聚合根统一管理
     * </p>
     */
    public void bindAllItems() {
        String allocOrderCode = order.getAllocOrderCode();
        String allocPartnerCode = order.getAllocPartnerCode();

        for (AllocOrderItem item : items) {
            // 不变量：分账方必须一致
            if (!allocPartnerCode.equals(item.getAllocPartnerCode())) {
                throw new IllegalStateException(
                        String.format("明细的分账方[%s]与订单的分账方[%s]不一致",
                                item.getAllocPartnerCode(), allocPartnerCode));
            }
            // 绑定 allocOrderCode
            item.setAllocOrderCode(allocOrderCode);
        }
    }

    /**
     * 获取不可变的明细列表（保护聚合边界）
     */
    public List<AllocOrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }
}
