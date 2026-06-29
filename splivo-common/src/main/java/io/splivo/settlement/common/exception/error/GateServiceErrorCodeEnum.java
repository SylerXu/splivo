package io.splivo.settlement.common.exception.error;

import io.splivo.settlement.common.exception.ErrorCode;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Gate服务错误码枚举
 * <p>
 * 专门管理Gate微服务集成中的业务异常
 * </p>
 *
 * <p>错误码范围：7000-7999</p>
 * <p>只定义当前实际使用的错误码，未来需要时再扩展</p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Getter
@AllArgsConstructor
public enum GateServiceErrorCodeEnum implements ErrorCode {

    /**
     * Gate服务调用失败
     */
    GATE_SERVICE_CALL_FAILED(7100, "Gate服务调用失败"),

    /**
     * Gate服务返回数据为空
     */
    GATE_SERVICE_EMPTY_RESPONSE(7200, "Gate服务返回数据为空"),

    /**
     * 支付方式未找到
     */
    GATE_PAY_METHOD_NOT_FOUND(7300, "指定的支付方式未找到");

    /**
     * 错误码
     */
    private final int code;

    /**
     * 错误信息
     */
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
