package io.splivo.settlement.infrastructure.util;

import com.aliyun.openservices.ons.api.SendResult;
import io.splivo.settlement.common.enums.AliRocketMQTag;
import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.error.CommonErrorCodeEnum;
import io.splivo.settlement.common.exception.error.RocketMQErrorCodeEnum;
import lombok.extern.slf4j.Slf4j;

/**
 * 阿里云RocketMQ消息发送工具类
 *
 * <p>静态桥接工具类，提供静态方法，内部委托给Spring Bean处理</p>
 *
 * <p>设计特点：</p>
 * <ul>
 *   <li>使用静态方法，保持调用便捷性</li>
 *   <li>通过委托模式调用Spring Bean，享受依赖注入、AOP等功能</li>
 *   <li>Topic与Tag解耦，Topic从配置文件动态获取</li>
 *   <li>统一的异常处理和错误码管理</li>
 *   <li>符合Spring设计哲学，便于测试和扩展</li>
 * </ul>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Slf4j
public final class AliRocketMQUtils {

    /**
     * 委托实例，由Spring在初始化时注入
     */
    private static AliRocketMQDelegateInterface delegate;

    private AliRocketMQUtils() {
        // 私有构造函数，防止实例化
        throw new BizException(CommonErrorCodeEnum.UTILITY_CLASS_CANNOT_BE_INSTANTIATED);
    }

    /**
     * 设置委托实例（由Spring注册器调用）
     *
     * @param delegate 委托实例
     */
    public static void setDelegate(AliRocketMQDelegateInterface delegate) {
        AliRocketMQUtils.delegate = delegate;
        log.debug("RocketMQ工具类委托实例已设置");
    }

    /**
     * 确保委托已初始化
     *
     * @throws BizException 当委托未初始化时抛出异常
     */
    private static void ensureDelegateInitialized() {
        if (delegate == null) {
            throw new BizException(RocketMQErrorCodeEnum.PRODUCER_NOT_INITIALIZED);
        }
    }

    /**
     * 发送普通消息
     *
     * @param tag         消息标签枚举
     * @param messageBody 消息内容
     * @param key         消息键（可选，用于消息追踪）
     * @return 发送结果
     * @throws BizException 当消息发送失败时抛出业务异常
     */
    public static SendResult sendMessage(AliRocketMQTag tag, String messageBody, String key) {
        ensureDelegateInitialized();
        return delegate.sendMessage(tag, messageBody, key);
    }

    /**
     * 发送普通消息（无Key）
     *
     * @param tag         消息标签枚举
     * @param messageBody 消息内容
     * @return 发送结果
     * @throws BizException 当消息发送失败时抛出业务异常
     */
    public static SendResult sendMessage(AliRocketMQTag tag, String messageBody) {
        ensureDelegateInitialized();
        return delegate.sendMessage(tag, messageBody);
    }

    /**
     * 发送对象消息（自动转JSON）
     *
     * @param tag         消息标签枚举
     * @param messageObj  消息对象
     * @param key         消息键（可选）
     * @return 发送结果
     * @throws BizException 当消息发送失败时抛出业务异常
     */
    public static SendResult sendObjectMessage(AliRocketMQTag tag, Object messageObj, String key) {
        ensureDelegateInitialized();
        return delegate.sendObjectMessage(tag, messageObj, key);
    }

    /**
     * 发送对象消息（自动转JSON，无Key）
     *
     * @param tag         消息标签枚举
     * @param messageObj  消息对象
     * @return 发送结果
     * @throws BizException 当消息发送失败时抛出业务异常
     */
    public static SendResult sendObjectMessage(AliRocketMQTag tag, Object messageObj) {
        ensureDelegateInitialized();
        return delegate.sendObjectMessage(tag, messageObj);
    }

    /**
     * 发送延时消息
     *
     * @param tag            消息标签枚举
     * @param messageBody    消息内容
     * @param key            消息键
     * @param delayTimeLevel 延时等级（1-18，对应不同延时时间）
     * @return 发送结果
     * @throws BizException 当消息发送失败时抛出业务异常
     */
    public static SendResult sendDelayMessage(AliRocketMQTag tag, String messageBody, String key, int delayTimeLevel) {
        ensureDelegateInitialized();
        return delegate.sendDelayMessage(tag, messageBody, key, delayTimeLevel);
    }

    /**
     * 异步发送消息
     *
     * @param tag         消息标签枚举
     * @param messageBody 消息内容
     * @param key         消息键
     * @throws BizException 当消息发送失败时抛出业务异常
     */
    public static void sendAsyncMessage(AliRocketMQTag tag, String messageBody, String key) {
        ensureDelegateInitialized();
        delegate.sendAsyncMessage(tag, messageBody, key);
    }

    /**
     * 异步发送对象消息（自动转JSON）
     *
     * @param tag         消息标签枚举
     * @param messageObj  消息对象
     * @param key         消息键
     * @throws BizException 当消息发送失败时抛出业务异常
     */
    public static void sendAsyncObjectMessage(AliRocketMQTag tag, Object messageObj, String key) {
        ensureDelegateInitialized();
        delegate.sendAsyncObjectMessage(tag, messageObj, key);
    }

    /**
     * 异步发送对象消息（自动转JSON，无Key）
     *
     * @param tag         消息标签枚举
     * @param messageObj  消息对象
     * @throws BizException 当消息发送失败时抛出业务异常
     */
    public static void sendAsyncObjectMessage(AliRocketMQTag tag, Object messageObj) {
        ensureDelegateInitialized();
        delegate.sendAsyncObjectMessage(tag, messageObj);
    }


    /**
     * RocketMQ消息发送委托接口
     * <p>
     * 该接口定义了 RocketMQ 消息发送的标准方法，用于在 infra 模块中定义工具类的委托接口。
     * 具体实现由 config 模块提供。
     * </p>
     *
     * @author Splivo Team
     * @since 2.2.0
     */
    public interface AliRocketMQDelegateInterface {

        /**
         * 发送普通消息
         *
         * @param tag         消息标签枚举
         * @param messageBody 消息内容
         * @param key         消息键（可选，用于消息追踪）
         * @return 发送结果
         */
        SendResult sendMessage(AliRocketMQTag tag, String messageBody, String key);

        /**
         * 发送普通消息（无Key）
         *
         * @param tag         消息标签枚举
         * @param messageBody 消息内容
         * @return 发送结果
         */
        SendResult sendMessage(AliRocketMQTag tag, String messageBody);

        /**
         * 发送对象消息（自动转JSON）
         *
         * @param tag         消息标签枚举
         * @param messageObj  消息对象
         * @param key         消息键（可选）
         * @return 发送结果
         */
        SendResult sendObjectMessage(AliRocketMQTag tag, Object messageObj, String key);

        /**
         * 发送对象消息（自动转JSON，无Key）
         *
         * @param tag         消息标签枚举
         * @param messageObj  消息对象
         * @return 发送结果
         */
        SendResult sendObjectMessage(AliRocketMQTag tag, Object messageObj);

        /**
         * 发送延时消息
         *
         * @param tag            消息标签枚举
         * @param messageBody    消息内容
         * @param key            消息键
         * @param delayTimeLevel 延时等级（1-18，对应不同延时时间）
         * @return 发送结果
         */
        SendResult sendDelayMessage(AliRocketMQTag tag, String messageBody, String key, int delayTimeLevel);

        /**
         * 异步发送消息
         *
         * @param tag         消息标签枚举
         * @param messageBody 消息内容
         * @param key         消息键
         */
        void sendAsyncMessage(AliRocketMQTag tag, String messageBody, String key);

        /**
         * 异步发送对象消息（自动转JSON）
         *
         * @param tag         消息标签枚举
         * @param messageObj  消息对象
         * @param key         消息键
         */
        void sendAsyncObjectMessage(AliRocketMQTag tag, Object messageObj, String key);

        /**
         * 异步发送对象消息（自动转JSON，无Key）
         *
         * @param tag         消息标签枚举
         * @param messageObj  消息对象
         */
        void sendAsyncObjectMessage(AliRocketMQTag tag, Object messageObj);
    }
}
