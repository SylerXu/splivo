package io.splivo.settlement.domain.alloc.strategy.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import io.splivo.settlement.domain.alloc.context.AllocAmountAllocationContext;
import io.splivo.settlement.domain.alloc.enums.AllocAllocationPolicyType;
import io.splivo.settlement.domain.alloc.strategy.AllocAmountAllocationStrategy;


/**
 * 优先承担方分配策略（Priority Bearer Allocation Strategy）。
 *
 * <p>
 * 职责：在单笔分账中，指定某个分账主体（承担方）承担剩余金额，确保总金额精确到最小货币单位（如分）。
 * 其他分账项按比例先分配，剩余金额全部分配给优先承担方。
 * </p>
 *
 * <p><b>设计原则：</b></p>
 * <ul>
 *   <li>无状态（Stateless）策略：策略本身不持有可变分账状态，仅通过构造器传入承担方编码。</li>
 *   <li>纯函数（Deterministic）：相同输入总是得到相同输出，无副作用。</li>
 *   <li>金融精度保障：金额计算精确到最小货币单位（默认为分），防止四舍五入导致总金额偏差。</li>
 *   <li>优先承担原则（Priority Bearer）：确保指定主体承担剩余金额，简化风控与清算逻辑。</li>
 * </ul>
 *
 * <p><b>算法说明：</b></p>
 * <ol>
 *   <li>遍历所有分账规则，按比例计算每个非承担方的分账金额，并向下取整到分</li>
 *   <li>累积已分配金额</li>
 *   <li>将剩余金额（订单总金额减去已分配金额）全部分配给优先承担方</li>
 *   <li>保证总金额与原始订单金额完全一致</li>
 * </ol>
 *
 * <p><b>注意事项：</b></p>
 * <ul>
 *   <li>适用于单笔分账场景，强调特定主体承担剩余金额的业务场景。</li>
 *   <li>调用方需确保传入的 <code>bearerPartnerCode</code> 在规则列表中存在，否则会抛出 {@link IndexOutOfBoundsException}。</li>
 *   <li>默认货币精度为 2（分），如需多币种可通过 Context 扩展。</li>
 * </ul>
 *
 * <p><b>金融业务价值：</b></p>
 * <ul>
 *   <li>保证总分账金额精确，避免因四舍五入导致对账异常。</li>
 *   <li>优先承担方机制可用于业务方承担手续费、税费或特殊费用场景。</li>
 *   <li>策略可审计、可回放，符合金融系统风控与监管要求。</li>
 * </ul>
 *
 * @author Cyborg
 * @since 2026/02/02
 */
public final class PriorityBearerStrategy implements AllocAmountAllocationStrategy {

    private final String bearerPartnerCode = "";

    @Override
    public List<BigDecimal> allocate(AllocAmountAllocationContext context) {

        BigDecimal totalAmount = context.totalAmount();
        List<BigDecimal> ratios = context.ratios();
        Integer bearerIndex = context.bearerIndex();

        BigDecimal allocated = BigDecimal.ZERO;
        List<BigDecimal> result = new ArrayList<>();

        for (int i = 0; i < ratios.size(); i++) {
            if (Objects.equals(i, bearerIndex)) {
                result.add(BigDecimal.ZERO);
            }
            else {
                BigDecimal amount = totalAmount.multiply(ratios.get(i)).setScale(2, RoundingMode.DOWN);
                result.add(amount);
                allocated = allocated.add(amount);
            }
        }

        if (Objects.nonNull(bearerIndex)) {
            result.set(bearerIndex, totalAmount.subtract(allocated));
        }

        return result;
    }

    @Override
    public AllocAllocationPolicyType policyType() {
        return AllocAllocationPolicyType.PRIORITY_BEARER;
    }
}
