package io.splivo.settlement.domain.payment.value;

import java.util.List;

import io.splivo.settlement.domain.alloc.bo.MergedOrderBo;
import io.splivo.settlement.domain.alloc.value.AllocOrder;
import lombok.Builder;
import lombok.Getter;

/**
 * 单笔支付计划（领域模型）
 * <p>
 * 职责：封装单笔充值支付所需的所有业务数据
 * </p>
 *
 * <p><b>设计原则：</b></p>
 * <ul>
 *   <li>不可变对象：所有字段均为 final，确保线程安全</li>
 *   <li>领域概念：表达"单笔支付计划"这一业务概念</li>
 *   <li>业务数据聚合：聚合支付所需的核心业务数据</li>
 * </ul>
 *
 * @author Cyborg
 * @since 2025/12/03
 */
@Getter
@Builder
public final class SinglePaymentPlan {

    /**
     * 合并后的订单信息
     * <p>单笔支付场景下，多个分账订单按收款方合并后的结果</p>
     */
    private final MergedOrderBo mergedOrder;

    /**
     * 所有分账订单编码列表
     * <p>用于后续回填外部订单编码（outOrderCode）</p>
     */
    private final List<String> allocOrderCodes;

    /**
     * 收款方编码（acquired_partner_code）
     * <p>用于查询支付渠道</p>
     */
    private final String acquiredPartnerCode;

    /**
     * 是否为合并支付
     * <p>单笔支付固定为 false</p>
     */
    private final boolean isMerge;

    /**
     * 根据分账订单列表创建单笔支付计划
     *
     * @param allocOrders 分账订单列表
     * @return 单笔支付计划
     */
    public static SinglePaymentPlan fromAllocOrders(List<AllocOrder> allocOrders) {
        // 1. 合并订单金额
        MergedOrderBo mergedOrder = MergedOrderBo.mergeFromAllocOrders(allocOrders);

        // 2. 提取所有分账订单编码
        List<String> allocOrderCodes = allocOrders.stream()
                .map(AllocOrder::getAllocOrderCode)
                .toList();

        return SinglePaymentPlan.builder()
                .mergedOrder(mergedOrder)
                .allocOrderCodes(allocOrderCodes)
                .acquiredPartnerCode(mergedOrder.getAcquiredPartnerCode())
                .isMerge(false)
                .build();
    }
}
