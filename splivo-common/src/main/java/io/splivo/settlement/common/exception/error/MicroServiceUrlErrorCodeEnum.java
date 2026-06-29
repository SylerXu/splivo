package io.splivo.settlement.common.exception.error;

import io.splivo.settlement.common.exception.ErrorCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 微服务URL错误码枚举
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Getter
@RequiredArgsConstructor
public enum MicroServiceUrlErrorCodeEnum implements ErrorCode {

    /**
     * 域名未配置
     */
    DOMAIN_NOT_CONFIGURED(10601, "微服务域名未配置"),

    /**
     * API路径为空
     */
    API_PATH_IS_EMPTY(10602, "API路径不能为空");

    private final int code;

    private final String message;

    @Override
    public int getErrorCode() {
        return code;
    }

    @Override
    public String getErrorMsg() {
        return message;
    }
}
