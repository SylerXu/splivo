package io.splivo.settlement.common.enums;

import java.util.Arrays;
import java.util.stream.Collectors;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 分账入口路由-用户触达入口编码枚举
 * <p>
 * 对应 alloc_entry_route.entry_code 字段
 * </p>
 *
 * @author Cyborg
 * @since 2024-01-01
 */
@Getter
@RequiredArgsConstructor
public enum AllocEntryRouteEntryCodeEnum {

    /**
     * 公众号入口
     */
    MP("MP", "公众号"),

    /**
     * 短信入口
     */
    SMS("SMS", "短信"),

    /**
     * API接口入口
     */
    API("API", "API接口");

    /**
     * 入口编码值（对应数据库字段值）
     */
    private final String code;

    /**
     * 入口名称（用于显示）
     */
    private final String name;

    /**
     * 根据code获取枚举
     *
     * @param code 入口编码
     * @return 枚举实例，如果不存在则返回null
     */
    public static AllocEntryRouteEntryCodeEnum getByCode(String code) {
        if (code == null) {
            return null;
        }
        for (AllocEntryRouteEntryCodeEnum entryCodeEnum : values()) {
            if (entryCodeEnum.getCode().equals(code)) {
                return entryCodeEnum;
            }
        }
        return null;
    }

    /**
     * 根据code获取枚举名称
     *
     * @param code 入口编码
     * @return 枚举名称，如果不存在则返回null
     */
    public static String getNameByCode(String code) {
        AllocEntryRouteEntryCodeEnum entryCodeEnum = getByCode(code);
        return entryCodeEnum != null ? entryCodeEnum.getName() : null;
    }

    /**
     * 校验code是否有效
     *
     * @param code 入口编码
     * @return true-有效，false-无效
     */
    public static boolean isValid(String code) {
        return getByCode(code) != null;
    }

    /**
     * 校验code是否无效
     *
     * @param code 入口编码
     * @return true-无效，false-有效
     */
    public static boolean isInvalid(String code) {
        return !isValid(code);
    }

    /**
     * 获取所有允许的entry_code值列表（逗号分隔）
     *
     * @return 允许的entry_code值列表，如 "MP, SMS, API"
     */
    public static String getAllowedEntryCodes() {
        return Arrays.stream(values())
                .map(AllocEntryRouteEntryCodeEnum::getCode)
                .collect(Collectors.joining(", "));
    }
}
