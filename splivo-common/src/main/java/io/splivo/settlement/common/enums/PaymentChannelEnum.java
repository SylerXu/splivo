package io.splivo.settlement.common.enums;

import java.util.Arrays;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 支付渠道枚举
 *
 * <p>定义不同支付渠道的配置信息,包括支付方式、渠道信息和环境识别参数。</p>
 *
 * @author Cyborg
 * @since 2025/10/20 20:00
 */
@Getter
@AllArgsConstructor
public enum PaymentChannelEnum {

    /**
     * 微信官方-微信并笔支付-H5场景
     * <p>使用微信官方渠道,支持多笔订单合并支付,适用于H5公众号环境</p>
     */
    WX_WECHAT_COMBINE_PAY_H5("微信并笔", "公众号", "h5", "wx", "微信", ""),

    /**
     * 微信官方-微信并笔支付-小程序场景
     * <p>使用微信官方渠道,支持多笔订单合并支付,适用于微信小程序环境</p>
     */
    WX_WECHAT_COMBINE_PAY_MINI_PROGRAM("微信并笔", "小程序", "applet_wx", "", "微信", ""),

    /**
     * 支付宝官方-支付宝并笔支付-H5场景
     * <p>使用支付宝官方渠道,支持多笔订单合并支付,适用于H5公众号环境</p>
     */
    ALI_ALI_COMBINE_PAY_H5("支付宝并笔", "公众号", "h5", "alipay", "支付宝", ""),

    /**
     * 支付宝官方-支付宝并笔支付-小程序场景
     * <p>使用支付宝官方渠道,支持多笔订单合并支付,适用于支付宝小程序环境</p>
     */
    ALI_ALI_COMBINE_PAY_MINI_PROGRAM("支付宝并笔", "小程序", "applet_ali", "", "支付宝", ""),

    /**
     * 工商银行-微信并笔支付-H5场景
     * <p>使用工商银行代理渠道,通过微信支付实现多笔订单合并支付,适用于H5公众号环境</p>
     */
    ICBC_WECHAT_COMBINE_PAY_H5("微信并笔", "公众号", "h5", "wx", "工商银行", ""),

    /**
     * 工商银行-微信并笔支付-小程序场景
     * <p>使用工商银行代理渠道,通过微信支付实现多笔订单合并支付,适用于微信小程序环境</p>
     */
    ICBC_WECHAT_COMBINE_PAY_MINI_PROGRAM("微信并笔", "小程序", "applet_wx", "", "工商银行", ""),

    /**
     * 工商银行-支付宝并笔支付-H5场景
     * <p>使用工商银行代理渠道,通过支付宝支付实现多笔订单合并支付,适用于H5公众号环境</p>
     */
    ICBC_ALI_COMBINE_PAY_H5("支付宝并笔", "公众号", "h5", "alipay", "工商银行", ""),

    /**
     * 工商银行-支付宝并笔支付-小程序场景
     * <p>使用工商银行代理渠道,通过支付宝支付实现多笔订单合并支付,适用于支付宝小程序环境</p>
     */
    ICBC_ALI_COMBINE_PAY_MINI_PROGRAM("支付宝并笔", "小程序", "applet_ali", "", "工商银行", ""),

    /**
     * 微信官方-微信普通支付-H5场景
     * <p>使用微信官方渠道,单笔订单支付,适用于H5公众号环境</p>
     */
    WX_WECHAT_PAY_H5("微信", "公众号", "h5", "wx", "微信", ""),

    /**
     * 微信官方-微信普通支付-小程序场景
     * <p>使用微信官方渠道,单笔订单支付,适用于微信小程序环境</p>
     */
    WX_WECHAT_PAY_MINI_PROGRAM("微信", "小程序", "applet_wx", "", "微信", ""),

    /**
     * 支付宝官方-支付宝普通支付-H5场景
     * <p>使用支付宝官方渠道,单笔订单支付,适用于H5公众号环境</p>
     */
    ALI_ALI_PAY_H5("支付宝", "公众号", "h5", "alipay", "支付宝", ""),

    /**
     * 支付宝官方-支付宝普通支付-小程序场景
     * <p>使用支付宝官方渠道,单笔订单支付,适用于支付宝小程序环境</p>
     */
    ALI_ALI_PAY_MINI_PROGRAM("支付宝", "小程序", "applet_ali", "", "支付宝", ""),

    ;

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
     * 渠道机构名称
     * 标识资金或交易来源的渠道或机构的名称
     */
    private final String channelOrgName;

    /**
     * 渠道名称
     * 标识资金或交易来源的渠道名称
     */
    private final String channelName;

    /**
     * 判断系统是否支持指定的渠道机构
     *
     * <p>通过遍历所有支付渠道枚举,检查是否存在包含指定机构名称关键字的渠道</p>
     *
     * <p>使用场景：</p>
     * <ul>
     *   <li>判断系统是否支持某个渠道机构(如工商银行、微信、支付宝等)</li>
     *   <li>验证渠道机构配置的完整性</li>
     *   <li>动态渠道机构能力检查</li>
     * </ul>
     *
     * <p>使用示例：</p>
     * <pre>
     * boolean supportICBC = PaymentChannelEnum.containsChannelOrgName("工商银行");  // true
     * boolean supportWechat = PaymentChannelEnum.containsChannelOrgName("微信");   // true
     * boolean supportAlipay = PaymentChannelEnum.containsChannelOrgName("支付宝"); // true
     * boolean supportCMB = PaymentChannelEnum.containsChannelOrgName("招商银行");  // false
     * </pre>
     *
     * @param channelOrgNameKeyword 渠道机构名称关键字,支持部分匹配
     * @return 如果系统支持该渠道机构返回true,否则返回false;如果keyword为空则返回false
     */
    public static boolean containsChannelOrgName(String channelOrgNameKeyword) {
        if (channelOrgNameKeyword == null || channelOrgNameKeyword.isEmpty()) {
            return false;
        }

        return Arrays.stream(PaymentChannelEnum.values())
                .anyMatch(channel -> channel.getChannelOrgName() != null
                        && channel.getChannelOrgName().contains(channelOrgNameKeyword));
    }
}
