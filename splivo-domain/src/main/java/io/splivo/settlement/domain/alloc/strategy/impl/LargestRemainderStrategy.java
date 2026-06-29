package io.splivo.settlement.domain.alloc.strategy.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

import io.splivo.settlement.domain.alloc.context.AllocAmountAllocationContext;
import io.splivo.settlement.domain.alloc.enums.AllocAllocationPolicyType;
import io.splivo.settlement.domain.alloc.strategy.AllocAmountAllocationStrategy;

/**
 * 最大余数分配策略（Largest Remainder Allocation Strategy）。
 *
 * <p>
 * 职责：将单笔订单金额按照分账比例拆分为多个分账明细，确保总金额精确到最小货币单位（如分），并且
 * 按最大余数法处理四舍五入导致的误差。
 * </p>
 *
 * <p><b>设计原则：</b></p>
 * <ul>
 *   <li>无状态（Stateless）：策略不持有任何可变状态，可在高并发环境下安全复用。</li>
 *   <li>纯函数（Deterministic）：相同输入总是得到相同输出，无副作用。</li>
 *   <li>金融精度保障：所有金额计算以 {@link BigDecimal} 精确到指定货币精度（默认为分）。</li>
 * </ul>
 *
 * <p><b>算法说明：</b></p>
 * <ol>
 *   <li>计算每个分账项的理论金额：<code>totalAmount × 分账比例</code></li>
 *   <li>向下取整（floor）到最小货币单位，得到基础分配金额</li>
 *   <li>计算每个分账项的余数：理论金额减去 floor</li>
 *   <li>将所有分账项按余数降序排序</li>
 *   <li>按剩余金额单位（如分）从大到小依次分配，直到总金额与原始订单金额一致</li>
 * </ol>
 *
 * <p><b>注意事项：</b></p>
 * <ul>
 *   <li>适用于单笔分账场景，不涉及多笔订单轧差或清算级处理。</li>
 *   <li>调用者需保证输入规则列表顺序与分账逻辑一致，以保证输出顺序可预测。</li>
 *   <li>默认货币精度为 2（分），如果业务有多币种需求，请通过包装 Context 调整精度。</li>
 * </ul>
 *
 * <p><b>金融业务价值：</b></p>
 * <ul>
 *   <li>保证分账金额精确可控，防止因四舍五入引起总金额不一致。</li>
 *   <li>最大化遵循比例分配原则，优先满足余数大的分账项。</li>
 *   <li>可审计、可回放，符合金融系统风控与监管要求。</li>
 * </ul>
 *
 * @author Cyborg
 * @since 2026/02/02
 */

public final class LargestRemainderStrategy implements AllocAmountAllocationStrategy {

    @Override
    public List<BigDecimal> allocate(AllocAmountAllocationContext context) {

        BigDecimal totalAmount = context.totalAmount();
        List<BigDecimal> ratios = context.ratios();

        int scale = context.scale();
        BigDecimal unit = BigDecimal.ONE.movePointLeft(scale);

        record Item(int index, BigDecimal floor, BigDecimal remainder) {
        }

        List<Item> items = new ArrayList<>();
        BigDecimal sumFloor = BigDecimal.ZERO;

        for (int i = 0; i < ratios.size(); i++) {
            BigDecimal exact = totalAmount.multiply(ratios.get(i));

            BigDecimal floor = exact.setScale(scale, RoundingMode.DOWN);
            BigDecimal remainder = exact.subtract(floor);

            items.add(new Item(i, floor, remainder));
            sumFloor = sumFloor.add(floor);
        }

        long remainCents = totalAmount
                .subtract(sumFloor)
                .movePointRight(scale)
                .longValueExact();

        items.sort((a, b) -> b.remainder.compareTo(a.remainder));

        BigDecimal[] result = new BigDecimal[ratios.size()];
        for (Item item : items) {
            result[item.index] = item.floor;
        }

        for (int i = 0; i < remainCents; i++) {
            result[items.get(i).index] = result[items.get(i).index].add(unit);
        }

        return List.of(result);
    }

    @Override
    public AllocAllocationPolicyType policyType() {
        return AllocAllocationPolicyType.LARGEST_REMAINDER;
    }
}
