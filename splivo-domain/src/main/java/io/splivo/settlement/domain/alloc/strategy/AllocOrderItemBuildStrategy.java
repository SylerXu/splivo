package io.splivo.settlement.domain.alloc.strategy;

import java.time.LocalDateTime;
import java.util.List;

import io.splivo.settlement.domain.alloc.context.CreateAllocOrderContext;
import io.splivo.settlement.domain.alloc.value.AllocOrderItem;
import io.splivo.settlement.domain.alloc.value.AllocRuleLookup;

public interface AllocOrderItemBuildStrategy {

    /**
     * 判断当前策略是否适用于该命令
     * <p>
     * 选择器会遍历所有策略实现，找到第一个 match() 返回 true 的策略。
     * 因此策略的匹配条件应该是互斥的，确保每个命令只匹配一个策略。
     * </p>
     *
     * @param command 创建分账订单命令，包含源订单项列表等信息
     * @return true-适用，false-不适用
     */
    boolean match(CreateAllocOrderContext command);

    /**
     * 执行构建，将源订单项拆分为分账订单明细
     *
     * @param command     创建分账订单命令
     * @param ruleLookup  分账规则查找表（按多个维度预建索引）
     * @param currentTime 当前时间，用于设置明细记录的创建时间
     * @return 拆分后的分账订单明细列表
     */
    List<AllocOrderItem> build(
            CreateAllocOrderContext command,
            AllocRuleLookup ruleLookup,
            LocalDateTime currentTime
    );
}