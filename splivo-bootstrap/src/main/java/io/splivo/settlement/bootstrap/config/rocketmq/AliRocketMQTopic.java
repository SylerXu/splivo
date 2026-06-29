package io.splivo.settlement.bootstrap.config.rocketmq;

import java.util.HashMap;
import java.util.Map;

import io.splivo.settlement.common.enums.AliRocketMQTag;
import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.error.RocketMQErrorCodeEnum;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.ConstructorBinding;

/**
 * RocketMQ Topic配置属性
 *
 * <p>负责从配置文件中读取Topic配置，并提供根据Tag获取对应Topic的方法</p>
 * <p>配置格式：settlement.mq.ali-rocketmq-topic.tags.{TAG_NAME} = {TOPIC_VALUE}</p>
 *
 * @author Cyborg
 * @since 2025-07-20
 */
@Slf4j
@Getter
@ConfigurationProperties(prefix = "settlement.mq.ali-rocketmq-topic")
public class AliRocketMQTopic {

    /**
     * Tag到Topic的映射配置
     * Key: Tag枚举value名称 (如: MULTI_RECHARGE_PAY_SUCCESS)
     * Value: Topic名称 (如: m_notify_test)
     */
    private final Map<AliRocketMQTag, String> tags;

    /**
     * 构造器注入配置属性
     * 使用 @ConstructorBinding 注解和 @DefaultValue 注解
     * Spring Boot 会自动绑定配置文件中的值，未配置时使用默认值
     */
    @ConstructorBinding
    public AliRocketMQTopic(Map<AliRocketMQTag, String> tags) {
        this.tags = tags != null ? tags : new HashMap<>();
    }

    /**
     * 根据Tag获取对应的Topic
     *
     * @param tag 消息标签枚举
     * @return Topic名称
     * @throws BizException 当Topic配置缺失时抛出业务异常
     */
    public String getTopic(AliRocketMQTag tag) {
        if (tag == null) {
            throw new BizException(RocketMQErrorCodeEnum.INVALID_MESSAGE_TAG);
        }

        if (tags.isEmpty()) {
            log.error("RocketMQ Topic配置为空，请检查配置文件: settlement.mq.ali-rocketmq-topic.tags");
            throw new BizException(RocketMQErrorCodeEnum.TOPIC_CONFIG_MISSING);
        }

        String topic = tags.get(tag);
        if (topic == null || topic.trim().isEmpty()) {
            log.error("未配置 RocketMQ Topic 对应关系: {}, 现有配置: {}", tag.name(), tags.keySet());
            throw new BizException(RocketMQErrorCodeEnum.TOPIC_CONFIG_MISSING);
        }

        return topic;
    }
}