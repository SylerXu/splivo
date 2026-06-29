package io.splivo.settlement.adapter.listener.consumer;

import com.aliyun.openservices.ons.api.ConsumeContext;
import com.aliyun.openservices.ons.api.Message;
import io.splivo.settlement.common.enums.AliRocketMQTag;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Component;

/**
 * 默认RocketMQ消费者
 * <p>
 * 用于处理所有未匹配到具体消费者的消息。
 * 当消息的Tag无法识别或未注册对应的消费者时，由此默认消费者进行兜底处理。
 * </p>
 * <p>
 * 处理策略：
 * 1. 记录警告日志，包含消息的关键信息（msgID、topic、tag、key）
 * 2. 返回消费成功（true），避免未识别消息持续重试占用队列
 * </p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Slf4j
@Component
public class UnmatchedAliRocketMQConsumer implements AliRocketMQConsumer {

    /**
     * 获取消费者订阅的消息标签
     * <p>
     * 默认消费者不关联具体的Tag，返回null表明这是一个特殊的兜底消费者。
     * 在AliRocketMQConsumerSelector中会根据此特征将其过滤，不加入业务消费者映射表。
     * </p>
     *
     * @return null，标识这是默认消费者
     */
    @Override
    public AliRocketMQTag getTag() {
        return null;
    }

    /**
     * 默认消费处理逻辑
     * <p>
     * 对于未识别的Tag，记录警告日志并返回消费成功，避免无效重试。
     * 日志中包含消息的关键信息，便于运维排查问题。
     * </p>
     *
     * @param message        消息对象
     * @param consumeContext 消费上下文
     * @return true 表示消费成功（对应Action.CommitMessage）
     */
    @Override
    public Boolean consume(Message message, ConsumeContext consumeContext) {
        log.warn("DefaultAliRocketMQConsumer 处理未识别的消息 | msgID:{} | topic:{} | tag:{} | key:{}",
                message.getMsgID(),
                message.getTopic(),
                message.getTag(),
                message.getKey());

        // 返回 true 表示提交消息，不进行重试
        // 因为未识别的 tag 重试也无法处理
        return true;
    }
}
