package io.splivo.settlement.app.alloc.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 分页查询分账规则列表DTO（应用层）
 * <p>
 * 用于应用层内部传递查询结果数据
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/24
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageQueryAllocRuleListDto {

    /**
     * 业务类型名称，如：联合追缴、包月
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
     * 分组编码，用于对分账规则进行分组管理
     */
    private String groupCode;

    /**
     * 支付发起方编码
     */
    private String initiatorPartnerCode;

    /**
     * 启用标志，0-禁用 1-启用
     */
    private Integer enableFlag;
}
