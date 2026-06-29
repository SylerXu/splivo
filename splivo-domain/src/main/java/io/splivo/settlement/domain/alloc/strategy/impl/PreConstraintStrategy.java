package io.splivo.settlement.domain.alloc.strategy.impl;

import java.math.BigDecimal;
import java.util.List;

import io.splivo.settlement.common.exception.IllegalArgsException;
import io.splivo.settlement.domain.alloc.context.AllocAmountAllocationContext;
import io.splivo.settlement.domain.alloc.enums.AllocAllocationPolicyType;
import io.splivo.settlement.domain.alloc.strategy.AllocAmountAllocationStrategy;

/**
 * 前置比例约束分配策略（Pre-Constraint Allocation Strategy）。
 *
 * <p>
 * 职责：在分账执行前对规则比例进行严格校验，确保总分账比例精确等于 1，然后按最大余数法
 * 进行金额分配。
 * </p>
 *
 * <p><b>设计原则：</b></p>
 * <ul>
 *   <li>无状态（Stateless）：策略不持有任何可变状态，可在高并发环境下安全复用。</li>
 *   <li>纯函数（Deterministic）：相同输入总是得到相同输出，无副作用。</li>
 *   <li>金融精度保障：所有金额计算以 {@link BigDecimal} 精确到最小货币单位（默认为分）。</li>
 *   <li>先验约束（Pre-Constraint）：在分配前严格校验比例合法性，防止分账比例错误导致金额偏差。</li>
 * </ul>
 *
 * <p><b>算法说明：</b></p>
 * <ol>
 *   <li>计算所有分账规则项的比例总和，必须精确等于 1；否则抛出 {@link IllegalArgsException}</li>
 *   <li>比例合法后，调用 {@link LargestRemainderStrategy} 执行金额分配</li>
 *   <li>最终确保总分账金额与订单金额完全一致，并最大化保留比例公平性</li>
 * </ol>
 *
 * <p><b>注意事项：</b></p>
 * <ul>
 *   <li>适用于单笔分账场景，强调规则比例正确性，防止错误比例导致金额偏差。</li>
 *   <li>如果分账规则比例不等于 1，将直接抛出异常；调用方需保证规则配置正确。</li>
 *   <li>默认货币精度为 2（分），与 {@link LargestRemainderStrategy} 保持一致。</li>
 * </ul>
 *
 * <p><b>金融业务价值：</b></p>
 * <ul>
 *   <li>保证分账比例合法性，防止因配置错误产生对账异常。</li>
 *   <li>继承最大余数法，保证分账总金额精确且公平分配。</li>
 *   <li>可审计、可回放，符合金融系统风控与监管要求。</li>
 * </ul>
 *
 * @author Cyborg
 * @since 2026/02/02
 */

public final class PreConstraintStrategy implements AllocAmountAllocationStrategy {

    @Override
    public List<BigDecimal> allocate(AllocAmountAllocationContext context) {

        List<BigDecimal> ratios = context.ratios();

        BigDecimal sumRatio = ratios.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        if (sumRatio.compareTo(BigDecimal.ONE) != 0) {
            throw new IllegalArgsException("分账比例不合法，必须精确等于1");
        }

        // 可直接复用最大余额法
        return new LargestRemainderStrategy().allocate(context);
    }

    @Override
    public AllocAllocationPolicyType policyType() {
        return AllocAllocationPolicyType.PRE_CONSTRAINT;
    }
}
