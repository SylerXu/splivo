package io.splivo.settlement.app.payment.strategy.impl;

import io.splivo.settlement.app.alloc.client.ParkingBillClient;
import io.splivo.settlement.app.payment.assembler.PaymentAppAssembler;
import io.splivo.settlement.app.payment.client.PaymentGateClient;
import io.splivo.settlement.app.payment.context.PaymentContext;
import io.splivo.settlement.app.payment.dto.AllocPaymentResultDto;
import io.splivo.settlement.app.payment.strategy.AllocPaymentStrategy;
import io.splivo.settlement.common.enums.AllocPayTypeEnum;
import io.splivo.settlement.domain.alloc.bo.AllocDataResultBo;
import io.splivo.settlement.domain.alloc.repository.AllocOrderRepository;
import io.splivo.settlement.domain.payment.AllocPaymentDomainService;
import io.splivo.settlement.domain.payment.value.SinglePaymentPlan;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Component;

/**
 * 单笔充值支付策略实现
 * <p>
 * 业务流程：
 * <ol>
 *   <li>准备单笔支付计划（Domain Service）</li>
 *   <li>创建通用订单（Port）</li>
 *   <li>回填外部订单编码（Repository）</li>
 *   <li>查询支付渠道（Port）</li>
 *   <li>发起支付请求（Port）</li>
 *   <li>构建并返回支付结果（Assembler）</li>
 * </ol>
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/14 12:55
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class SingleRechargePayStrategy implements AllocPaymentStrategy {

    private final AllocPaymentDomainService allocPaymentDomainService;

    private final AllocOrderRepository allocOrderRepository;

    private final ParkingBillClient parkingBillClientPort;

    private final PaymentGateClient paymentGateClientPort;

    @Override
    public AllocPayTypeEnum getPaymentStrategy() {
        return AllocPayTypeEnum.SINGLE_RECHARGE_PAY;
    }

    @Override
    public AllocPaymentResultDto handlePayment(
            AllocDataResultBo allocDataResult,
            PaymentContext paymentContext,
            String sourceBatchCode) {

        // 步骤1：准备支付计划（领域服务）
        SinglePaymentPlan paymentPlan = allocPaymentDomainService.prepareSinglePaymentPlan(allocDataResult);

        // 步骤2：创建通用订单（Port调用）
        var doCommonOrderResponse = parkingBillClientPort.createCommonOrder(paymentPlan.getMergedOrder(), paymentContext, sourceBatchCode);
        var orderCode = doCommonOrderResponse.getOrderCode();

        // 步骤3：回填外部订单编码（Repository操作）
        allocOrderRepository.updateOutOrderCode(paymentPlan.getAllocOrderCodes(), orderCode);

        // 步骤4：查询支付渠道（Port调用）
        var paymentChannel = paymentGateClientPort.queryPaymentChannel(
                paymentPlan.getAcquiredPartnerCode(),
                paymentContext.getLoginType(),
                paymentContext.getUserAgent(),
                paymentPlan.isMerge()
        );

        // 步骤5：发起支付请求（Port调用）
        var doOrderPayResponse = parkingBillClientPort.doOrderPay(orderCode, paymentChannel, paymentContext);

        // 步骤6：构建响应DTO
        return PaymentAppAssembler.buildSinglePayResultDto(doOrderPayResponse, orderCode, sourceBatchCode, allocDataResult);
    }
}