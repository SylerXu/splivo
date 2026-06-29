package io.splivo.settlement.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 分账退款状态枚举
 * <p>定义分账退款流程中的各种状态</p>
 *
 * @author Cyborg
 * @since 2025/10/28 14:21
 */
@Getter
@AllArgsConstructor
public enum AllocRefundStatusEnum {

    /**
     * 待处理
     */
    PENDING(1, 1, "待处理"),

    /**
     * 处理中
     */
    PROCESSING(2, 2, "退款中"),

    /**
     * 退款成功
     */
    SUCCESS(3, 3, "退款成功"),

    /**
     * 已关闭
     */
    CLOSED(4, 4, "已关闭"),

    /**
     * 退款失败
     */
    FAILED(5, 5, "退款失败");

    private final int code;

    private final int statusCode;

    private final String statusName;

    /**
     * 根据状态名称获取枚举
     *
     * @param statusName 状态名称
     * @return 对应的枚举值，未找到时返回null
     */
    public static AllocRefundStatusEnum getByStatusName(String statusName) {
        if (statusName == null) {
            return null;
        }
        for (AllocRefundStatusEnum status : values()) {
            if (status.getStatusName().equals(statusName)) {
                return status;
            }
        }
        return null;
    }
}
