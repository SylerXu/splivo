package io.splivo.settlement.app.payment.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author Cyborg
 * @since 2026/1/23 17:54
 */
@Data
@Accessors(chain = true)
public class AllocOrderDto {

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
     * 分配订单编码
     */
    private String allocOrderCode;

    /**
     * 分配规则编码
     */
    private String allocRuleCode;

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
     * 源订单批次号
     */
    private String sourceBatchCode;

    /**
     * 分配伙伴编码
     */
    private String allocPartnerCode;

    /**
     * 收款方公司编码（业主方）
     */
    private String acquiredPartnerCode;

    /**
     * 收款方商户编码（业主商户账户）
     */
    private String acquiredMerchantCode;

    /**
     * 伙伴编码
     */
    private String partnerCode;

    /**
     * 外部订单编码
     */
    private String outOrderCode;

    /**
     * 分配金额
     */
    private BigDecimal allocAmount;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 渠道订单日期
     */
    private LocalDateTime channelOrderDate;

    /**
     * 渠道交易号
     */
    private String rechargeCode;

    /**
     * 渠道交易号
     */
    private String channelOrderId;

    /**
     * 订单备注(JSON格式)
     */
    private String remark;

    /**
     * 删除标志
     */
    private Integer deleteFlag;
}
