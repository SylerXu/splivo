package io.splivo.settlement.app.rule.strategy.impl;

import io.splivo.settlement.app.rule.strategy.ExternalServiceEnableStrategy;
import io.splivo.settlement.common.enums.BizTypeEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Component;

/**
 * 包月业务外部服务启用策略
 * <p>
 * 负责调用包月服务更新启用标志
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/24
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class MonthlyPackageEnableStrategy implements ExternalServiceEnableStrategy {


    @Override
    public BizTypeEnum getBizType() {
        return BizTypeEnum.MONTHLY_PACKAGE;
    }

    @Override
    public void enableExternalService(String bizCode, Integer enableFlag) {

    }
}
