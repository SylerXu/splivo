package io.splivo.settlement.domain.payment.value;

import java.util.List;

import io.splivo.settlement.domain.alloc.value.AllocOrder;
import lombok.Builder;
import lombok.Getter;

/**
 * 批量支付计划（领域模型）
 * <p>
 * 职责：封装批量充值支付所需的所有业务数据
 * </p>
 *
 * <p><b>设计原则：</b></p>
 * <ul>
 *   <li>不可变对象：所有字段均为 final，确保线程安全</li>
 *   <li>领域概念：表达"批量支付计划"这一业务概念</li>
 *   <li>业务数据聚合：聚合批量支付所需的核心业务数据</li>
 * </ul>
 *
 * @author Cyborg
 * @since 2025/12/03
 */
@Getter
@Builder
public final class MultiPaymentPlan {

    /**
     * 分账订单列表
     * <p>批量支付场景下，每个分账订单需要单独创建外部订单</p>
     */
    private final List<AllocOrder> allocOrders;

    /**
     * 参与支付的合作方编码列表
     * <p>用于批量查询支付渠道</p>
     */
    private final List<String> partnerCodes;

    /**
     * 是否为合并支付
     * <p>批量支付固定为 true</p>
     */
    private final boolean isMerge;

    /**
     * 根据分账订单列表创建批量支付计划
     *
     * @param allocOrders 分账订单列表
     * @return 批量支付计划
     */
    public static MultiPaymentPlan fromAllocOrders(List<AllocOrder> allocOrders) {
        // 提取所有收款方编码（去重）
        List<String> partnerCodes = allocOrders.stream()
                .map(AllocOrder::getAcquiredPartnerCode)
                .distinct()
                .toList();

        return MultiPaymentPlan.builder()
                .allocOrders(allocOrders)
                .partnerCodes(partnerCodes)
                .isMerge(true)
                .build();
    }
}
