package io.splivo.settlement.bootstrap.config.rocketmq;

import lombok.Getter;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 阿里云 RocketMQ 生产者配置属性
 *
 * @author Cyborg
 * @since 2025-01-19
 */
@Getter
@ConfigurationProperties(prefix = "settlement.mq.ali-rocketmq-producer")
public class AliRocketMQProducerProperties {

    /**
     * 是否启用 RocketMQ 生产者
     * 默认为 true，在开发环境可设置为 false 以禁用 MQ 生产
     */
    private final boolean enabled;

    /**
     * 消费组唯一标识，用于消息去重与幂等处理
     */
    private final String groupId;

    /**
     * 阿里云 AccessKey，用于身份验证与权限控制
     */
    private final String accessKey;

    /**
     * 阿里云 SecretKey，用于身份验证与权限控制
     */
    private final String secretKey;

    /**
     * RocketMQ Name Server 地址，多个地址用分号分隔
     */
    private final String nameSrvAddr;

    /**
     * 构造函数
     *
     * @param enabled 是否启用 RocketMQ 生产者
     * @param groupId 消费组唯一标识
     * @param accessKey 阿里云 AccessKey
     * @param secretKey 阿里云 SecretKey
     * @param nameSrvAddr RocketMQ Name Server 地址
     */
    public AliRocketMQProducerProperties(
            boolean enabled,
            String groupId,
            String accessKey,
            String secretKey,
            String nameSrvAddr) {
        this.enabled = enabled;
        this.groupId = groupId;
        this.accessKey = accessKey;
        this.secretKey = secretKey;
        this.nameSrvAddr = nameSrvAddr;
    }
}
