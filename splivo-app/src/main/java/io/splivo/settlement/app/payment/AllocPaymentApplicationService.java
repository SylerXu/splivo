package io.splivo.settlement.app.payment;

import io.splivo.settlement.app.alloc.command.CreateAllocOrderCommand;
import io.splivo.settlement.app.alloc.internal.AllocOrderRoutingAndCreationCoordinator;
import io.splivo.settlement.app.payment.context.PaymentContext;
import io.splivo.settlement.app.payment.dto.AllocPaymentResultDto;
import io.splivo.settlement.app.payment.strategy.AllocPaymentStrategySelector;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

/**
 * 分账支付应用服务（Application层）
 * <p>
 * 职责：编排分账支付流程，协调仓储、领域服务、外部服务端口
 * </p>
 *
 * <p><b>设计原则：</b></p>
 * <ul>
 *   <li>流程编排：协调多个领域服务和基础设施完成完整业务流程</li>
 *   <li>事务管理：控制事务边界，确保数据一致性</li>
 *   <li>异常处理：统一处理业务异常，记录关键日志</li>
 *   <li>服务边界：区分领域逻辑（Domain Service）和协调逻辑（Application Service）</li>
 * </ul>
 *
 * <p><b>日志策略：</b></p>
 * <ul>
 *   <li>入口日志：记录关键业务参数（批次编号、业务类型等）</li>
 *   <li>出口日志：记录业务结果（订单数量、支付类型等）</li>
 *   <li>异常日志：记录错误详情和堆栈（ERROR级别）</li>
 *   <li>中间过程：不记录或使用DEBUG级别（避免日志爆炸）</li>
 * </ul>
 *
 * @author Cyborg
 * @since 2025/12/03
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AllocPaymentApplicationService {

    // ==================== 协调组件依赖 ====================
    private final AllocOrderRoutingAndCreationCoordinator routingAndCreationCoordinator;

    // ==================== 策略工厂依赖 ====================
    private final AllocPaymentStrategySelector allocPaymentStrategySelector;

    /**
     * 创建分账订单并支付（应用服务编排完整流程）
     * <p>
     * 业务流程：
     * <ol>
     *   <li>查询匹配的分账规则（Repository）</li>
     *   <li>创建分账订单和明细（Domain Service）</li>
     *   <li>保存分账订单和明细（Repository）</li>
     *   <li>根据支付类型路由到相应的支付处理方法</li>
     * </ol>
     * </p>
     *
     * @param command 创建分账订单命令
     * @param paymentContext 支付上下文
     * @return 分账支付结果DTO
     */
    public AllocPaymentResultDto createAllocOrderAndPay(
            CreateAllocOrderCommand command,
            PaymentContext paymentContext) {

        log.info("创建分账订单并支付 | 批次={}, 业务类型={}, 业务编码={}, 源订单数={}",
                command.getSourceBatchCode(), command.getBizType(),
                command.getBizCode(), command.getSourceOrderItems().size());

        try {
            // 步骤1-5：执行分账订单路由和创建流程（通过协调器统一处理）
            var allocOrderDataResult = routingAndCreationCoordinator.execute(command);

            // 步骤6：根据支付类型选择对应的支付策略并执行支付流程
            var allocPaymentType = allocOrderDataResult.getAllocPayType();
            var sourceBatchCode = command.getSourceBatchCode();

            var strategy = allocPaymentStrategySelector.select(allocPaymentType);
            var result = strategy.handlePayment(allocOrderDataResult, paymentContext, sourceBatchCode);

            log.info("分账订单支付完成 | 批次={}, 支付类型={}, 分账订单数={}, 明细数={}",
                    sourceBatchCode, allocPaymentType,
                    result.getAllocOrderCount(), result.getAllocOrderItemCount());

            return result;

        }
        catch (Exception e) {
            log.error("分账订单支付失败 | 批次={}, 业务类型={}, 错误={}",
                    command.getSourceBatchCode(), command.getBizType(), e.getMessage(), e);
            throw e;
        }
    }
}