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
 * 分账入口到支付发起主体的路由表实体类
 *
 * @author Cyborg
 * @since 2024-01-01
 */
@Data
@Accessors(chain = true)
@TableName("alloc_entry_route")
public class AllocEntryRoutePO {

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 创建时间
     */
    @TableField(value = "input_date", fill = FieldFill.INSERT)
    private LocalDateTime inputDate;

    /**
     * 更新时间
     */
    @TableField(value = "update_date", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateDate;

    /**
     * 用户触达入口编码，如 PARK、ETC、MP、MINI_APP、SMS、API
     * {@link io.splivo.settlement.common.enums.AllocEntryRouteEntryCodeEnum}
     */
    @TableField("entry_code")
    private String entryCode;

    /**
     * 规则归属方/平台方编码
     */
    @TableField("create_partner_code")
    private String createPartnerCode;

    /**
     * 业务类型
     */
    @TableField("biz_type")
    private Integer bizType;

    /**
     * 业务子编码
     */
    @TableField("biz_code")
    private String bizCode;

    /**
     * 支付发起主体编码
     */
    @TableField("initiator_partner_code")
    private String initiatorPartnerCode;

    /**
     * 支付发起主体名称
     */
    @TableField("initiator_partner_name")
    private String initiatorPartnerName;

    /**
     * 删除标识:0正常,1删除
     */
    @TableLogic(value = "0", delval = "1")
    @TableField(value = "delete_flag", fill = FieldFill.INSERT)
    private Integer deleteFlag;

    /**
     * 路由扩展信息（灰度、条件、标签等）(JSON格式)
     */
    @TableField("route_ext")
    private String routeExt;

}
