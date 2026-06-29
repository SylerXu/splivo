package io.splivo.settlement.common.enums;

import java.util.Arrays;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.apache.commons.lang3.Strings;

/**
 * 支付方式枚举
 *
 * @author Cyborg & Gemini
 * @since 2025/7/23
 */
@Getter
@AllArgsConstructor
public enum PayMethodEnum {

    /**
     * 微信并笔支付 (H5/公众号场景)
     * <p>适用于H5公众号环境,支持多笔订单合并支付</p>
     */
    WECHAT_MERGE_H5("微信并笔", "公众号", "h5", "wx"),

    /**
     * 支付宝并笔支付 (H5/公众号场景)
     * <p>适用于H5公众号环境,支持多笔订单合并支付</p>
     */
    ALI_MERGE_H5("支付宝并笔", "公众号", "h5", "alipay"),

    /**
     * 微信并笔支付 (小程序场景)
     * <p>适用于微信小程序环境,支持多笔订单合并支付</p>
     */
    WECHAT_MERGE_MINI_PROGRAM("微信并笔", "小程序", "applet_wx", "wx"),

    /**
     * 支付宝并笔支付 (小程序场景)
     * <p>适用于支付宝小程序环境,支持多笔订单合并支付</p>
     */
    ALI_MERGE_MINI_PROGRAM("支付宝并笔", "小程序", "applet_ali", "alipay"),

    /**
     * 微信普通支付 (H5/公众号场景)
     * <p>适用于H5公众号环境,单笔订单支付</p>
     */
    WECHAT_PAY_H5("微信", "公众号", "h5", "wx"),

    /**
     * 微信普通支付 (小程序场景)
     * <p>适用于微信小程序环境,单笔订单支付</p>
     */
    WECHAT_PAY_MINI_PROGRAM("微信", "小程序", "applet_wx", "wx"),

    /**
     * 支付宝普通支付 (H5/公众号场景)
     * <p>适用于H5公众号环境,单笔订单支付</p>
     */
    ALI_PAY_H5("支付宝", "公众号", "h5", "alipay"),

    /**
     * 支付宝普通支付 (小程序场景)
     * <p>适用于支付宝小程序环境,单笔订单支付</p>
     */
    ALI_PAY_MINI_PROGRAM("支付宝", "小程序", "applet_ali", "alipay");

    /**
     * 支付方式名称 (用于显示)
     */
    private final String payMethod;

    /**
     * 场景或子支付方式 (用于显示)
     */
    private final String subPayMethod;

    /**
     * 登录类型或客户端类型
     */
    private final String loginType;

    /**
     * 用户代理(User-Agent)中用于识别环境的关键字
     */
    private final String userAgent;

    /**
     * 并笔支付关键字
     * <p>用于识别支付方式是否为并笔(合并)支付</p>
     */
    private static final String MERGE_PAYMENT_KEYWORD = "并笔";

    /**
     * 根据登录类型和用户代理(User-Agent)关键字查找唯一的支付方式枚举。
     *
     * @param loginType 登录类型，例如 "h5" 或 "mini_app"
     * @param userAgent 完整的 User-Agent 字符串
     * @return 匹配到的PayMethodEnum枚举实例，如果找不到则返回null
     */
    @Deprecated(since = "2025-10-22", forRemoval = true)
    public static PayMethodEnum findBy(String loginType, String userAgent) {
        if (loginType == null || userAgent == null) {
            return null;
        }

        return Arrays.stream(PayMethodEnum.values())
                .filter(e -> StrUtil.equalsIgnoreCase(e.getLoginType(), loginType) && StrUtil.equalsIgnoreCase(e.getUserAgent(), userAgent))
                .findFirst().orElse(null);
    }

    /**
     * 根据登录类型、用户代理(User-Agent)关键字和支付类型查找唯一的支付方式枚举。
     * <p>支持区分并笔支付和普通单笔支付</p>
     * <p>注意：小程序场景下userAgent可以为空字符串或null</p>
     *
     * @param loginType 登录类型，例如 "h5"、"applet_wx"、"applet_ali"
     * @param userAgent 完整的 User-Agent 字符串，小程序场景可以为空
     * @param isMerge   是否为并笔支付，true-并笔支付，false-普通单笔支付
     * @return 匹配到的PayMethodEnum枚举实例，如果找不到则返回null
     */
    public static PayMethodEnum findBy(String loginType, String userAgent, boolean isMerge) {
        if (loginType == null) {
            return null;
        }

        return Arrays.stream(PayMethodEnum.values())
                .filter(e -> matchesLoginType(e, loginType))
                .filter(e -> matchesPaymentType(e, isMerge))
                .filter(e -> matchesUserAgent(e, userAgent))
                .findFirst()
                .orElse(null);
    }

    /**
     * 匹配登录类型
     *
     * @param payMethod 支付方式枚举
     * @param loginType 登录类型
     * @return 是否匹配
     */
    private static boolean matchesLoginType(PayMethodEnum payMethod, String loginType) {
        return Strings.CI.equals(payMethod.getLoginType(), loginType);
    }

    /**
     * 匹配支付类型(并笔/单笔)
     *
     * @param payMethod 支付方式枚举
     * @param isMerge   是否为并笔支付
     * @return 是否匹配
     */
    private static boolean matchesPaymentType(PayMethodEnum payMethod, boolean isMerge) {
        boolean isMergePayment = payMethod.getPayMethod().contains(MERGE_PAYMENT_KEYWORD);
        return isMerge == isMergePayment;
    }

    /**
     * 匹配用户代理
     * <p>小程序场景：userAgent为空时，匹配枚举中userAgent也为空的情况</p>
     * <p>H5场景：userAgent不为空时，进行精确匹配</p>
     *
     * @param payMethod 支付方式枚举
     * @param userAgent 用户代理字符串
     * @return 是否匹配
     */
    private static boolean matchesUserAgent(PayMethodEnum payMethod, String userAgent) {
        return Strings.CI.equals(payMethod.getUserAgent(), userAgent);
    }
}