package io.splivo.settlement.infrastructure.dto.query;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Getter;

/**
 * 分账规则查询结果（基础设施层查询结果）
 * <p>
 * 用于仓库查询操作的返回结果，隔离数据库实体变更的影响
 * 此对象属于基础设施层，用于基础设施层内部的数据转换
 * </p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Getter
@Builder
public final class AllocRuleQueryRow {

    /**
     * 主键ID
     */
    private final Long id;

    /**
     * 录入日期
     */
    private final LocalDateTime inputDate;

    /**
     * 更新日期
     */
    private final LocalDateTime updateDate;

    /**
     * 规则编码
     */
    private final String ruleCode;

    /**
     * 业务类型
     */
    private final Integer bizType;

    /**
     * 业务名称
     */
    private final String bizName;

    /**
     * 分配类型
     */
    private final Integer allocType;

    /**
     * 分组编码
     */
    private final String groupCode;

    /**
     * 发起方伙伴编码
     */
    private final String initiatorPartnerCode;

    /**
     * 发起方伙伴名称
     */
    private final String initiatorPartnerName;

    /**
     * 创建方伙伴编码
     */
    private final String createPartnerCode;

    /**
     * 创建方伙伴名称
     */
    private final String createPartnerName;

    /**
     * 支付来源方编码
     */
    private final String sourcePartnerCode;

    /**
     * 支付来源方名称
     */
    private final String sourcePartnerName;

    /**
     * 分账主体方编码
     */
    private final String allocPartnerCode;

    /**
     * 分账主体方名称
     */
    private final String allocPartnerName;

    /**
     * 业务编码
     */
    private final String bizCode;

    /**
     * 规则配置(JSON格式)
     */
    private final String ruleConfig;

    /**
     * 启用标志
     */
    private final Integer enableFlag;

    /**
     * 删除标志
     */
    private final Integer deleteFlag;
}
