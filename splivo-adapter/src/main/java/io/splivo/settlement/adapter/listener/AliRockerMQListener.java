package io.splivo.settlement.adapter.listener;

import com.aliyun.openservices.ons.api.Action;
import com.aliyun.openservices.ons.api.ConsumeContext;
import com.aliyun.openservices.ons.api.Message;
import com.aliyun.openservices.ons.api.MessageListener;
import io.splivo.settlement.adapter.listener.consumer.AliRocketMQConsumer;
import io.splivo.settlement.adapter.listener.selector.AliRocketMQConsumerSelector;
import io.splivo.settlement.adapter.log.Traceable;
import io.splivo.settlement.common.util.BizExceptionUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Component;

/**
 * RocketMQ消息监听器
 * <p>
 * 统一的消息监听器，负责接收RocketMQ消息并委托Selector选择对应的消费者进行处理。
 * </p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AliRockerMQListener implements MessageListener {

    private final AliRocketMQConsumerSelector consumerSelector;

    /**
     * 消费消息
     * <p>
     * 委托Selector选择合适的消费者，并调用消费者的consume方法进行处理。
     * 当找不到匹配的消费者时，会使用默认消费者进行兜底处理。
     * </p>
     *
     * @param message        消息对象
     * @param consumeContext 消费上下文
     * @return 消费结果，CommitMessage表示消费成功，ReconsumeLater表示需要重新消费
     */
    @Traceable
    @Override
    public Action consume(Message message, ConsumeContext consumeContext) {
        log.info("AliRockerMQListener receive message msgID:{} || topic:{} || tag:{}, key:{}",
                message.getMsgID(),
                message.getTopic(),
                message.getTag(),
                message.getKey());
        try {
            // 通过 Selector 选择消费者（包含兜底逻辑）
            AliRocketMQConsumer consumer = consumerSelector.select(message.getTag());
            return consumer.consume(message, consumeContext) ? Action.CommitMessage : Action.ReconsumeLater;
        }
        catch (Exception e) {
            log.error("AliRockerMQListener consume error msgID:{} || topic:{} || tag:{} || key:{} | 异常信息：{}",
                    message.getMsgID(),
                    message.getTopic(),
                    message.getTag(),
                    message.getKey(),
                    BizExceptionUtils.formatException(e));
            return Action.ReconsumeLater;
        }
    }
}
