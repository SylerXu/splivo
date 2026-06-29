package io.splivo.settlement.app.payment.context;

import lombok.Getter;

/**
 * 支付上下文（Application层输入）
 * <p>
 * 封装支付相关的上下文信息，从Request转换而来
 * </p>
 *
 * @author Cyborg
 * @since 2025/11/14
 */
@Getter
public final class PaymentContext {

    /**
     * 登录类型
     * <p>
     * 用于识别用户登录方式，例如：applet_wx（微信小程序）、applet_ali（支付宝小程序）、h5（H5页面）
     * </p>
     */
    private final String loginType;

    /**
     * User-Agent
     * <p>
     * 用户代理字符串，小程序场景可以为空，H5场景用于识别浏览器类型
     * </p>
     */
    private final String userAgent;

    /**
     * 用户代码
     * <p>
     * 用于唯一标识系统中的一个用户
     * </p>
     */
    private final String userCode;

    /**
     * 账户代码
     * <p>
     * 用于标识一个账户，可能与用户代码不同，因为一个用户可以有多个账户
     * </p>
     */
    private final String accountCode;

    /**
     * 用户开放ID
     * <p>
     * 用户在特定应用下的唯一标识，例如微信的OpenID
     * </p>
     */
    private final String openId;

    /**
     * 车牌号
     * <p>
     * 记录车辆的车牌号码，用于车辆识别和管理
     * </p>
     */
    private final String plateNumber;

    public PaymentContext(String loginType, String userAgent, String userCode,
            String accountCode, String openId, String plateNumber) {
        this.loginType = loginType;
        this.userAgent = userAgent;
        this.userCode = userCode;
        this.accountCode = accountCode;
        this.openId = openId;
        this.plateNumber = plateNumber;
    }
}

