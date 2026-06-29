package io.splivo.settlement.domain.alloc.strategy;

import java.util.List;

import io.splivo.settlement.domain.alloc.context.CreateAllocOrderContext;
import io.splivo.settlement.domain.alloc.strategy.impl.SingleThreadBuildStrategy;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AllocOrderItemBuildStrategySelector {

    /**
     * 所有注册的构建策略实现列表
     * <p>
     * Spring 会自动注入所有标注了 @Component 的 AllocOrderItemBuildStrategy 实现类
     * </p>
     */
    private final List<AllocOrderItemBuildStrategy> strategies;

    /**
     * 单线程构建策略（兜底策略）
     * <p>
     * 当没有其他策略匹配时，使用此策略作为兜底。
     * 这是性能优化策略，兜底策略能保证功能正常，只是可能慢一点。
     * </p>
     */
    private final SingleThreadBuildStrategy fallbackStrategy;

    /**
     * 选择匹配的策略
     * <p>
     * 遍历所有策略实现，找到第一个 match() 返回 true 的策略。
     * 如果没有任何策略匹配，使用单线程策略作为兜底策略。
     * </p>
     * <p>
     * <b>兜底机制说明：</b>
     * 这是性能优化策略，不是功能必需策略。如果找不到匹配的策略，
     * 使用单线程策略作为兜底，能保证功能正常，只是可能执行速度较慢。
     * </p>
     *
     * @param command 创建分账订单命令，用于策略匹配判断
     * @return 匹配的策略实现，如果没有匹配的则返回单线程策略
     */
    public AllocOrderItemBuildStrategy select(CreateAllocOrderContext command) {
        return strategies.stream()
                .filter(s -> s.match(command))
                .findFirst()
                .orElse(fallbackStrategy);
    }
}