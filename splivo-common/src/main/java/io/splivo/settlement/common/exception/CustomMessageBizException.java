package io.splivo.settlement.common.exception;

import com.google.common.base.Strings;

/**
 * 自定义业务异常（不可枚举业务场景）
 * <p>
 * 约定：
 * </p>
 * <ul>
 *   <li>固定使用 CommonCode.FAIL_CODE</li>
 *   <li>message 必须由调用方明确给出</li>
 *   <li>不允许无 message 构造</li>
 * </ul>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
public class CustomMessageBizException extends BizException {

    /**
     * 构造自定义业务异常
     *
     * @param message 错误消息
     */
    public CustomMessageBizException(String message) {
        super(CommonCode.FAIL_CODE, message);
    }

    /**
     * 构造自定义业务异常（支持格式化参数）
     *
     * @param message 错误消息模板
     * @param args    格式化参数
     */
    public CustomMessageBizException(String message, Object... args) {
        super(CommonCode.FAIL_CODE, Strings.lenientFormat(message, args));
    }
}
