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
 * 分配订单项实体类
 *
 * @author Cyborg
 * @since 2024-01-01
 */
@Data
@Accessors(chain = true)
@TableName("alloc_order_item")
public class AllocOrderItemPO {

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
     * 分配订单编码（关联alloc_order表的alloc_order_code字符串字段）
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
     * 分配订单明细编码（唯一编号）
     */
    @TableField("alloc_order_item_code")
    private String allocOrderItemCode;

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
     * 收款方公司名称（业主方）
     */
    @TableField("acquired_partner_name")
    private String acquiredPartnerName;

    /**
     * 收款方商户编码（业主商户账户）
     */
    @TableField("acquired_merchant_code")
    private String acquiredMerchantCode;

    /**
     * 收款方商户名称（业主商户账户）
     */
    @TableField("acquired_merchant_name")
    private String acquiredMerchantName;

    /**
     * 分配伙伴名称
     */
    @TableField("alloc_partner_name")
    private String allocPartnerName;

    /**
     * 来源订单编码
     */
    @TableField("source_order_code")
    private String sourceOrderCode;

    /**
     * 来源伙伴编码
     */
    @TableField("source_partner_code")
    private String sourcePartnerCode;

    /**
     * 来源伙伴名称
     */
    @TableField("source_partner_name")
    private String sourcePartnerName;

    /**
     * 合作方编码
     */
    @TableField("partner_code")
    private String partnerCode;

    /**
     * 比例
     */
    @TableField("ratio")
    private BigDecimal ratio;

    /**
     * 金额
     */
    @TableField("amount")
    private BigDecimal amount;

    /**
     * 订单金额
     */
    @TableField("order_amount")
    private BigDecimal orderAmount;

    /**
     * 备注(JSON格式)
     */
    @TableField("remark")
    private String remark;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 删除标志
     */
    @TableLogic(value = "0", delval = "1")
    @TableField(value = "delete_flag", fill = FieldFill.INSERT)
    private Integer deleteFlag;

} 