package io.splivo.settlement.common.util;

import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.error.CommonErrorCodeEnum;
import lombok.extern.slf4j.Slf4j;

/**
 * 消息验证工具类
 *
 * <p>静态桥接工具类，提供静态方法，内部委托给 Spring Bean 处理</p>
 *
 * <p>设计特点：</p>
 * <ul>
 *   <li>使用静态方法，保持调用便捷性</li>
 *   <li>通过委托模式调用 Spring Bean，享受依赖注入、AOP 等功能</li>
 *   <li>统一的验证逻辑和错误处理</li>
 *   <li>符合 Spring 设计哲学，便于测试和扩展</li>
 * </ul>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Slf4j
public final class JakartaValidationUtils {

    /**
     * 委托实例，由 Spring 在初始化时注入
     */
    private static ValidationDelegateInterface delegate;

    private JakartaValidationUtils() {
        // 私有构造函数，防止实例化
        throw new BizException(CommonErrorCodeEnum.UTILITY_CLASS_CANNOT_BE_INSTANTIATED);
    }

    /**
     * 设置委托实例（由 Spring 注册器调用）
     *
     * @param delegate 委托实例
     */
    public static void setDelegate(ValidationDelegateInterface delegate) {
        JakartaValidationUtils.delegate = delegate;
        log.debug("消息验证工具类委托实例已设置");
    }

    /**
     * 确保委托已初始化
     *
     * @throws BizException 当委托未初始化时抛出异常
     */
    private static void ensureDelegateInitialized() {
        if (delegate == null) {
            throw new BizException(CommonErrorCodeEnum.VALIDATOR_NOT_INITIALIZED);
        }
    }

    /**
     * 验证消息对象
     *
     * @param message 消息对象
     * @param <T>     消息类型
     * @return 验证通过返回 true，验证失败返回 false 并记录错误日志
     */
    public static <T> boolean validate(T message) {
        ensureDelegateInitialized();
        return delegate.validate(message);
    }

    /**
     * 判断消息对象是否验证失败（无效）
     *
     * @param message 消息对象
     * @param <T>     消息类型
     * @return 验证失败返回 true，验证通过返回 false
     */
    public static <T> boolean isInvalid(T message) {
        return !validate(message);
    }


    /**
     * 验证委托接口
     * <p>
     * 该接口定义了消息验证的标准方法，用于在 common 模块中定义工具类的委托接口。
     * 具体实现由 config 模块提供。
     * </p>
     *
     * @author Splivo Team
     * @since 2.2.0
     */
    @FunctionalInterface
    public interface ValidationDelegateInterface {

        /**
         * 验证消息对象
         *
         * @param message 消息对象
         * @param <T>     消息类型
         * @return 验证通过返回 true，验证失败返回 false 并记录错误日志
         */
        <T> boolean validate(T message);
    }
}
