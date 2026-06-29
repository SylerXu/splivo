package io.splivo.settlement.app.payment.strategy.impl;

import io.splivo.settlement.app.alloc.client.ParkingBillClient;
import io.splivo.settlement.app.payment.assembler.PaymentAppAssembler;
import io.splivo.settlement.app.payment.client.PaymentGateClient;
import io.splivo.settlement.app.payment.context.PaymentContext;
import io.splivo.settlement.app.payment.dto.AllocPaymentResultDto;
import io.splivo.settlement.app.payment.dto.DoCommonOrderResponseDto;
import io.splivo.settlement.app.payment.strategy.AllocPaymentStrategy;
import io.splivo.settlement.common.enums.AllocPayTypeEnum;
import io.splivo.settlement.common.util.StreamUtils;
import io.splivo.settlement.domain.alloc.bo.AllocDataResultBo;
import io.splivo.settlement.domain.alloc.repository.AllocOrderRepository;
import io.splivo.settlement.domain.payment.AllocPaymentDomainService;
import io.splivo.settlement.domain.payment.value.MultiPaymentPlan;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Component;

/**
 * 批量充值支付策略实现
 * <p>
 * 业务流程：
 * <ol>
 *   <li>准备批量支付计划（Domain Service）</li>
 *   <li>批量创建通用订单（Port）</li>
 *   <li>批量回填外部订单编码（Repository）</li>
 *   <li>批量查询支付渠道（Port）</li>
 *   <li>发起批量充值支付（Port）</li>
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
public class MultiRechargePayStrategy implements AllocPaymentStrategy {

    private final AllocPaymentDomainService allocPaymentDomainService;

    private final AllocOrderRepository allocOrderRepository;

    private final ParkingBillClient parkingBillClient;

    private final PaymentGateClient paymentGateClient;

    @Override
    public AllocPayTypeEnum getPaymentStrategy() {
        return AllocPayTypeEnum.MULTI_RECHARGE_PAY;
    }

    @Override
    public AllocPaymentResultDto handlePayment(
            AllocDataResultBo allocDataResult,
            PaymentContext paymentContext,
            String sourceBatchCode) {

        // 步骤1：准备支付计划（领域服务）
        MultiPaymentPlan paymentPlan = allocPaymentDomainService.prepareMultiPaymentPlan(allocDataResult);

        // 步骤2：批量创建通用订单（Port调用）
        var doCommonOrderResponses = parkingBillClient.createCommonOrderList(paymentPlan.getAllocOrders(), sourceBatchCode, paymentContext.getPlateNumber());

        // 步骤3：批量回填外部订单编码（Repository操作）
        var allocOrderCodeToOutOrderCodeMap = StreamUtils.toMap(
                doCommonOrderResponses,
                DoCommonOrderResponseDto::getOutOrderCode,
                DoCommonOrderResponseDto::getOrderCode
        );
        allocOrderRepository.batchUpdateOutOrderCode(allocOrderCodeToOutOrderCodeMap);

        // 步骤4：批量查询支付渠道（Port调用）
        var paymentChannelList = paymentGateClient.queryPaymentChannelList(
                paymentPlan.getPartnerCodes(),
                paymentContext.getLoginType(),
                paymentContext.getUserAgent(),
                paymentPlan.isMerge()
        );

        // 步骤5：发起批量充值支付（Port调用）
        var doMultiRechargeResponseV2 = parkingBillClient.doMultiRecharge(doCommonOrderResponses, paymentChannelList, paymentContext);

        // 步骤6：构建响应DTO
        return PaymentAppAssembler.buildMultiPayResultDto(doMultiRechargeResponseV2, sourceBatchCode, allocDataResult);
    }
}