package io.splivo.settlement.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 分账类型枚举
 *
 * @author Cyborg
 * @since 2024-01-01
 */
@Getter
@AllArgsConstructor
public enum AllocTypeEnum {

    /**
     * 线上分账
     */
    ONLINE(1, "分账公司收款", "通过线上渠道进行的分账处理"),

    /**
     * 线下分账
     */
    OFFLINE(2, "平台代收款", "通过线下渠道进行的分账处理");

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
    public static AllocTypeEnum getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (AllocTypeEnum allocType : values()) {
            if (allocType.getCode().equals(code)) {
                return allocType;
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
        var allocTypeEnum = getByCode(code);
        return allocTypeEnum != null ? allocTypeEnum.getName() : null;
    }
} 