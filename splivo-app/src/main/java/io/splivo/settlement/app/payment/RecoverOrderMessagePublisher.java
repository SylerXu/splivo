package io.splivo.settlement.app.payment;

import java.util.function.Function;

import io.splivo.settlement.common.enums.AliRocketMQTag;

/**
 * 订单恢复成功消息发布器（抽象接口）
 * <p>负责将源批次订单通过消息队列通知第三方系统</p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
public interface RecoverOrderMessagePublisher {

    /**
     * 发送订单恢复成功消息
     *
     * @param tag 消息标签（通常为 {@link AliRocketMQTag#RECOVER_RECOVER_ORDER_SUCCESS}）
     * @param sourceBatchOrder 源批次订单对象
     * @param orderCodeGetter 获取订单编码的方法引用
     * @param outOrderCodeGetter 获取外部订单号的方法引用
     * @param <T> 源订单类型
     */
    <T> void sendRecoverOrderSuccessMessage(
            AliRocketMQTag tag,
            T sourceBatchOrder,
            Function<T, String> orderCodeGetter,
            Function<T, String> outOrderCodeGetter
    );
}
