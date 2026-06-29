package io.splivo.settlement.infrastructure.mq;

import java.util.function.Function;

import com.google.gson.Gson;
import io.splivo.settlement.app.payment.RecoverOrderMessagePublisher;
import io.splivo.settlement.common.enums.AliRocketMQTag;
import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.error.RocketMQErrorCodeEnum;
import io.splivo.settlement.common.util.BizExceptionUtils;
import io.splivo.settlement.infrastructure.util.AliRocketMQUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Component;

/**
 * 订单恢复成功消息发送服务实现类
 */
@Component
@Slf4j
@RequiredArgsConstructor
public class RecoverOrderMessageRocketMQPublisher implements RecoverOrderMessagePublisher {

    private final Gson gson;

    /**
     * 发送订单恢复成功消息
     * <p>
     * 注意：
     * 由于第三方系统接收消息使用 Gson 序列化，因此此处必须保持 Gson 格式，
     * 不可统一为 Jackson，以避免时间格式兼容性问题。
     * </p>
     */
    @Override
    public <T> void sendRecoverOrderSuccessMessage(
            AliRocketMQTag tag,
            T sourceBatchOrder,
            Function<T, String> orderCodeGetter,
            Function<T, String> outOrderCodeGetter) {
        try {
            // 1. 序列化源批次订单
            var messageBody = gson.toJson(sourceBatchOrder);

            // 2. 发送消息
            var sendResult = AliRocketMQUtils.sendMessage(
                    tag,
                    messageBody,
                    orderCodeGetter.apply(sourceBatchOrder)
            );

            // 3. 记录日志
            log.info("发送订单恢复成功消息 | orderCode={}, sourceBatchOrderCode={}, messageId={}",
                    orderCodeGetter.apply(sourceBatchOrder),
                    outOrderCodeGetter.apply(sourceBatchOrder),
                    sendResult.getMessageId());
        }
        catch (Exception e) {
            log.error("发送订单恢复成功消息失败 | orderCode={} | error={}", orderCodeGetter.apply(sourceBatchOrder), BizExceptionUtils.formatException(e));
            throw new BizException(RocketMQErrorCodeEnum.MESSAGE_SEND_FAILED);
        }
    }
}