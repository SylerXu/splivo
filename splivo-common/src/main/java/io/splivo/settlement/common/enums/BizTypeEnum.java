package io.splivo.settlement.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 业务场景类型枚举
 *
 * @author Cyborg
 * @since 2024-01-01
 */
@Getter
@AllArgsConstructor
public enum BizTypeEnum {

    /**
     * 联合追缴
     */
    JOINT_COLLECTION(1, "联合追缴", "联合多方进行费用追缴"),

    /**
     * 包月服务
     */
    MONTHLY_PACKAGE(2, "包月", "按月收费的包月服务");

    /**
     * 类型编码
     */
    private final Integer code;

    /**
     * 类型名称
     */
    private final String name;

    /**
     * 类型描述
     */
    private final String description;

    /**
     * 根据编码获取枚举
     *
     * @param code 编码
     * @return 枚举值
     */
    public static BizTypeEnum getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (BizTypeEnum bizType : values()) {
            if (bizType.getCode().equals(code)) {
                return bizType;
            }
        }
        return null;
    }

    /**
     * 校验编码是否有效
     *
     * @param code 编码
     * @return 是否有效
     */
    public static boolean isValidCode(Integer code) {
        return getByCode(code) != null;
    }

    /**
     * 根据编码获取枚举名称
     *
     * @param code 编码
     * @return 枚举名称，如果不存在则返回null
     */
    public static String getNameByCode(Integer code) {
        if (code == null) {
            return null;
        }
        var bizTypeEnum = getByCode(code);
        return bizTypeEnum != null ? bizTypeEnum.getName() : null;
    }
} 