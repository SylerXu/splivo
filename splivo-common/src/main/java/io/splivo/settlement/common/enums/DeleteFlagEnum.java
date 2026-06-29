package io.splivo.settlement.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 删除状态枚举
 *
 * @author Cyborg
 * @since 2025/7/18 16:22
 */
@Getter
@AllArgsConstructor
public enum DeleteFlagEnum {

    /**
     * 未删除状态
     */
    NOT_DELETED(0, "未删除", "数据未被删除"),

    /**
     * 已删除状态
     */
    DELETED(1, "已删除", "数据已被删除");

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
    public static DeleteFlagEnum getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (DeleteFlagEnum deleteFlag : values()) {
            if (deleteFlag.getCode().equals(code)) {
                return deleteFlag;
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

