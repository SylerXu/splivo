package io.splivo.settlement.adapter.listener.consumer;

import com.aliyun.openservices.ons.api.ConsumeContext;
import com.aliyun.openservices.ons.api.Message;
import io.splivo.settlement.common.enums.AliRocketMQTag;

/**
 * RocketMQ消息消费者接口
 * <p>
 * 定义了消息消费的标准方法，所有具体的消息消费者都需要实现此接口。
 * </p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
public interface AliRocketMQConsumer {

    /**
     * 获取消费者订阅的消息标签
     *
     * @return AliRocketMQTag实例，用于标识消费者关注的消息类型或主题
     */
    AliRocketMQTag getTag();

    /**
     * 消费消息的方法，当消息到达时被调用
     *
     * @param message        消息对象，包含消息的内容和属性
     * @param consumeContext 消息消费的上下文，可能包含额外的消费信息或工具方法
     * @return Boolean值，表示消息消费是否成功。true表示消费成功，false表示需要重新消费
     */
    Boolean consume(Message message, ConsumeContext consumeContext);
}
