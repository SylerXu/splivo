package io.splivo.settlement.domain.alloc.value;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 分账退款查询值对象
 * <p>
 * 领域层值对象，用于封装分账退款查询的原始数据
 * </p>
 *
 * @param refundDate         退款日期
 * @param allocRefundCode    分账退款编码
 * @param refundAmount       退款金额
 * @param bizType            业务类型编码
 * @param bizName            业务名称
 * @param bizCode            业务编码
 * @param allocOrderCode     分账订单编码
 * @param allocOrderItemCode 分账明细编码
 * @param allocDateTime      分账时间
 * @param allocAmount        分账金额
 * @param sourcePartnerCode  来源伙伴编码
 * @param sourcePartnerName  来源伙伴名称
 * @param sourceOrderAmount  源订单金额
 * @param allocPartnerName   分账伙伴名称
 * @author Cyborg
 * @since 2025/10/28
 */
public record AllocRefundQuery(
        LocalDateTime refundDate,
        String allocRefundCode,
        BigDecimal refundAmount,
        Integer bizType,
        String bizName,
        String bizCode,
        String allocOrderCode,
        String allocOrderItemCode,
        LocalDateTime allocDateTime,
        BigDecimal allocAmount,
        String sourcePartnerCode,
        String sourcePartnerName,
        BigDecimal sourceOrderAmount,
        String allocPartnerName) {
}
