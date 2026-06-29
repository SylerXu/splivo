package io.splivo.settlement.infrastructure.entity;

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
 * 分配规则实体类
 *
 * @author Cyborg
 * @since 2024-01-01
 */
@Data
@Accessors(chain = true)
@TableName("alloc_rule")
public class AllocRulePO {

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
     * 规则编码
     */
    @TableField("rule_code")
    private String ruleCode;

    /**
     * 业务类型
     */
    @TableField("biz_type")
    private Integer bizType;

    /**
     * 业务名称
     */
    @TableField("biz_name")
    private String bizName;

    /**
     * 分配类型
     */
    @TableField("alloc_type")
    private Integer allocType;

    /**
     * 分组编码
     */
    @TableField("group_code")
    private String groupCode;

    /**
     * 发起方伙伴编码
     */
    @TableField("initiator_partner_code")
    private String initiatorPartnerCode;

    /**
     * 发起方伙伴名称
     */
    @TableField("initiator_partner_name")
    private String initiatorPartnerName;

    /**
     * 创建方伙伴编码
     */
    @TableField("create_partner_code")
    private String createPartnerCode;

    /**
     * 创建方伙伴名称
     */
    @TableField("create_partner_name")
    private String createPartnerName;

    /**
     * 支付来源方编码
     */
    @TableField("source_partner_code")
    private String sourcePartnerCode;

    /**
     * 支付来源方名称
     */
    @TableField("source_partner_name")
    private String sourcePartnerName;

    /**
     * 分账主体方编码
     */
    @TableField("alloc_partner_code")
    private String allocPartnerCode;

    /**
     * 分账主体方名称
     */
    @TableField("alloc_partner_name")
    private String allocPartnerName;

    /**
     * 业务编码
     */
    @TableField("biz_code")
    private String bizCode;

    /**
     * 规则配置(JSON格式)
     */
    @TableField("rule_config")
    private String ruleConfig;

    /**
     * 启用标志
     */
    @TableField(value = "enable_flag", fill = FieldFill.INSERT)
    private Integer enableFlag;

    /**
     * 删除标志
     */
    @TableLogic(value = "0", delval = "1")
    @TableField(value = "delete_flag", fill = FieldFill.INSERT)
    private Integer deleteFlag;

} 