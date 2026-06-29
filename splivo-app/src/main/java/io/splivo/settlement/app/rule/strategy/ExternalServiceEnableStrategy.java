package io.splivo.settlement.app.rule.strategy;

import io.splivo.settlement.common.enums.BizTypeEnum;

/**
 * 外部服务启用策略接口
 * <p>
 * 使用策略模式封装不同业务类型的外部服务调用逻辑，提高代码的可扩展性和可维护性
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/24
 */
public interface ExternalServiceEnableStrategy {

    /**
     * 获取策略支持的业务类型
     *
     * @return 业务类型枚举
     */
    BizTypeEnum getBizType();

    /**
     * 调用外部服务更新启用标志
     *
     * @param bizCode 业务编码
     * @param enableFlag 启用标志：0-禁用，1-启用
     */
    void enableExternalService(String bizCode, Integer enableFlag);
}
