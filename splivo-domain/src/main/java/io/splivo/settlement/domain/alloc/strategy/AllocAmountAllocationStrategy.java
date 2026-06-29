package io.splivo.settlement.domain.alloc.strategy;

import java.math.BigDecimal;
import java.util.List;

import io.splivo.settlement.domain.alloc.context.AllocAmountAllocationContext;
import io.splivo.settlement.domain.alloc.enums.AllocAllocationPolicyType;

/**
 * 分账金额分配策略接口
 * <p>
 * 纯数学策略：只负责"按比例把总金额拆成 N 份"，不感知任何业务对象（AllocRule、AllocOrderItem 等）。
 * 业务规则到比例的转换由调用方（AllocOrderItemSplitter）完成，策略只处理数字。
 * </p>
 *
 * <p><b>实现契约（实现类必须严格遵守）：</b></p>
 * <ol>
 *   <li><b>保序</b>：返回列表的顺序必须与 {@link AllocAmountAllocationContext#ratios()} 的顺序严格一致。
 *       调用方依赖位置对应关系将金额与规则绑定（zip），顺序错乱会导致金额张冠李戴，且不会报错。</li>
 *   <li><b>金额守恒</b>：返回列表所有元素之和必须等于 {@link AllocAmountAllocationContext#totalAmount()}，
 *       不允许有分厘误差。</li>
 *   <li><b>无副作用</b>：实现类必须是无状态纯函数，相同输入始终返回相同输出。</li>
 * </ol>
 *
 * <p><b>保序示例（反例警示）：</b></p>
 * <pre>
 * // 输入：totalAmount=100, ratios=[0.3, 0.5, 0.2]（顺序对应规则A、B、C）
 * // 正确输出：[30, 50, 20]  → 规则A得30，规则B得50，规则C得20
 * // 错误输出：[50, 30, 20]  → 规则A错误地得到了50，金额对应关系完全错乱
 *
 * // LargestRemainderStrategy 内部会按余数排序，但最终必须还原到原始顺序再返回
 * // 参考 LargestRemainderStrategy 中 result[item.index] 的还原写法
 * </pre>
 *
 * @author Cyborg
 * @since 2026/2/2 15:03
 */
public interface AllocAmountAllocationStrategy {

    /**
     * 按策略将总金额拆分为与比例列表等长的金额列表
     * <p>
     * <b>返回值顺序必须与 {@code context.ratios()} 严格一致</b>，调用方依赖位置对应关系绑定规则与金额。
     * </p>
     *
     * @param context 分配上下文，包含总金额、比例列表、精度等
     * @return 每个比例对应的分账金额，顺序与 ratios 一致，总和等于 totalAmount
     */
    List<BigDecimal> allocate(AllocAmountAllocationContext context);

    /**
     * 当前策略类型（用于审计 / 对账 / 配置）
     */
    AllocAllocationPolicyType policyType();
}

