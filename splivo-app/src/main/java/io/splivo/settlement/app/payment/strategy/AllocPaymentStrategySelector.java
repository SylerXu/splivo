package io.splivo.settlement.app.payment.strategy;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

import com.google.common.base.Strings;
import io.splivo.settlement.common.enums.AllocPayTypeEnum;
import io.splivo.settlement.common.exception.IllegalArgsException;
import io.splivo.settlement.common.util.StreamUtils;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Component;

/**
 * 分账支付策略工厂
 * <p>
 * 负责管理和获取不同支付类型的策略实例
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/14 12:55
 */
@Slf4j
@Component
public class AllocPaymentStrategySelector {

    private final Map<AllocPayTypeEnum, AllocPaymentStrategy> strategyMap;

    /**
     * 构造函数，通过Spring自动注入所有策略实现
     *
     * @param strategies 所有策略实现列表
     */
    public AllocPaymentStrategySelector(List<AllocPaymentStrategy> strategies) {
        this.strategyMap = StreamUtils.toImmutableMap(strategies, AllocPaymentStrategy::getPaymentStrategy, Function.identity());
    }

    /**
     * 根据支付类型获取对应的策略实例
     *
     * @param payType 支付类型枚举
     * @return 支付策略实例
     * @throws IllegalArgumentException 当找不到对应的策略时抛出
     */
    public AllocPaymentStrategy select(AllocPayTypeEnum payType) {
        AllocPaymentStrategy strategy = strategyMap.get(payType);
        if (Objects.isNull(strategy)) {
            log.error("未找到支付类型对应的策略: {}", payType);
            throw new IllegalArgsException(Strings.lenientFormat("非法支付策略: %s", payType));
        }
        return strategy;
    }
}