package io.splivo.settlement.common.exception;

import io.splivo.settlement.common.exception.error.CommonErrorCodeEnum;

/**
 * 非法参数异常
 * <p>
 * 用于表示参数校验失败的情况。
 * </p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
public class IllegalArgsException extends BizException {

    /**
     * 构造非法参数异常
     *
     * @param message 错误消息
     */
    public IllegalArgsException(String message) {
        super(CommonErrorCodeEnum.PARAM_ERROR.getErrorCode(), message);
    }
}
