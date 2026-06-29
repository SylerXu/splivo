package io.splivo.settlement.adapter.listener.consumer;

import java.nio.charset.StandardCharsets;

import com.aliyun.openservices.ons.api.ConsumeContext;
import com.aliyun.openservices.ons.api.Message;
import io.splivo.settlement.adapter.facade.assembler.convert.PaymentCallbackFacadeConverter;
import io.splivo.settlement.adapter.message.MultiRechargePaySuccessMessageV2;
import io.splivo.settlement.app.payment.AllocPaymentCallbackAppService;
import io.splivo.settlement.app.payment.RecoverOrderMessagePublisher;
import io.splivo.settlement.common.constant.StringConstants;
import io.splivo.settlement.common.enums.AliRocketMQTag;
import io.splivo.settlement.common.util.BizExceptionUtils;
import io.splivo.settlement.common.util.JacksonUtils;
import io.splivo.settlement.common.util.JakartaValidationUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * 合并支付成功消费者V2
 *
 * <p>处理合并支付成功的消息，每个 allocOrder 对应一个 recharge，
 * 回填分账订单和明细的关键信息（rechargeCode、channelOrderId、remark、状态等）</p>
 *
 * @author Cyborg
 * @since 2025/11/12
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class MultiRechargePaySuccessConsumerV2 implements AliRocketMQConsumer {
    private final AllocPaymentCallbackAppService allocPaymentCallbackAppService;

    private final RecoverOrderMessagePublisher recoverOrderMessagePublisher;

    @Value("${spring.profiles.active}")
    private String activeProfile;

    @Override
    public AliRocketMQTag getTag() {
        return AliRocketMQTag.MULTI_RECHARGE_PAY_SUCCESS;
    }

    @Override
    public Boolean consume(Message message, ConsumeContext consumeContext) {
        try {
            log.info("开始处理合并支付成功消息 | msgId={}, key={}",
                    message.getMsgID(), message.getKey());

            // 1. 解析消息内容
            var messageBody = new String(message.getBody(), StandardCharsets.UTF_8);
            var paySuccessMessage = JacksonUtils.toBean(messageBody, MultiRechargePaySuccessMessageV2.class);

            if (paySuccessMessage == null) {
                log.error("消息解析失败 | msgId={}, messageBody={}", message.getMsgID(), messageBody);
                return false;
            }

            // 2. 校验消息内容
            if (JakartaValidationUtils.isInvalid(paySuccessMessage)) {
                log.error("消息内容校验失败 | msgId={}", message.getMsgID());
                return false;
            }

            // 3. 转换为回调上下文
            var callbackContext = PaymentCallbackFacadeConverter.INSTANCE.toMultiContext(paySuccessMessage);

            // 4. 异步处理支付成功逻辑
            allocPaymentCallbackAppService.processMultiPaymentCallbackAsync(callbackContext);

            // 5. 发送订单恢复成功MQ消息
            if (!StringConstants.DEV.equals(activeProfile)) {
                recoverOrderMessagePublisher.sendRecoverOrderSuccessMessage(
                        AliRocketMQTag.RECOVER_RECOVER_ORDER_SUCCESS,
                        paySuccessMessage.sourceBatchOrder(),
                        MultiRechargePaySuccessMessageV2.Order::orderCode,
                        MultiRechargePaySuccessMessageV2.Order::outOrderCode
                );
            }

            log.info("合并支付成功消息处理完成 | msgId={}, rechargeCount={}",
                    message.getMsgID(), paySuccessMessage.rechargeList().size());
            return true;

        }
        catch (Exception e) {
            log.error("处理合并支付成功消息异常 | msgId={} | 异常信息：{}",
                    message.getMsgID(), BizExceptionUtils.formatException(e));
            return false;
        }
    }
}