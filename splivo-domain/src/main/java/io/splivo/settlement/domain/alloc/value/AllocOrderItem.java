package io.splivo.settlement.domain.alloc.value;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import io.splivo.settlement.domain.alloc.bo.AllocRuleWithFirstItemBo;
import io.splivo.settlement.domain.alloc.context.CreateAllocOrderContext;
import io.splivo.settlement.domain.alloc.strategy.AllocOrderItemCodeGenerator;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author Cyborg
 * @since 2026/1/24 13:56
 */
@Data
@Accessors(chain = true)
public class AllocOrderItem {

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
     * 分配订单编码（关联alloc_order表的alloc_order_code字符串字段）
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
     * 分配订单明细编码（唯一编号）
     */
    private String allocOrderItemCode;

    /**
     * 分配伙伴编码
     */
    private String allocPartnerCode;

    /**
     * 收款方公司编码（业主方）
     */
    private String acquiredPartnerCode;

    /**
     * 收款方公司名称（业主方）
     */
    private String acquiredPartnerName;

    /**
     * 收款方商户编码（业主商户账户）
     */
    private String acquiredMerchantCode;

    /**
     * 收款方商户名称（业主商户账户）
     */
    private String acquiredMerchantName;

    /**
     * 分配伙伴名称
     */
    private String allocPartnerName;

    /**
     * 来源订单编码
     */
    private String sourceOrderCode;

    /**
     * 来源伙伴编码
     */
    private String sourcePartnerCode;

    /**
     * 来源伙伴名称
     */
    private String sourcePartnerName;

    /**
     * 合作方编码
     */
    private String partnerCode;

    /**
     * 比例
     */
    private BigDecimal ratio;

    /**
     * 金额
     */
    private BigDecimal amount;

    /**
     * 订单金额
     */
    private BigDecimal orderAmount;

    /**
     * 备注(JSON格式)
     */
    private String remark;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 删除标志
     */
    private Integer deleteFlag;

    /**
     * 从分账规则、订单项和分账金额构造明细记录
     */
    public static AllocOrderItem from(
            CreateAllocOrderContext.SourceOrderItem orderItem,
            AllocRuleWithFirstItemBo allocRuleWithFirstItemBo,
            BigDecimal allocAmount,
            LocalDateTime splitTime,
            AllocOrderItemCodeGenerator codeGenerator) {

        var allocRule = allocRuleWithFirstItemBo.getAllocRule();
        var ruleItem = allocRuleWithFirstItemBo.getFirstItem();

        return new AllocOrderItem()
                // 系统字段
                .setAllocOrderItemCode(codeGenerator.generate())
                .setInputDate(splitTime)
                .setUpdateDate(splitTime)
                .setStatus(0)
                .setDeleteFlag(0)

                // 业务类型
                .setBizType(allocRule.getBizType())
                .setBizCode(allocRule.getBizCode())
                .setBizName(allocRule.getBizName())

                // 规则信息
                .setAllocRuleCode(allocRule.getRuleCode())

                // 来源方信息
                .setSourceOrderCode(orderItem.sourceOrderCode())
                .setSourcePartnerCode(orderItem.sourcePartnerCode())
                .setSourcePartnerName(allocRule.getSourcePartnerName())

                // 分账方信息
                .setAllocPartnerCode(allocRule.getAllocPartnerCode())
                .setAllocPartnerName(allocRule.getAllocPartnerName())

                // 创建方信息
                .setPartnerCode(allocRule.getCreatePartnerCode())

                // 收款方信息
                .setAcquiredPartnerCode(ruleItem.getAcquiredPartnerCode())
                .setAcquiredPartnerName(ruleItem.getAcquiredPartnerName())

                // 金额信息
                .setOrderAmount(orderItem.orderAmount())
                .setRatio(ruleItem.getAllocRatio())
                .setAmount(allocAmount);
    }
}
