package io.splivo.settlement.common.enums;

import lombok.Getter;

/**
 * 收单渠道机构枚举
 *
 * @author Cyborg
 * @since 2025/10/20 16:46
 */
@Getter
public enum AcquiredChannelOrgEnum {

    /**
     * 微信支付
     */
    WECHAT(1, "WeChat", "微信"),

    /**
     * 支付宝
     */
    ALIPAY(2, "Alipay", "支付宝"),

    /**
     * 工商银行
     */
    ICBC(3, "ICBC", "工商银行");

    /**
     * 渠道编码
     */
    private final Integer code;

    /**
     * 英文名称
     */
    private final String englishName;

    /**
     * 中文名称
     */
    private final String chineseName;

    /**
     * 构造函数
     *
     * @param code         渠道编码
     * @param englishName  英文名称
     * @param chineseName  中文名称
     */
    AcquiredChannelOrgEnum(Integer code, String englishName, String chineseName) {
        this.code = code;
        this.englishName = englishName;
        this.chineseName = chineseName;
    }

    /**
     * 根据编码获取枚举
     *
     * @param code 渠道编码
     * @return 对应的枚举值，如果不存在则返回null
     */
    public static AcquiredChannelOrgEnum getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (AcquiredChannelOrgEnum channelOrg : values()) {
            if (channelOrg.getCode().equals(code)) {
                return channelOrg;
            }
        }
        return null;
    }

    /**
     * 根据英文名称获取枚举
     *
     * @param englishName 英文名称
     * @return 对应的枚举值，如果不存在则返回null
     */
    public static AcquiredChannelOrgEnum getByEnglishName(String englishName) {
        if (englishName == null) {
            return null;
        }
        for (AcquiredChannelOrgEnum channelOrg : values()) {
            if (channelOrg.getEnglishName().equals(englishName)) {
                return channelOrg;
            }
        }
        return null;
    }

    /**
     * 根据中文名称获取枚举
     *
     * @param chineseName 中文名称
     * @return 对应的枚举值，如果不存在则返回null
     */
    public static AcquiredChannelOrgEnum getByChineseName(String chineseName) {
        if (chineseName == null) {
            return null;
        }
        for (AcquiredChannelOrgEnum channelOrg : values()) {
            if (channelOrg.getChineseName().equals(chineseName)) {
                return channelOrg;
            }
        }
        return null;
    }
}
