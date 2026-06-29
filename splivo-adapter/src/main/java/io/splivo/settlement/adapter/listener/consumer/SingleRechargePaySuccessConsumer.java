package io.splivo.settlement.adapter.listener.consumer;

import java.nio.charset.StandardCharsets;

import com.aliyun.openservices.ons.api.ConsumeContext;
import com.aliyun.openservices.ons.api.Message;
import io.splivo.settlement.adapter.facade.assembler.convert.PaymentCallbackFacadeConverter;
import io.splivo.settlement.adapter.message.SingleRechargePaySuccessMessage;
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
 * 单笔充值支付成功消费者
 * {@link SingleRechargePaySuccessMessage}
 *
 * <p>处理单笔充值支付成功的消息，回填收款商户信息，更新分账订单和明细状态，并发送订单成功MQ。</p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class SingleRechargePaySuccessConsumer implements AliRocketMQConsumer {

    private final AllocPaymentCallbackAppService allocPaymentCallbackAppService;

    private final RecoverOrderMessagePublisher recoverOrderMessagePublisher;

    @Value("${spring.profiles.active}")
    private String activeProfile;

    @Override
    public AliRocketMQTag getTag() {
        return AliRocketMQTag.SINGLE_RECHARGE_PAY_SUCCESS;
    }

    @Override
    public Boolean consume(Message message, ConsumeContext consumeContext) {
        try {
            log.info("开始处理单笔充值支付成功消息 | msgId={}, key={}",
                    message.getMsgID(), message.getKey());

            // 1. 解析消息内容
            var messageBody = new String(message.getBody(), StandardCharsets.UTF_8);
            var paySuccessMessage = JacksonUtils.toBean(messageBody, SingleRechargePaySuccessMessage.class);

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
            var callbackContext = PaymentCallbackFacadeConverter.INSTANCE.toSingleContext(paySuccessMessage);

            // 4. 异步处理支付成功逻辑
            allocPaymentCallbackAppService.processSinglePaymentCallbackAsync(callbackContext);

            // 5. 发送订单恢复成功MQ消息（业务主流程）
            if (!StringConstants.DEV.equals(activeProfile)) {
                // 单笔支付成功
                recoverOrderMessagePublisher.sendRecoverOrderSuccessMessage(
                        AliRocketMQTag.RECOVER_RECOVER_ORDER_SUCCESS,
                        paySuccessMessage.sourceBatchOrder(),
                        SingleRechargePaySuccessMessage.Order::orderCode,
                        SingleRechargePaySuccessMessage.Order::outOrderCode
                );
            }

            log.info("单笔充值支付成功消息处理完成 | msgId={}, orderCode={}",
                    message.getMsgID(), paySuccessMessage.recharge().orderCode());
            return true;

        }
        catch (Exception e) {
            log.error("处理单笔充值支付成功消息异常 | msgId={} | 异常信息：{}",
                    message.getMsgID(), BizExceptionUtils.formatException(e));
            return false;
        }
    }
}
