package io.splivo.settlement.domain.alloc.value;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.google.common.collect.Lists;
import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.error.AllocFlowErrorCodeEnum;
import io.splivo.settlement.common.util.StreamUtils;
import io.splivo.settlement.domain.alloc.bo.AllocRuleWithFirstItemBo;
import io.splivo.settlement.domain.alloc.context.AllocAmountAllocationContext;
import io.splivo.settlement.domain.alloc.context.CreateAllocOrderContext;
import io.splivo.settlement.domain.alloc.strategy.AllocAmountAllocationStrategy;
import io.splivo.settlement.domain.alloc.strategy.AllocOrderItemCodeGenerator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;

/**
 * 分账订单明细拆分器（不可变设计）
 * <p>
 * 职责：将单个来源订单按照分账规则拆分成多个分账明细项，采用末尾补差算法确保金额精确一致。
 * </p>
 *
 * <p><b>设计原则：</b></p>
 * <ul>
 *   <li>不可变对象：所有字段均为 final，确保线程安全</li>
 *   <li>纯函数：输入相同则输出相同，无副作用</li>
 *   <li>单一职责：仅负责订单金额拆分计算，不涉及数据持久化</li>
 * </ul>
 *
 * <p><b>核心算法：</b></p>
 * <ol>
 *   <li>前 N-1 个分账项：按比例计算金额，四舍五入到分</li>
 *   <li>最后一个分账项：使用总金额减去已分配金额，实现末尾补差</li>
 *   <li>确保：∑(分账金额) = 订单总金额</li>
 * </ol>
 *
 * @author Cyborg
 * @since 2025/11/19
 */
@Slf4j
@RequiredArgsConstructor
public final class AllocOrderItemSplitter {

    /**
     * 规则查找表：按多个维度预建索引
     */
    private final AllocRuleLookup ruleLookup;

    /**
     * 拆分时间戳：用于设置明细记录的创建时间
     */
    private final LocalDateTime splitTime;

    /**
     * 分账明细编码生成器
     */
    private final AllocOrderItemCodeGenerator codeGenerator;

    /**
     * 分账金额分配策略
     */
    private final AllocAmountAllocationStrategy allocAmountAllocationStrategy;

    /**
     * 拆分单个订单，生成分账明细列表
     *
     * @param orderItem 待拆分的订单项（Command中的SourceOrderItem）
     * @return 拆分后的分账明细列表
     * @throws BizException 当未找到匹配规则时抛出
     */
    public List<AllocOrderItem> split(CreateAllocOrderContext.SourceOrderItem orderItem) {
        // 1. 查找该订单对应的分账规则列表
        var matchingRules = ruleLookup.findRulesBySourcePartner(orderItem.sourcePartnerCode());
        if (CollectionUtils.isEmpty(matchingRules)) {
            log.error("订单的来源方未找到匹配的分账规则V2 | 订单编码={}, 来源方={}",
                    orderItem.sourceOrderCode(), orderItem.sourcePartnerCode());
            throw new BizException(AllocFlowErrorCodeEnum.RULE_NOT_FOUND);
        }

        // 2. 构建规则与首个配置项的组合列表
        var ruleWithFirstItems = buildRuleWithFirstItemList(matchingRules);

        // 3. 按规则组拆分金额（末尾补差）
        return splitByRuleGroup(orderItem, ruleWithFirstItems);
    }

    /**
     * 构建规则与首个配置项的组合列表
     *
     * @param matchingRules 匹配的规则列表
     * @return 规则与首个配置项的组合列表
     */
    private List<AllocRuleWithFirstItemBo> buildRuleWithFirstItemList(List<AllocRule> matchingRules) {
        List<AllocRuleWithFirstItemBo> ruleWithFirstItemList = Lists.newArrayListWithExpectedSize(matchingRules.size());

        for (var matchingRule : matchingRules) {
            ruleWithFirstItemList.add(ruleLookup.findRuleWithFirstItem(matchingRule.getRuleCode()));
        }

        return ruleWithFirstItemList;
    }

    /**
     * 按规则组拆分订单金额（末尾补差算法）
     * <p>
     * 每个规则代表一个 allocPartnerCode，取第一个 AllocRuleItemV2Bo 的分账比例进行计算
     * </p>
     *
     * @param orderItem          订单项（Command中的SourceOrderItem）
     * @param ruleWithFirstItems 规则与首个配置项的组合列表
     * @return 拆分后的分账明细列表
     */
    private List<AllocOrderItem> splitByRuleGroup(
            CreateAllocOrderContext.SourceOrderItem orderItem,
            List<AllocRuleWithFirstItemBo> ruleWithFirstItems) {
        // 计算各分账规则对应的分账金额
        var allocAmountContext = AllocAmountAllocationContext.from(orderItem, ruleWithFirstItems);
        List<BigDecimal> allocatedAmounts = allocAmountAllocationStrategy.allocate(allocAmountContext);

        // 将分账规则和对应金额进行 Zip，统一创建分账明细对象，并添加到结果列表
        return StreamUtils.zipOrderedList(
                ruleWithFirstItems,
                allocatedAmounts,
                (ruleWithItem, allocAmount) ->
                        AllocOrderItem.from(orderItem, ruleWithItem, allocAmount, splitTime, codeGenerator)
        );
    }
}