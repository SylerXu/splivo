package io.splivo.settlement.common.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * @author Cyborg
 * @since 2025-07-20
 */
@Getter
@RequiredArgsConstructor
public enum AllocOrderStatusEnum {

    /**
     * 处理中状态
     * 代码: 1
     * 状态码: 0
     * 描述: 订单正在处理中
     */
    PROCESSING(1, 0, "处理中"),

    /**
     * 待分账状态
     * 代码: 2
     * 状态码: 1
     * 描述: 订单等待分账
     */
    PENDING(2, 1, "待分账"),

    /**
     * 已分账状态
     * 代码: 3
     * 状态码: 2
     * 描述: 订单已分账
     */
    COMPLETED(3, 2, "已分账");

    // 枚举元素的代码，用于标识状态
    private final int code;

    // 枚举元素的状态码，用于进一步细化状态
    private final int statusCode;

    // 枚举元素的值，用于描述状态
    private final String value;
}
