package io.splivo.settlement.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 启用状态枚举
 *
 * @author Cyborg
 * @since 2024-01-01
 */
@Getter
@AllArgsConstructor
public enum EnableFlagEnum {

    /**
     * 禁用状态
     */
    DISABLED(0, "禁用", "规则处于禁用状态"),

    /**
     * 启用状态
     */
    ENABLED(1, "启用", "规则处于启用状态");

    /**
     * 状态编码
     */
    private final Integer code;

    /**
     * 状态名称
     */
    private final String name;

    /**
     * 状态描述
     */
    private final String description;

    /**
     * 根据编码获取枚举
     *
     * @param code 编码
     * @return 枚举值
     */
    public static EnableFlagEnum getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (EnableFlagEnum enableFlag : values()) {
            if (enableFlag.getCode().equals(code)) {
                return enableFlag;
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
} 