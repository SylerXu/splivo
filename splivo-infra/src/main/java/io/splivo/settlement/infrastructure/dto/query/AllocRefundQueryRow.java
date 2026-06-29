package io.splivo.settlement.infrastructure.dto.query;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

/**
 * 分账退款查询结果
 * <p>
 * 基础设施层查询结果对象，用于接收MyBatis查询结果
 * </p>
 *
 * @author Cyborg
 * @since 2025/10/28
 */
@Data
public class AllocRefundQueryRow {

    /**
     * 退款日期
     */
    private LocalDateTime refundDate;

    /**
     * 分账退款编码
     */
    private String allocRefundCode;

    /**
     * 退款金额
     */
    private BigDecimal refundAmount;

    /**
     * 业务类型
     */
    private Integer bizType;

    /**
     * 业务名称
     */
    private String bizName;

    /**
     * 业务编码
     */
    private String bizCode;

    /**
     * 分账订单编码
     */
    private String allocOrderCode;

    /**
     * 分账明细编码
     */
    private String allocOrderItemCode;

    /**
     * 分账时间
     */
    private LocalDateTime allocDateTime;

    /**
     * 分账金额
     */
    private BigDecimal allocAmount;

    /**
     * 来源伙伴编码
     */
    private String sourcePartnerCode;

    /**
     * 来源伙伴名称
     */
    private String sourcePartnerName;

    /**
     * 源订单金额
     */
    private BigDecimal sourceOrderAmount;

    /**
     * 分账伙伴名称
     */
    private String allocPartnerName;
}
