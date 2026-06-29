package io.splivo.settlement.common.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 分账支付类型枚举
 * <p>
 * 用于标识不同的分账支付类型
 * </p>
 *
 * @author Cyborg
 * @since 2025/10/21 14:05
 */
@Getter
@RequiredArgsConstructor
public enum AllocPayTypeEnum {

    /**
     * 单笔充值支付
     */
    SINGLE_RECHARGE_PAY(1, "单笔充值支付", "单笔充值支付分账"),

    /**
     * 批量充值支付
     */
    MULTI_RECHARGE_PAY(2, "批量充值支付", "批量充值支付分账");

    /**
     * 枚举编码
     */
    private final int code;

    /**
     * 枚举名称
     */
    private final String name;

    /**
     * 枚举描述
     */
    private final String desc;

    /**
     * 根据code获取枚举
     *
     * @param code 枚举编码
     * @return 枚举实例，如果不存在则返回null
     */
    public static AllocPayTypeEnum getByCode(int code) {
        for (AllocPayTypeEnum typeEnum : values()) {
            if (typeEnum.getCode() == code) {
                return typeEnum;
            }
        }
        return null;
    }

    /**
     * 根据code获取枚举名称
     *
     * @param code 枚举编码
     * @return 枚举名称，如果不存在则返回null
     */
    public static String getNameByCode(int code) {
        AllocPayTypeEnum typeEnum = getByCode(code);
        return typeEnum != null ? typeEnum.getName() : null;
    }

    /**
     * 校验code是否有效
     *
     * @param code 枚举编码
     * @return true-有效，false-无效
     */
    public static boolean isValid(int code) {
        return getByCode(code) != null;
    }
}
