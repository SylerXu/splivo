package io.splivo.settlement.infrastructure.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 分账退款实体类
 *
 * @author Cyborg
 * @since 2025/10/28
 */
@Data
@Accessors(chain = true)
@TableName("alloc_refund")
public class AllocRefundPO {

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
     * 分账退款编码
     */
    @TableField("alloc_refund_code")
    private String allocRefundCode;

    /**
     * 分账订单编码
     */
    @TableField("alloc_order_code")
    private String allocOrderCode;

    /**
     * 分账订单明细编码
     */
    @TableField("alloc_order_item_code")
    private String allocOrderItemCode;

    /**
     * 分账伙伴编码
     */
    @TableField("alloc_partner_code")
    private String allocPartnerCode;

    /**
     * 合作方编码
     */
    @TableField("partner_code")
    private String partnerCode;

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
     * 退款日期
     */
    @TableField("refund_date")
    private LocalDateTime refundDate;

    /**
     * 退款金额
     */
    @TableField("refund_amount")
    private BigDecimal refundAmount;

    /**
     * 退款状态：1-待处理，2-处理中，3-退款成功，4-已关闭，5-退款失败
     */
    @TableField("refund_status")
    private Integer refundStatus;

    /**
     * 备注(JSON格式)
     */
    @TableField("remark")
    private String remark;
}

