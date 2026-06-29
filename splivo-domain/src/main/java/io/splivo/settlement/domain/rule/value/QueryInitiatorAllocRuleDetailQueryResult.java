package io.splivo.settlement.domain.rule.value;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 查询支付发起方分账规则详情查询结果（领域层值对象）
 * <p>
 * 用于封装根据groupCode和initiatorPartnerCode查询分账规则的结果
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QueryInitiatorAllocRuleDetailQueryResult {

    /**
     * 规则主键
     */
    private Long id;

    /**
     * 创建时间
     */
    private LocalDateTime inputDate;

    /**
     * 更新时间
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
     * 分账类型
     */
    private Integer allocType;

    /**
     * 规则组编码
     */
    private String groupCode;

    /**
     * 支付发起方编码
     */
    private String initiatorPartnerCode;

    /**
     * 支付发起方名称
     */
    private String initiatorPartnerName;

    /**
     * 分账规则创建方编码
     */
    private String createPartnerCode;

    /**
     * 分账规则创建方名称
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
     * 业务关联编码
     */
    private String bizCode;

    /**
     * 规则配置(JSON格式)
     */
    private String ruleConfig;

    /**
     * 启用标识
     */
    private Integer enableFlag;

    /**
     * 删除标识
     */
    private Integer deleteFlag;
}
