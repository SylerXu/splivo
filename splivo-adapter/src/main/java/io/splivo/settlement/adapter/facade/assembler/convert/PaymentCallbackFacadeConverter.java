package io.splivo.settlement.adapter.facade.assembler.convert;

import io.splivo.settlement.adapter.message.MultiRechargePaySuccessMessageV2;
import io.splivo.settlement.adapter.message.SingleRechargePaySuccessMessage;
import io.splivo.settlement.app.payment.context.MultiRechargePaySuccessCallbackContext;
import io.splivo.settlement.app.payment.context.SingleRechargePaySuccessCallbackContext;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

/**
 * 支付回调消息转换器
 * <p>
 * 使用MapStruct进行高性能对象映射，将API层的消息对象转换为应用层的上下文对象。
 * </p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Mapper(
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface PaymentCallbackFacadeConverter {

    PaymentCallbackFacadeConverter INSTANCE = Mappers.getMapper(PaymentCallbackFacadeConverter.class);

    /**
     * 将单笔充值支付成功消息转换为回调上下文
     *
     * @param message 单笔充值支付成功消息
     * @return 单笔充值支付成功回调上下文
     */
    SingleRechargePaySuccessCallbackContext toSingleContext(SingleRechargePaySuccessMessage message);

    /**
     * 将合并充值支付成功消息转换为回调上下文
     *
     * @param message 合并充值支付成功消息
     * @return 合并充值支付成功回调上下文
     */
    MultiRechargePaySuccessCallbackContext toMultiContext(MultiRechargePaySuccessMessageV2 message);

}