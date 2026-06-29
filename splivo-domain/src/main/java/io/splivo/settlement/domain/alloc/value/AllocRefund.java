package io.splivo.settlement.domain.alloc.value;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 分账退款领域对象
 *
 * @author Cyborg
 * @since 2025/10/28
 */
@Data
@Accessors(chain = true)
public class AllocRefund {

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 录入日期
     */
    private LocalDateTime inputDate;

    /**
     * 更新日期
     */
    private LocalDateTime updateDate;

    /**
     * 分账退款编码
     */
    private String allocRefundCode;

    /**
     * 分账订单编码
     */
    private String allocOrderCode;

    /**
     * 分账订单明细编码
     */
    private String allocOrderItemCode;

    /**
     * 分账伙伴编码
     */
    private String allocPartnerCode;

    /**
     * 合作方编码
     */
    private String partnerCode;

    /**
     * 业务类型
     */
    private Integer bizType;

    /**
     * 业务编码
     */
    private String bizCode;

    /**
     * 业务名称
     */
    private String bizName;

    /**
     * 退款日期
     */
    private LocalDateTime refundDate;

    /**
     * 退款金额
     */
    private BigDecimal refundAmount;

    /**
     * 退款状态：1-待处理，2-处理中，3-退款成功，4-已关闭，5-退款失败
     */
    private Integer refundStatus;

    /**
     * 备注(JSON格式)
     */
    private String remark;
}
