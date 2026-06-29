package io.splivo.settlement.domain.rule.value;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 分页查询分账规则列表查询结果（领域层值对象）
 * <p>
 * 用于封装查询结果，按groupCode和initiatorPartnerCode分组统计
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/24
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageQueryAllocRuleListQueryResult {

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
