package io.splivo.settlement.infrastructure.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 分配订单实体类
 *
 * @author Cyborg
 * @since 2024-01-01
 */
@Data
@Accessors(chain = true)
@TableName("alloc_order")
public class AllocOrderPO {

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 录入日期
     */
    @TableField(value = "input_date", fill = FieldFill.INSERT)
    private LocalDateTime inputDate;

    /**
     * 更新日期
     */
    @TableField(value = "update_date", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateDate;

    /**
     * 分配订单编码
     */
    @TableField("alloc_order_code")
    private String allocOrderCode;

    /**
     * 分配规则编码
     */
    @TableField("alloc_rule_code")
    private String allocRuleCode;

    /**
     * 业务类型
     */
    @TableField("biz_type")
    private Integer bizType;

    /**
     * 业务编码
     */
    @TableField("biz_code")
    private String bizCode;

    /**
     * 业务名称
     */
    @TableField("biz_name")
    private String bizName;

    /**
     * 源订单批次号
     */
    @TableField("source_batch_code")
    private String sourceBatchCode;

    /**
     * 分配伙伴编码
     */
    @TableField("alloc_partner_code")
    private String allocPartnerCode;

    /**
     * 收款方公司编码（业主方）
     */
    @TableField("acquired_partner_code")
    private String acquiredPartnerCode;

    /**
     * 收款方商户编码（业主商户账户）
     */
    @TableField("acquired_merchant_code")
    private String acquiredMerchantCode;

    /**
     * 伙伴编码
     */
    @TableField("partner_code")
    private String partnerCode;

    /**
     * 外部订单编码
     */
    @TableField("out_order_code")
    private String outOrderCode;

    /**
     * 分配金额
     */
    @TableField("alloc_amount")
    private BigDecimal allocAmount;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 渠道订单日期
     */
    @TableField("channel_order_date")
    private LocalDateTime channelOrderDate;

    /**
     * 渠道交易号
     */
    @TableField("recharge_code")
    private String rechargeCode;

    /**
     * 渠道交易号
     */
    @TableField("channel_order_id")
    private String channelOrderId;

    /**
     * 订单备注(JSON格式)
     */
    @TableField("remark")
    private String remark;

    /**
     * 删除标志
     */
    @TableLogic(value = "0", delval = "1")
    @TableField(value = "delete_flag", fill = FieldFill.INSERT)
    private Integer deleteFlag;

} 