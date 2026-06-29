package io.splivo.settlement.domain.alloc.value;

import java.time.LocalDateTime;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author Cyborg
 * @since 2026/1/24 13:56
 */
@Data
@Accessors(chain = true)
public class AllocRule {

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
     * 规则编码
     */
    private String ruleCode;

    /**
     * 业务类型
     */
    private Integer bizType;

    /**
     * 业务名称
     */
    private String bizName;

    /**
     * 分配类型
     */
    private Integer allocType;

    /**
     * 分组编码
     */
    private String groupCode;

    /**
     * 发起方伙伴编码
     */
    private String initiatorPartnerCode;

    /**
     * 发起方伙伴名称
     */
    private String initiatorPartnerName;

    /**
     * 创建方伙伴编码
     */
    private String createPartnerCode;

    /**
     * 创建方伙伴名称
     */
    private String createPartnerName;

    /**
     * 支付来源方编码
     */
    private String sourcePartnerCode;

    /**
     * 支付来源方名称
     */
    private String sourcePartnerName;

    /**
     * 分账主体方编码
     */
    private String allocPartnerCode;

    /**
     * 分账主体方名称
     */
    private String allocPartnerName;

    /**
     * 业务编码
     */
    private String bizCode;

    /**
     * 规则配置(JSON格式)
     */
    private String ruleConfig;

    /**
     * 启用标志
     */
    private Integer enableFlag;

    /**
     * 删除标志
     */
    private Integer deleteFlag;
}
