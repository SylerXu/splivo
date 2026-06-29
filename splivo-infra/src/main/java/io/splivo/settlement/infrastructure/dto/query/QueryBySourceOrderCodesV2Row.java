package io.splivo.settlement.infrastructure.dto.query;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 根据源订单编码列表查询分账明细结果（基础设施层DTO）
 * <p>
 * 用于封装Mapper查询结果
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QueryBySourceOrderCodesV2Row {

    /**
     * 分账时间
     */
    private LocalDateTime allocDateTime;

    /**
     * 分账订单明细编码
     */
    private String allocOrderItemCode;

    /**
     * 业务类型
     */
    private Integer bizType;

    /**
     * 分账金额
     */
    private BigDecimal allocAmount;

    /**
     * 订单金额
     */
    private BigDecimal orderAmount;

    /**
     * 分账主体方编码
     */
    private String allocPartnerCode;

    /**
     * 分账主体方名称
     */
    private String allocPartnerName;

    /**
     * 支付来源方编码
     */
    private String sourcePartnerCode;

    /**
     * 支付来源方名称
     */
    private String sourcePartnerName;

    /**
     * 来源订单编码
     */
    private String sourceOrderCode;

    /**
     * 收款方公司编码
     */
    private String acquiredPartnerCode;

    /**
     * 收款方公司名称
     */
    private String acquiredPartnerName;

    /**
     * 收款方商户编码
     */
    private String acquiredMerchantCode;

    /**
     * 收款方商户名称
     */
    private String acquiredMerchantName;

    /**
     * 分账订单编码
     */
    private String allocOrderCode;

    /**
     * 分账规则编码
     */
    private String allocRuleCode;

    /**
     * 备注（JSON格式）
     */
    private String remark;
}
