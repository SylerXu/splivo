package io.splivo.settlement.bootstrap.config.rocketmq;

import java.nio.charset.StandardCharsets;

import com.aliyun.openservices.ons.api.Message;
import com.aliyun.openservices.ons.api.Producer;
import com.aliyun.openservices.ons.api.SendResult;
import io.splivo.settlement.common.enums.AliRocketMQTag;
import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.error.RocketMQErrorCodeEnum;
import io.splivo.settlement.common.util.JacksonUtils;
import io.splivo.settlement.infrastructure.util.AliRocketMQUtils;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;

/**
 * RocketMQ消息发送委托类
 *
 * <p>核心逻辑类（非静态），封装业务逻辑，真正使用 Producer</p>
 * <p>作为Spring Bean，可以享受依赖注入、AOP等功能</p>
 *
 * @author Cyborg
 * @since 2025-01-19
 */
@Slf4j
@Component
public class AliRocketMQDelegate implements AliRocketMQUtils.AliRocketMQDelegateInterface {

    private final AliRocketMQTopic topicProperties;

    private final Producer producer;


    /**
     * 构造一个AliRocketMQDelegate实例，使用给定的Producer和AliRocketMQTopic。
     * 此委托负责处理RocketMQ消息操作。
     *
     * @param producer 生产者实例，用于发送消息；当不需要时可以为null
     * @param topic AliRocketMQTopic配置，提供消息标签到主题的映射
     */
    @Autowired
    public AliRocketMQDelegate(@Nullable Producer producer,
            AliRocketMQTopic topic) {
        this.producer = producer;
        this.topicProperties = topic;
    }

    /**
     * 发送普通消息
     *
     * @param tag 消息标签枚举
     * @param messageBody 消息内容
     * @param key 消息键（可选，用于消息追踪）
     * @return 发送结果
     * @throws BizException 当消息发送失败时抛出业务异常
     */
    public SendResult sendMessage(AliRocketMQTag tag, String messageBody, String key) {
        // 参数校验
        validateMessageParams(tag, messageBody);

        // 动态获取Topic
        String topic = topicProperties.getTopic(tag);

        try {
            Message message = new Message(
                    topic,             // Topic
                    tag.getValue(),    // Tag
                    key,              // Key
                    messageBody.getBytes(StandardCharsets.UTF_8) // Body
            );

            SendResult result = producer.send(message);
            log.info("消息发送成功 - Topic: {}, Tag: {}, Key: {}, MessageId: {}",
                    topic, tag.getValue(), key, result.getMessageId());
            return result;
        }
        catch (Exception e) {
            log.error("消息发送失败 - Topic: {}, Tag: {}, Key: {}, Error: {}",
                    topic, tag.getValue(), key, e.getMessage(), e);
            throw new BizException(RocketMQErrorCodeEnum.MESSAGE_SEND_FAILED);
        }
    }

    /**
     * 发送普通消息（无Key）
     *
     * @param tag 消息标签枚举
     * @param messageBody 消息内容
     * @return 发送结果
     * @throws BizException 当消息发送失败时抛出业务异常
     */
    public SendResult sendMessage(AliRocketMQTag tag, String messageBody) {
        return sendMessage(tag, messageBody, null);
    }

    /**
     * 发送对象消息（自动转JSON）
     *
     * @param tag 消息标签枚举
     * @param messageObj 消息对象
     * @param key 消息键（可选）
     * @return 发送结果
     * @throws BizException 当消息发送失败时抛出业务异常
     */
    public SendResult sendObjectMessage(AliRocketMQTag tag, Object messageObj, String key) {
        // 参数校验
        validateMessageParams(tag, messageObj);

        // 动态获取Topic
        String topic = topicProperties.getTopic(tag);

        try {
            String jsonBody = JacksonUtils.toJson(messageObj);
            return sendMessage(tag, jsonBody, key);
        }
        catch (Exception e) {
            log.error("JSON序列化失败 - Topic: {}, Tag: {}, Key: {}, Error: {}",
                    topic, tag.getValue(), key, e.getMessage(), e);
            throw new BizException(RocketMQErrorCodeEnum.JSON_SERIALIZATION_FAILED);
        }
    }

    /**
     * 发送对象消息（自动转JSON，无Key）
     *
     * @param tag 消息标签枚举
     * @param messageObj 消息对象
     * @return 发送结果
     * @throws BizException 当消息发送失败时抛出业务异常
     */
    public SendResult sendObjectMessage(AliRocketMQTag tag, Object messageObj) {
        return sendObjectMessage(tag, messageObj, null);
    }

    /**
     * 发送延时消息
     *
     * @param tag 消息标签枚举
     * @param messageBody 消息内容
     * @param key 消息键
     * @param delayTimeLevel 延时等级（1-18，对应不同延时时间）
     * @return 发送结果
     * @throws BizException 当消息发送失败时抛出业务异常
     */
    public SendResult sendDelayMessage(AliRocketMQTag tag, String messageBody, String key, int delayTimeLevel) {
        // 参数校验
        validateMessageParams(tag, messageBody);
        validateDelayLevel(delayTimeLevel);

        // 动态获取Topic
        String topic = topicProperties.getTopic(tag);

        try {
            Message message = new Message(
                    topic,
                    tag.getValue(),
                    key,
                    messageBody.getBytes(StandardCharsets.UTF_8)
            );

            // 设置延时等级
            message.setStartDeliverTime(System.currentTimeMillis() + getDelayTime(delayTimeLevel));

            SendResult result = producer.send(message);
            log.info("延时消息发送成功 - Topic: {}, Tag: {}, Key: {}, DelayLevel: {}, MessageId: {}",
                    topic, tag.getValue(), key, delayTimeLevel, result.getMessageId());
            return result;
        }
        catch (Exception e) {
            log.error("延时消息发送失败 - Topic: {}, Tag: {}, Key: {}, DelayLevel: {}, Error: {}",
                    topic, tag.getValue(), key, delayTimeLevel, e.getMessage(), e);
            throw new BizException(RocketMQErrorCodeEnum.DELAY_MESSAGE_SEND_FAILED);
        }
    }

