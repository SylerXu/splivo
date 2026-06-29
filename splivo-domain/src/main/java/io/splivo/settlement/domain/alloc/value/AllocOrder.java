package io.splivo.settlement.domain.alloc.value;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import io.splivo.settlement.common.enums.AllocOrderStatusEnum;
import io.splivo.settlement.common.enums.DeleteFlagEnum;
import io.splivo.settlement.common.util.UUIDUtils;
import io.splivo.settlement.domain.alloc.bo.AllocOrderRemarkBo;
import io.splivo.settlement.domain.alloc.context.CreateAllocOrderContext;
import lombok.Data;
import lombok.experimental.Accessors;
import org.apache.commons.collections4.IterableUtils;

/**
 * 分账订单领域对象
 *
 * @author Cyborg
 * @since 2026/1/24 13:56
 */
@Data
@Accessors(chain = true)
public class AllocOrder {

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

    /**
     * 从分账规则列表和明细列表构造分账订单
     * <p>
     * 总金额通过明细列表累加得出，remark 由规则列表和首个明细生成
     * </p>
     */
    public static AllocOrder from(
            CreateAllocOrderContext command,
            List<AllocRule> matchingRuleList,
            List<AllocOrderItem> items) {

        var matchingRule = IterableUtils.first(matchingRuleList);
        var firstItem = IterableUtils.first(items);
        var now = LocalDateTime.now();

        // 累加明细金额（避免浮点误差，先转分再转元）
        long totalCents = 0L;
        for (var item : items) {
            totalCents += item.getAmount().movePointRight(2).longValue();
        }

        return new AllocOrder()
                .setAllocOrderCode(UUIDUtils.createByTimestamp())
                .setInputDate(now)
                .setUpdateDate(now)
                .setStatus(AllocOrderStatusEnum.PROCESSING.getStatusCode())
                .setDeleteFlag(DeleteFlagEnum.NOT_DELETED.getCode())
                .setBizType(matchingRule.getBizType())
                .setBizCode(matchingRule.getBizCode())
                .setBizName(matchingRule.getBizName())
                .setAllocRuleCode(matchingRule.getRuleCode())
                .setAllocPartnerCode(matchingRule.getAllocPartnerCode())
                .setPartnerCode(matchingRule.getCreatePartnerCode())
                .setSourceBatchCode(command.getSourceBatchCode())
                .setAllocAmount(BigDecimal.valueOf(totalCents, 2))
                .setAcquiredPartnerCode(firstItem.getAcquiredPartnerCode())
                .setRemark(AllocOrderRemarkBo.from(matchingRuleList, firstItem).toJson());
    }
}
