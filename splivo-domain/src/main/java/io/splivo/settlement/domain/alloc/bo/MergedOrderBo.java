package io.splivo.settlement.domain.alloc.bo;

import java.math.BigDecimal;
import java.util.List;

import io.splivo.settlement.domain.alloc.value.AllocOrder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.collections4.IterableUtils;

/**
 * 合并订单业务对象
 * <p>
 * 用于单笔支付场景下，按收款方合并订单金额后的结果
 *
 * @author Cyborg
 * @since 2025/10/22
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MergedOrderBo {

    /**
     * 收款方编码（acquired_partner_code）
     */
    private String acquiredPartnerCode;

    /**
     * 合并后的总金额
     */
    private BigDecimal totalAmount;


    /**
     * 根据分账订单列表创建合并结果
     * <p>
     * 单笔支付场景下，所有分账订单的 acquired_partner_code 相同，
     * 方法将自动提取第一个订单的收款方编码并汇总金额。
     * </p>
     *
     * @param allocOrders 分账订单列表
     * @return 合并后的订单信息（MergedOrderBo）
     */
    public static MergedOrderBo mergeFromAllocOrders(List<AllocOrder> allocOrders) {

        // 获取收单方编码（单笔支付场景下所有订单相同）
        var acquiredPartnerCode = IterableUtils.first(allocOrders).getAcquiredPartnerCode();

        // 汇总订单总金额
        BigDecimal totalAmount = BigDecimal.ZERO;
        for (AllocOrder order : allocOrders) {
            totalAmount = totalAmount.add(order.getAllocAmount());
        }

        return MergedOrderBo.builder()
                .acquiredPartnerCode(acquiredPartnerCode)
                .totalAmount(totalAmount)
                .build();
    }
}