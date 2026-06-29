package io.splivo.settlement.app.rule.strategy;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import io.splivo.settlement.common.enums.BizTypeEnum;
import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.error.AllocRuleErrorCodeEnum;

import org.springframework.stereotype.Component;

/**
 * 外部服务启用策略工厂
 * <p>
 * 负责管理和获取不同业务类型的策略实例
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/24
 */
@Component
public class ExternalServiceEnableStrategySelector {

    private final Map<BizTypeEnum, ExternalServiceEnableStrategy> strategyMap;

    /**
     * 构造函数，通过Spring自动注入所有策略实现
     *
     * @param strategies 所有策略实现列表
     */
    public ExternalServiceEnableStrategySelector(List<ExternalServiceEnableStrategy> strategies) {
        this.strategyMap = strategies.stream()
                .collect(Collectors.toUnmodifiableMap(ExternalServiceEnableStrategy::getBizType, Function.identity()));
    }

    /**
     * 根据业务类型获取对应的策略实例
     *
     * @param bizType 业务类型枚举
     * @return 外部服务启用策略实例
     * @throws BizException 当找不到对应的策略时抛出
     */
    public ExternalServiceEnableStrategy getStrategy(Integer bizType) {
        // 使用业务枚举进行类型匹配，避免魔法值
        var bizTypeEnum = BizTypeEnum.getByCode(bizType);
        if (bizTypeEnum == null) {
            throw new BizException(AllocRuleErrorCodeEnum.UNSUPPORTED_BIZ_TYPE);
        }

        ExternalServiceEnableStrategy strategy = strategyMap.get(bizTypeEnum);
        if (strategy == null) {
            throw new BizException(AllocRuleErrorCodeEnum.UNSUPPORTED_BIZ_TYPE);
        }
        return strategy;
    }
}
