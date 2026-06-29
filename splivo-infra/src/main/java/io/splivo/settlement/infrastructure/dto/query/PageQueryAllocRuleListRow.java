package io.splivo.settlement.infrastructure.dto.query;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 分页查询分账规则列表结果（基础设施层）
 * <p>
 * 用于封装数据库查询结果，按groupCode和initiatorPartnerCode分组统计
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/24
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageQueryAllocRuleListRow {

    /**
     * 业务类型
     */
    private Integer bizType;

    /**
     * 业务类型名称
     */
    private String bizTypeName;

    /**
     * 支付发起方名称
     */
    private String initiatorPartnerName;

    /**
     * 订单来源方数量（去重统计）
     */
    private Integer sourcePartnerCount;

    /**
     * 创建时间（该分组下的最小创建时间）
     */
    private LocalDateTime inputDate;

    /**
     * 更新时间（该分组下的最大更新时间）
     */
    private LocalDateTime updateDate;

    /**
     * 分组编码
     */
    private String groupCode;

    /**
     * 支付发起方编码
     */
    private String initiatorPartnerCode;

    /**
     * 启用标志
     */
    private Integer enableFlag;
}
