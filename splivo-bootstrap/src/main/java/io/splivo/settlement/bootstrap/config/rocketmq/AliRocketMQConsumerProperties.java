package io.splivo.settlement.bootstrap.config.rocketmq;

import java.util.List;
import java.util.Map;

import lombok.Getter;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 阿里云 RocketMQ 消费者配置属性
 *
 * @author Cyborg
 * @since 2025-01-19
 */
@Getter
@ConfigurationProperties(prefix = "settlement.mq.ali-rocketmq-consumer")
public class AliRocketMQConsumerProperties {

    /**
     * 是否启用 RocketMQ 消费者
     * 默认为 true，在开发环境可设置为 false 以禁用 MQ 消费
     */
    private final boolean enabled;

    /**
     * 消费组唯一标识
     */
    private final String groupId;

    /**
     * 阿里云 AccessKey，用于身份验证
     */
    private final String accessKey;

    /**
     * 阿里云 SecretKey，用于身份验证
     */
    private final String secretKey;

    /**
     * RocketMQ Name Server 地址，多个地址用分号分隔
     */
    private final String nameSrvAddr;

    /**
     * 主题（Topic）与标签（Tag）的映射关系。
     * Key 为主题名称，Value 为该主题下订阅的标签列表。
     */
    private final Map<String, List<String>> topicTagsMap;

    /**
     * 构造函数
     *
     * @param enabled 是否启用 RocketMQ 消费者
     * @param groupId 消费组唯一标识
     * @param accessKey 阿里云 AccessKey
     * @param secretKey 阿里云 SecretKey
     * @param nameSrvAddr RocketMQ Name Server 地址
     * @param topicTagsMap 主题与标签的映射关系
     */
    public AliRocketMQConsumerProperties(
            boolean enabled,
            String groupId,
            String accessKey,
            String secretKey,
            String nameSrvAddr,
            Map<String, List<String>> topicTagsMap) {
        this.enabled = enabled;
        this.groupId = groupId;
        this.accessKey = accessKey;
        this.secretKey = secretKey;
        this.nameSrvAddr = nameSrvAddr;
        this.topicTagsMap = topicTagsMap;
    }
}
