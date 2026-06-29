package io.splivo.settlement.domain.alloc.bo;

import java.util.List;
import java.util.Objects;

import io.splivo.settlement.common.enums.AllocPayTypeEnum;
import io.splivo.settlement.common.enums.AllocTypeEnum;
import io.splivo.settlement.common.util.StreamUtils;
import io.splivo.settlement.domain.alloc.aggregate.AllocOrderAggregate;
import io.splivo.settlement.domain.alloc.value.AllocOrder;
import io.splivo.settlement.domain.alloc.value.AllocOrderItem;
import io.splivo.settlement.domain.alloc.value.AllocRule;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.apache.commons.collections4.CollectionUtils;

/**
 * 分账数据结果BO（不可变）
 * <p>
 * 封装分账流程生成的聚合列表，提供面向应用层的便捷访问方法。
 * </p>
 *
 * <p><b>DDD职责边界：</b></p>
 * <ul>
 *   <li>支付类型通过 {@link #getAllocPayType()} 方法按需计算（业务逻辑）</li>
 *   <li>持久化策略（批量大小、并发保存）已下沉到仓储/应用层</li>
 * </ul>
 *
 * @author Cyborg
 * @since 2025/10/21
 */
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public final class AllocDataResultBo {

    /**
     * 匹配的分账规则列表
     */
    @Getter
    private final List<AllocRule> allocRules;

    /**
     * 分账订单聚合列表（核心：以聚合为单位管理）
     */
    @Getter
    private final List<AllocOrderAggregate> aggregates;


    // ==================== 便捷访问方法（兼容应用层调用） ====================

    /**
     * 获取所有分账订单（从聚合中提取）
     */
    public List<AllocOrder> getAllocOrders() {
        return StreamUtils.mapToList(aggregates, AllocOrderAggregate::getOrder);
    }

    /**
     * 获取所有分账明细（从聚合中展平提取）
     */
    public List<AllocOrderItem> getAllocOrderItems() {
        return StreamUtils.flatMapToList(aggregates, AllocOrderAggregate::getItems);
    }


    // ==================== 业务行为 ====================

    /**
     * 获取分账支付类型（按需计算）
     * <p>
     * 支付路由规则：
     * <ul>
     *   <li>SINGLE_RECHARGE_PAY: 全部规则都是线下分账（allocType=OFFLINE）</li>
     *   <li>MULTI_RECHARGE_PAY: 其他所有场景</li>
     * </ul>
     * </p>
     *
     * @return 分账支付类型枚举
     */
    public AllocPayTypeEnum getAllocPayType() {
        if (!CollectionUtils.isEmpty(allocRules)) {
            boolean allOffline = allocRules.stream()
                    .allMatch(rule -> Objects.equals(rule.getAllocType(), AllocTypeEnum.OFFLINE.getCode()));
            if (allOffline) {
                return AllocPayTypeEnum.SINGLE_RECHARGE_PAY;
            }
        }
        return AllocPayTypeEnum.MULTI_RECHARGE_PAY;
    }


    // ==================== 工厂方法 ====================

    /**
     * 从聚合列表创建结果
     *
     * @param allocRules  匹配的分账规则列表
     * @param aggregates  分账订单聚合列表
     * @return 分账数据结果BO实例
     */
    public static AllocDataResultBo fromAggregates(
            List<AllocRule> allocRules,
            List<AllocOrderAggregate> aggregates) {
        return new AllocDataResultBo(allocRules, aggregates);
    }
}
