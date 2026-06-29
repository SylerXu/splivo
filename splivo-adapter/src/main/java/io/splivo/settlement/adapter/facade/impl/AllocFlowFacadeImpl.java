package io.splivo.settlement.adapter.facade.impl;

import io.splivo.settlement.adapter.facade.AllocFlowFacade;
import io.splivo.settlement.adapter.facade.assembler.AllocOrderAssembler;
import io.splivo.settlement.adapter.facade.assembler.AllocPaymentAssembler;
import io.splivo.settlement.adapter.request.AllocOrderCreateAndPayRequestV2;
import io.splivo.settlement.adapter.request.DoAllocOrdersRequest;
import io.splivo.settlement.adapter.response.AllocOrderCreateAndPayResponseV2;
import io.splivo.settlement.adapter.response.DoAllocOrdersResponse;
import io.splivo.settlement.app.alloc.AllocOrderApplicationService;
import io.splivo.settlement.app.payment.AllocPaymentApplicationService;
import io.splivo.settlement.common.util.BizExceptionUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Component;

/**
 * 分账流程门面实现类
 * 协调多个Service完成完整的分账业务流程
 *
 * @author Cyborg
 * @since 2025/01/01
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AllocFlowFacadeImpl implements AllocFlowFacade {

    private final AllocPaymentApplicationService allocPaymentApplicationService;

    private final AllocOrderApplicationService allocOrderApplicationService;

    @Override
    public AllocOrderCreateAndPayResponseV2 createAndPayAllocOrderV2(AllocOrderCreateAndPayRequestV2 request) {
        try {
            var command = AllocPaymentAssembler.buildCreateAllocOrderCommand(request);
            var paymentContext = AllocPaymentAssembler.createPaymentContext(request);

            var paymentResultDto = allocPaymentApplicationService.createAllocOrderAndPay(command, paymentContext);

            return AllocPaymentAssembler.toResponse(paymentResultDto);
        }
        catch (Exception e) {
            log.error("分账创建并支付流程V2失败 | 批次编号={}：{}", request.getSourceBatchCode(), BizExceptionUtils.formatException(e));
            throw e;
        }
    }

    @Override
    public DoAllocOrdersResponse doAllocOrders(DoAllocOrdersRequest request) {
        try {
            // Facade层作为防腐层：Request → Command（使用Assembler）
            var command = AllocOrderAssembler.toCommand(request);

            // 调用Application服务
            var resultDto = allocOrderApplicationService.doAllocOrders(command, request.getPlateNumber());

            // Facade层作为防腐层：DTO → Response（使用Assembler）
            return AllocOrderAssembler.toResponse(resultDto);
        }
        catch (Exception e) {
            log.error("批量创建分账订单并下单失败 | 批次编号={}：{}",
                    request.getSourceBatchCode(), BizExceptionUtils.formatException(e));
            throw e;
        }
    }
}