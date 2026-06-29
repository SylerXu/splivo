package io.splivo.settlement.domain.alloc.strategy.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

import io.splivo.settlement.domain.alloc.context.AllocAmountAllocationContext;
import io.splivo.settlement.domain.alloc.enums.AllocAllocationPolicyType;
import io.splivo.settlement.domain.alloc.strategy.AllocAmountAllocationStrategy;

/**
 * 末尾补差分配策略（Tail Difference Allocation Strategy）。
 *
 * <p>
 * 职责：将单笔订单金额按照分账比例拆分为多个分账明细，前 N-1 个分账项按比例四舍五入，
 * 最后一个分账项承担剩余金额，确保总金额精确到最小货币单位（如分）。
 * </p>
 *
 * <p><b>设计原则：</b></p>
 * <ul>
 *   <li>无状态（Stateless）：策略不持有任何可变状态，可在高并发环境下安全复用。</li>
 *   <li>纯函数（Deterministic）：相同输入总是得到相同输出，无副作用。</li>
 *   <li>金融精度保障：金额计算精确到最小货币单位（默认为分），保证总金额一致。</li>
 *   <li>末尾补差原则（Tail Difference）：通过最后一项承担四舍五入产生的累计误差，保证精确一致性。</li>
 * </ul>
 *
 * <p><b>算法说明：</b></p>
 * <ol>
 *   <li>前 N-1 个分账项按比例计算金额，并四舍五入到最小货币单位</li>
 *   <li>累积已分配金额</li>
 *   <li>最后一个分账项金额 = 总金额 - 已分配金额</li>
 *   <li>保证 ∑(分账金额) = 订单总金额，避免对账异常</li>
 * </ol>
 *
 * <p><b>注意事项：</b></p>
 * <ul>
 *   <li>适用于单笔分账场景，简单高效，易于理解和维护。</li>
 *   <li>调用方需保证分账规则列表非空，否则会抛出异常或结果不符合预期。</li>
 *   <li>默认货币精度为 2（分），如需多币种可通过 Context 扩展。</li>
 * </ul>
 *
 * <p><b>金融业务价值：</b></p>
 * <ul>
 *   <li>保证分账金额总和精确一致，防止因四舍五入产生的微小误差导致对账差异。</li>
 *   <li>实现简单、执行效率高，适合高频交易或小额分账场景。</li>
 *   <li>策略可审计、可回放，符合金融系统风控与监管要求。</li>
 * </ul>
 *
 * @author Cyborg
 * @since 2026/02/02
 */
public final class TailDifferenceStrategy implements AllocAmountAllocationStrategy {

    @Override
    public List<BigDecimal> allocate(AllocAmountAllocationContext context) {
        List<BigDecimal> ratios = context.ratios();
        BigDecimal totalAmount = context.totalAmount();

        int size = ratios.size();
        List<BigDecimal> result = new ArrayList<>(size);

        BigDecimal allocated = BigDecimal.ZERO;

        for (int i = 0; i < size - 1; i++) {
            BigDecimal amount = totalAmount
                    .multiply(ratios.get(i))
                    .setScale(2, RoundingMode.HALF_UP);

            result.add(amount);
            allocated = allocated.add(amount);
        }

        result.add(totalAmount.subtract(allocated));
        return result;
    }

    @Override
    public AllocAllocationPolicyType policyType() {
        return AllocAllocationPolicyType.TAIL_DIFFERENCE;
    }
}