    /**
     * 异步发送消息
     *
     * @param tag 消息标签枚举
     * @param messageBody 消息内容
     * @param key 消息键
     * @throws BizException 当消息发送失败时抛出业务异常
     */
    public void sendAsyncMessage(AliRocketMQTag tag, String messageBody, String key) {
        // 参数校验
        validateMessageParams(tag, messageBody);

        // 动态获取Topic
        String topic = topicProperties.getTopic(tag);

        try {
            Message message = new Message(
                    topic,
                    tag.getValue(),
                    key,
                    messageBody.getBytes(StandardCharsets.UTF_8)
            );

            producer.sendAsync(message, new com.aliyun.openservices.ons.api.SendCallback() {
                @Override
                public void onSuccess(SendResult sendResult) {
                    log.info("异步消息发送成功 - Topic: {}, Tag: {}, Key: {}, MessageId: {}",
                            topic, tag.getValue(), key, sendResult.getMessageId());
                }

                @Override
                public void onException(com.aliyun.openservices.ons.api.OnExceptionContext context) {
                    log.error("异步消息发送失败 - Topic: {}, Tag: {}, Key: {}, Error: {}",
                            topic, tag.getValue(), key, context.getException().getMessage(),
                            context.getException());
                }
            });
        }
        catch (Exception e) {
            log.error("异步消息发送失败 - Topic: {}, Tag: {}, Key: {}, Error: {}",
                    topic, tag.getValue(), key, e.getMessage(), e);
            throw new BizException(RocketMQErrorCodeEnum.ASYNC_MESSAGE_SEND_FAILED);
        }
    }

    /**
     * 异步发送对象消息（自动转JSON）
     *
     * @param tag 消息标签枚举
     * @param messageObj 消息对象
     * @param key 消息键
     * @throws BizException 当消息发送失败时抛出业务异常
     */
    public void sendAsyncObjectMessage(AliRocketMQTag tag, Object messageObj, String key) {
        // 参数校验
        validateMessageParams(tag, messageObj);

        // 动态获取Topic
        String topic = topicProperties.getTopic(tag);

        try {
            String jsonBody = JacksonUtils.toJson(messageObj);
            sendAsyncMessage(tag, jsonBody, key);
        }
        catch (Exception e) {
            log.error("JSON序列化失败 - Topic: {}, Tag: {}, Key: {}, Error: {}",
                    topic, tag.getValue(), key, e.getMessage(), e);
            throw new BizException(RocketMQErrorCodeEnum.JSON_SERIALIZATION_FAILED);
        }
    }

    /**
     * 异步发送对象消息（自动转JSON，无Key）
     *
     * @param tag 消息标签枚举
     * @param messageObj 消息对象
     * @throws BizException 当消息发送失败时抛出业务异常
     */
    public void sendAsyncObjectMessage(AliRocketMQTag tag, Object messageObj) {
        sendAsyncObjectMessage(tag, messageObj, null);
    }

    /**
     * 根据延时等级获取延时时间（毫秒）
     *
     * @param level 延时等级
     * @return 延时时间（毫秒）
     */
    private long getDelayTime(int level) {
        // RocketMQ延时等级对应时间：1s 5s 10s 30s 1m 2m 3m 4m 5m 6m 7m 8m 9m 10m 20m 30m 1h 2h
        long[] delayTimes = {
                1000L,      // 1s
                5000L,      // 5s
                10000L,     // 10s
                30000L,     // 30s
                60000L,     // 1m
                120000L,    // 2m
                180000L,    // 3m
                240000L,    // 4m
                300000L,    // 5m
                360000L,    // 6m
                420000L,    // 7m
                480000L,    // 8m
                540000L,    // 9m
                600000L,    // 10m
                1200000L,   // 20m
                1800000L,   // 30m
                3600000L,   // 1h
                7200000L    // 2h
        };

        return delayTimes[level - 1];
    }

    /**
     * 校验消息参数
     *
     * @param tag 消息标签
     * @param messageBody 消息内容
     * @throws BizException 当参数无效时抛出业务异常
     */
    private void validateMessageParams(AliRocketMQTag tag, Object messageBody) {
        if (tag == null) {
            throw new BizException(RocketMQErrorCodeEnum.INVALID_MESSAGE_TAG);
        }

        if (messageBody == null) {
            throw new BizException(RocketMQErrorCodeEnum.MESSAGE_CONTENT_EMPTY);
        }

        if (messageBody instanceof String && ((String) messageBody).trim().isEmpty()) {
            throw new BizException(RocketMQErrorCodeEnum.MESSAGE_CONTENT_EMPTY);
        }
    }

    /**
     * 校验延时等级
     *
     * @param level 延时等级
     * @throws BizException 当延时等级无效时抛出业务异常
     */
    private void validateDelayLevel(int level) {
        if (level < 1 || level > 18) {
            throw new BizException(RocketMQErrorCodeEnum.INVALID_DELAY_LEVEL);
        }
    }
} 