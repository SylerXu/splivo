package io.splivo.settlement.domain.payment;


import io.splivo.settlement.domain.alloc.bo.AllocDataResultBo;
import io.splivo.settlement.domain.payment.value.MultiPaymentPlan;
import io.splivo.settlement.domain.payment.value.SinglePaymentPlan;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

/**
 * 分账支付领域服务（纯业务逻辑）
 * <p>
 * 职责：处理支付相关的核心业务逻辑，不依赖任何基础设施（Port、Repository）
 * </p>
 *
 * <p><b>设计原则：</b></p>
 * <ul>
 *   <li>纯业务逻辑：不调用外部服务（Port）</li>
 *   <li>无副作用：不执行数据持久化（Repository）</li>
 *   <li>可测试性：易于单元测试，不需要Mock基础设施</li>
 *   <li>领域专注：聚焦支付业务规则，与技术细节解耦</li>
 * </ul>
 *
 * @author Cyborg
 * @since 2025/12/03
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AllocPaymentDomainService {

    /**
     * 准备单笔支付计划（纯业务逻辑）
     * <p>
     * 根据分账数据结果，生成单笔支付计划，包含：
     * <ul>
     *   <li>合并后的订单信息（按收款方合并）</li>
     *   <li>所有分账订单编码列表（用于回填）</li>
     *   <li>收款方编码（用于查询渠道）</li>
     * </ul>
     * </p>
     *
     * <p><b>业务规则：</b></p>
     * <ul>
     *   <li>单笔支付场景：所有分账订单的收款方（acquiredPartnerCode）必须相同</li>
     *   <li>金额合并：将多个分账订单的金额按收款方合并为一笔支付</li>
     *   <li>订单编码收集：收集所有分账订单编码，用于后续回填外部订单编码</li>
     * </ul>
     *
     * @param allocDataResult 分账数据结果（包含分账订单和明细）
     * @return 单笔支付计划（领域模型）
     */
    public SinglePaymentPlan prepareSinglePaymentPlan(AllocDataResultBo allocDataResult) {
        // 业务逻辑：根据分账订单列表创建单笔支付计划
        // 包括：合并订单金额、提取订单编码、确定收款方
        return SinglePaymentPlan.fromAllocOrders(allocDataResult.getAllocOrders());
    }

    /**
     * 准备批量支付计划（纯业务逻辑）
     * <p>
     * 根据分账数据结果，生成批量支付计划，包含：
     * <ul>
     *   <li>所有分账订单列表</li>
     *   <li>参与支付的合作方编码列表（去重）</li>
     *   <li>合并支付标识</li>
     * </ul>
     * </p>
     *
     * <p><b>业务规则：</b></p>
     * <ul>
     *   <li>批量支付场景：每个分账订单单独创建外部订单</li>
     *   <li>渠道查询：需要为所有参与的合作方批量查询支付渠道</li>
     *   <li>合作方去重：对参与支付的合作方编码进行去重</li>
     * </ul>
     *
     * @param allocDataResult 分账数据结果（包含分账订单和明细）
     * @return 批量支付计划（领域模型）
     */
    public MultiPaymentPlan prepareMultiPaymentPlan(AllocDataResultBo allocDataResult) {
        // 业务逻辑：根据分账订单列表创建批量支付计划
        // 包括：保留所有订单、提取合作方编码列表（去重）
        return MultiPaymentPlan.fromAllocOrders(allocDataResult.getAllocOrders());
    }
}
