package io.splivo.settlement.common.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 分账订单项状态枚举
 *
 * @author Cyborg
 * @since 2025-01-19
 */
@Getter
@RequiredArgsConstructor
public enum AllocOrderItemStatusEnum {

    /**
     * 待支付状态
     * 代码: 0
     * 状态码: 0
     * 描述: 订单项等待支付
     */
    PENDING_PAYMENT(0, 0, "待支付"),

    /**
     * 已支付状态
     * 代码: 1
     * 状态码: 1
     * 描述: 订单项已支付
     */
    PAID(1, 1, "已支付");

    // 枚举元素的代码，用于标识状态
    private final int code;

    // 枚举元素的状态码，用于进一步细化状态
    private final int statusCode;

    // 枚举元素的值，用于描述状态
    private final String value;
} 