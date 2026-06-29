package io.splivo.settlement.app.rule.client;

import io.splivo.settlement.common.exception.BizException;

/**
 * @author Cyborg
 * @since 2026/1/24 13:18
 */
public interface RecoverIntegrationClient {

    /**
     * 启用/禁用追缴库分账配置
     * 适用于BizTypeEnum.JOINT_COLLECTION（联合追缴）的场景
     *
     * @param bizCode 业务编码（追缴库ID）
     * @param enableFlag 启用标志（0-禁用，1-启用）
     * @throws BizException 当服务调用失败时抛出
     */
    void enableRecoverLibraryAlloc(String bizCode, Integer enableFlag);
}
