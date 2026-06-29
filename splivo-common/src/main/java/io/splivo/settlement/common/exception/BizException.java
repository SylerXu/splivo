package io.splivo.settlement.common.exception;

import lombok.Getter;

/**
 * 业务异常类
 * <p>
 * 用于表示业务逻辑处理过程中的异常情况。
 * 包含错误码和错误消息，便于统一异常处理和错误定位。
 * </p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Getter
public class BizException extends RuntimeException {

    private int code = CommonCode.FAIL_CODE;

    /**
     * 构造业务异常
     *
     * @param code    错误码
     * @param message 错误消息
     */
    public BizException(int code, String message) {
        super(message);
        this.code = code;
    }

    /**
     * 构造业务异常（使用ErrorCode）
     *
     * @param errorCode 错误码枚举
     */
    public BizException(ErrorCode errorCode) {
        super(errorCode.getErrorMsg());
        this.code = errorCode.getErrorCode();
    }

    /**
     * 构造业务异常（使用默认错误码）
     *
     * @param message 错误消息
     */
    public BizException(String message) {
        super(message);
    }

    /**
     * 无参构造
     */
    public BizException() {
    }
}
