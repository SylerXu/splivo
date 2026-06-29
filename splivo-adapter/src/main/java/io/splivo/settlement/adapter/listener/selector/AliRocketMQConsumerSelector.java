package io.splivo.settlement.adapter.listener.selector;

import java.util.List;
import java.util.Map;

import com.google.common.collect.ImmutableMap;
import io.splivo.settlement.adapter.listener.consumer.AliRocketMQConsumer;
import io.splivo.settlement.adapter.listener.consumer.UnmatchedAliRocketMQConsumer;
import io.splivo.settlement.common.enums.AliRocketMQTag;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * RocketMQ消费者选择器
 * <p>
 * 负责根据消息的Tag选择对应的消费者实现，实现消息路由功能。
 * 当找不到匹配的消费者时，使用默认消费者进行兜底处理。
 * </p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Component
@RequiredArgsConstructor
public class AliRocketMQConsumerSelector {

    /**
     * 消费者映射表
     * <p>
     * Key: RocketMQ消息标签枚举
     * Value: 对应的消费者实现
     * </p>
     */
    private final Map<AliRocketMQTag, AliRocketMQConsumer> consumerMap;

    /**
     * 默认消费者（兜底策略）
     * <p>
     * 当消息的Tag无法匹配到任何注册的消费者时，使用此消费者进行处理。
     * 默认消费者会记录警告日志并提交消息，避免未识别消息持续重试占用队列。
     * </p>
     */
    private final UnmatchedAliRocketMQConsumer defaultConsumer;

    /**
     * 构造函数，初始化消费者映射表
     *
     * @param consumers       所有实现了AliRocketMQConsumer接口的消费者列表
     * @param defaultConsumer 默认消费者（兜底）
     */
    @Autowired
    public AliRocketMQConsumerSelector(
            List<AliRocketMQConsumer> consumers,
            UnmatchedAliRocketMQConsumer defaultConsumer) {
        this.defaultConsumer = defaultConsumer;

        // 过滤掉默认消费者，只注册业务消费者
        ImmutableMap.Builder<AliRocketMQTag, AliRocketMQConsumer> builder = ImmutableMap.builder();
        for (var consumer : consumers) {
            if (consumer instanceof UnmatchedAliRocketMQConsumer) {
                continue;
            }
            builder.put(consumer.getTag(), consumer);
        }
        this.consumerMap = builder.build();
    }

    /**
     * 根据Tag值选择消费者
     * <p>
     * 选择逻辑：
     * 1. 通过Tag值查询对应的枚举
     * 2. 若枚举不存在，返回默认消费者
     * 3. 若枚举存在但未注册消费者，返回默认消费者
     * 4. 若找到匹配的消费者，返回该消费者
     * </p>
     *
     * @param tagValue 消息的Tag值
     * @return 匹配的消费者实现，找不到时返回默认消费者
     */
    public AliRocketMQConsumer select(String tagValue) {
        AliRocketMQTag tag = AliRocketMQTag.getTagByValue(tagValue);
        return consumerMap.getOrDefault(tag, defaultConsumer);
    }
}
