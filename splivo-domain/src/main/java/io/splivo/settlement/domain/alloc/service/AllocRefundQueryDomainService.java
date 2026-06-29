package io.splivo.settlement.domain.alloc.service;

import java.math.BigDecimal;
import java.util.List;

import io.splivo.settlement.common.enums.BizTypeEnum;
import io.splivo.settlement.domain.alloc.bo.AllocRefundQueryBo;
import io.splivo.settlement.domain.alloc.bo.SourceOrderAllocRefundBo;
import io.splivo.settlement.domain.alloc.value.AllocOrderItem;
import io.splivo.settlement.domain.alloc.value.AllocRefund;
import io.splivo.settlement.domain.alloc.value.AllocRefundQuery;

import org.springframework.stereotype.Service;

/**
 * 分账退款查询领域服务
 * <p>
 * 职责：封装分账退款相关的业务逻辑
 * </p>
 *
 * @author Cyborg
 * @since 2025/10/28
 */
@Service
public class AllocRefundQueryDomainService {

    /**
     * 退款成功状态码
     */
    private static final Integer REFUND_STATUS_SUCCESS = 3;

    /**
     * 退款待处理状态码
     */
    private static final Integer REFUND_STATUS_PENDING = 1;

    /**
     * 退款处理中状态码
     */
    private static final Integer REFUND_STATUS_PROCESSING = 2;

    /**
     * 构建源订单分账退款统计信息
     * <p>
     * 根据分账明细和该明细下的所有退款记录，计算：
     * - 已退款金额（退款成功状态）
     * - 退款中金额（待处理+处理中状态）
     * - 可退款金额（分账金额-已退款-退款中）
     * </p>
     *
     * @param allocOrderItem 分账订单明细
     * @param refunds        该明细下的所有退款记录
     * @return 退款统计业务对象
     */
    public SourceOrderAllocRefundBo buildRefundStatistics(
            AllocOrderItem allocOrderItem,
            List<AllocRefund> refunds) {

        // 计算已退款金额（退款成功状态）
        BigDecimal refundedAmount = refunds.stream()
                .filter(refund -> REFUND_STATUS_SUCCESS.equals(refund.getRefundStatus()))
                .map(AllocRefund::getRefundAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 计算退款中金额（待处理 + 处理中状态）
        BigDecimal refundingAmount = refunds.stream()
                .filter(refund -> REFUND_STATUS_PENDING.equals(refund.getRefundStatus())
                        || REFUND_STATUS_PROCESSING.equals(refund.getRefundStatus()))
                .map(AllocRefund::getRefundAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 计算可退款金额
        BigDecimal availableRefundAmount = allocOrderItem.getAmount()
                .subtract(refundedAmount)
                .subtract(refundingAmount);

        return new SourceOrderAllocRefundBo(
                allocOrderItem.getAllocOrderItemCode(),
                allocOrderItem.getAllocOrderCode(),
                allocOrderItem.getAllocPartnerCode(),
                allocOrderItem.getAllocPartnerName(),
                allocOrderItem.getAcquiredPartnerCode(),
                allocOrderItem.getAcquiredPartnerName(),
                allocOrderItem.getAcquiredMerchantCode(),
                allocOrderItem.getAcquiredMerchantName(),
                allocOrderItem.getRatio(),
                allocOrderItem.getOrderAmount(),
                allocOrderItem.getAmount(),
                refundedAmount,
                refundingAmount,
                availableRefundAmount
        );
    }

    /**
     * 转换分账退款查询结果为业务对象
     * <p>
     * 处理业务类型枚举转换等业务逻辑
     * </p>
     *
     * @param query 查询值对象
     * @return 查询业务对象
     */
    public AllocRefundQueryBo toQueryBo(AllocRefundQuery query) {
        // 根据业务类型编码获取业务类型名称（这是业务逻辑）
        return new AllocRefundQueryBo(
                query.refundDate(),
                query.allocRefundCode(),
                query.refundAmount(),
                String.valueOf(query.bizType()),
                BizTypeEnum.getNameByCode(query.bizType()),
                query.bizName(),
                query.bizCode(),
                query.allocOrderCode(),
                query.allocOrderItemCode(),
                query.allocDateTime(),
                query.allocAmount(),
                query.sourcePartnerCode(),
                query.sourcePartnerName(),
                query.sourceOrderAmount(),
                query.allocPartnerName()
        );
    }

    /**
     * 批量转换分账退款查询结果
     *
     * @param queries 查询值对象列表
     * @return 查询业务对象列表
     */
    public List<AllocRefundQueryBo> toQueryBos(List<AllocRefundQuery> queries) {
        return queries.stream().map(this::toQueryBo).toList();
    }
}
