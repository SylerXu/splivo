package io.splivo.settlement.domain.alloc.context;

import java.math.BigDecimal;
import java.util.List;

import io.splivo.settlement.common.exception.IllegalArgsException;
import io.splivo.settlement.domain.alloc.bo.AllocRuleItemV2Bo;
import io.splivo.settlement.domain.alloc.bo.AllocRuleWithFirstItemBo;
import org.apache.commons.collections4.CollectionUtils;

import org.springframework.lang.Nullable;

/**
 * 分账金额分配策略上下文
 * <p>
 * 用于封装分账金额分配策略所需的所有输入参数，包括总金额、分配比例、可选的优先承担方索引和金额精度。
 * </p>
 *
 * @param totalAmount   待分配的订单总金额（单位：元）
 * @param ratios        每个分账规则的分配比例列表，比例值范围为 [0, 1]，按规则顺序排列
 * @param bearerIndex   可选的优先承担方索引，用于指定哪个分账主体承担剩余金额（适用于优先承担方策略）
 * @param scale         金额计算精度（小数位数），默认为 2（精确到分）
 * @author Cyborg
 * @since 2026/2/2 17:18
 */
public record AllocAmountAllocationContext(
        BigDecimal totalAmount,
        List<BigDecimal> ratios,
        @Nullable Integer bearerIndex,
        Integer scale
) {

    /**
     * 规范化构造器：对 scale 参数进行校验和默认值处理
     */
    public AllocAmountAllocationContext {

        // scale 默认处理
        if (scale == null || scale < 0) {
            scale = 2;
        }

        // totalAmount 校验
        if (totalAmount == null || totalAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgsException("订单总金额必须大于 0");
        }

        // ratios 校验
        if (CollectionUtils.isEmpty(ratios)) {
            throw new IllegalArgsException("分账比例列表不能为空");
        }
        BigDecimal sumRatios = ratios.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal epsilon = new BigDecimal("0.0001");
        if (sumRatios.subtract(BigDecimal.ONE).abs().compareTo(epsilon) > 0) {
            throw new IllegalArgsException("分账比例总和必须等于 1，当前总和：" + sumRatios);
        }

        // bearerIndex 校验
        if (bearerIndex != null) {
            if (bearerIndex < 0 || bearerIndex >= ratios.size()) {
                throw new IllegalArgsException("优先承担方索引非法: " + bearerIndex + ", 应在 [0," + (ratios.size() - 1) + "] 范围内");
            }
        }

        // ratios 防止外部修改（可选）
        ratios = List.copyOf(ratios);
    }

    /**
     * 工厂方法：从源订单项和分账规则列表创建上下文对象（不指定优先承担方）
     * <p>
     * 从源订单项中提取订单总金额，从分账规则列表中提取各规则的分账比例。
     * </p>
     *
     * @param orderItem        源订单项，包含订单总金额
     * @param ruleWithFirstItems 分账规则与首个配置项的组合列表，包含各规则的分账比例
     * @return 构建好的分账金额分配策略上下文对象
     */
    public static AllocAmountAllocationContext from(
            CreateAllocOrderContext.SourceOrderItem orderItem,
            List<AllocRuleWithFirstItemBo> ruleWithFirstItems) {
        return from(orderItem, ruleWithFirstItems, null);
    }

    /**
     * 工厂方法：从源订单项和分账规则列表创建上下文对象（可指定优先承担方）
     * <p>
     * 从源订单项中提取订单总金额，从分账规则列表中提取各规则的分账比例。
     * </p>
     *
     * @param orderItem        源订单项，包含订单总金额
     * @param ruleWithFirstItems 分账规则与首个配置项的组合列表，包含各规则的分账比例
     * @param bearerIndex      可选的优先承担方索引，用于指定哪个分账主体承担剩余金额
     * @return 构建好的分账金额分配策略上下文对象
     */
    public static AllocAmountAllocationContext from(
            CreateAllocOrderContext.SourceOrderItem orderItem,
            List<AllocRuleWithFirstItemBo> ruleWithFirstItems,
            @Nullable Integer bearerIndex) {

        // 提取订单总金额
        BigDecimal totalAmount = orderItem.orderAmount();

        // 提取各分账规则的分账比例
        List<BigDecimal> ratios = ruleWithFirstItems.stream()
                .map(AllocRuleWithFirstItemBo::getFirstItem)
                .map(AllocRuleItemV2Bo::getAllocRatio)
                .toList();

        // 构建上下文对象，使用默认精度 2（分）
        return new AllocAmountAllocationContext(totalAmount, ratios, bearerIndex, 2);
    }
}
