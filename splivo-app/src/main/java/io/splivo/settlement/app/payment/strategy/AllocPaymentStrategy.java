package io.splivo.settlement.app.payment.strategy;


import io.splivo.settlement.app.payment.context.PaymentContext;
import io.splivo.settlement.app.payment.dto.AllocPaymentResultDto;
import io.splivo.settlement.common.enums.AllocPayTypeEnum;
import io.splivo.settlement.domain.alloc.bo.AllocDataResultBo;

/**
 * 分账支付策略接口
 * <p>
 * 使用策略模式封装不同支付类型的处理逻辑，提高代码的可扩展性和可维护性
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/14 12:55
 */
public interface AllocPaymentStrategy {

    /**
     * 获取策略支持的支付类型
     *
     * @return 支付类型枚举
     */
    AllocPayTypeEnum getPaymentStrategy();

    /**
     * 执行支付处理
     *
     * @param allocDataResult 分账数据结果
     * @param paymentContext 支付上下文
     * @param sourceBatchCode 批次编号
     * @return 支付结果DTO
     */
    AllocPaymentResultDto handlePayment(AllocDataResultBo allocDataResult, PaymentContext paymentContext, String sourceBatchCode);
}
