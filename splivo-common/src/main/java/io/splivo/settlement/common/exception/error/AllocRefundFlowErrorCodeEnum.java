package io.splivo.settlement.common.exception.error;

import io.splivo.settlement.common.exception.ErrorCode;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 分账退款流程错误码枚举
 * <p>
 * 专门管理分账退款流程中的业务异常
 * </p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Getter
@AllArgsConstructor
public enum AllocRefundFlowErrorCodeEnum implements ErrorCode {

    /**
     * 更新分账退款记录失败
     */
    ALLOC_REFUND_UPDATE_FAILED(6001, "更新分账退款记录失败");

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
