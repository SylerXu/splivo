package io.splivo.settlement.domain.alloc.context;

import java.math.BigDecimal;
import java.util.List;

import lombok.Getter;

/**
 * @author Cyborg
 * @since 2026/1/24 14:08
 */
@Getter
public class CreateAllocOrderContext {

    /**
     * 订单来源的批次编号
     */
    private final String sourceBatchCode;

    /**
     * 支付发起方编码
     */
    private final String initiatorPartnerCode;

    /**
     * 创建方编码
     */
    private final String createPartnerCode;

    /**
     * 分账入口编码
     */
    private final String allocEntryCode;

    /**
     * 业务类型
     * <p>
     * 例如：1-联合追缴，2-包月
     * </p>
     */
    private final Integer bizType;

    /**
     * 业务编码
     */
    private final String bizCode;

    /**
     * 源订单项列表
     */
    private final List<SourceOrderItem> sourceOrderItems;

    public CreateAllocOrderContext(String sourceBatchCode, String initiatorPartnerCode,
            String createPartnerCode, String allocEntryCode,
            Integer bizType, String bizCode, List<SourceOrderItem> sourceOrderItems) {
        this.sourceBatchCode = sourceBatchCode;
        this.initiatorPartnerCode = initiatorPartnerCode;
        this.createPartnerCode = createPartnerCode;
        this.allocEntryCode = allocEntryCode;
        this.bizType = bizType;
        this.bizCode = bizCode;
        this.sourceOrderItems = sourceOrderItems;
    }


    /**
     * 源订单项
     *
     * @param sourceOrderCode 订单来源方订单编号
     * @param sourcePartnerCode 源订单来源号（sourcePartnerCode）
     * @param orderAmount 订单金额，单位：元
     */
    public record SourceOrderItem(
            String sourceOrderCode,
            String sourcePartnerCode,
            BigDecimal orderAmount
    ) {
    }
}
