package io.splivo.settlement.common.exception.error;

import io.splivo.settlement.common.exception.ErrorCode;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 分账退款错误码枚举
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Getter
@AllArgsConstructor
public enum AllocRefundErrorCodeEnum implements ErrorCode {

    /**
     * 分账明细不存在或状态不允许退款
     */
    ALLOC_ORDER_ITEM_NOT_FOUND_OR_INVALID_STATUS(6001, "分账明细不存在或状态不允许退款"),

    /**
     * 可退款金额不足
     */
    INSUFFICIENT_REFUNDABLE_AMOUNT(6002, "可退款金额不足"),

    /**
     * 申请退款金额超过可退款金额
     */
    REFUND_AMOUNT_EXCEEDS_AVAILABLE(6003, "申请退款金额超过可退款金额"),

    /**
     * 分账订单不存在
     */
    ALLOC_ORDER_NOT_FOUND(6004, "分账订单不存在"),

    /**
     * Bill系统退款接口调用失败
     */
    BILL_REFUND_API_FAILED(6005, "Bill系统退款接口调用失败");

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
