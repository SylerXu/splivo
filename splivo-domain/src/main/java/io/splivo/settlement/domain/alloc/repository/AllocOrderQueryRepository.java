package io.splivo.settlement.domain.alloc.repository;

import java.time.LocalDateTime;

import io.splivo.settlement.common.core.PageParam;
import io.splivo.settlement.common.core.PageResult;
import io.splivo.settlement.domain.alloc.value.AllocOrderAggregateResult;
import io.splivo.settlement.domain.alloc.value.PageQueryAllocOrderQueryResult;

/**
 * 分账订单查询仓储接口（领域层定义）
 * <p>
 * 职责：提供分账订单的查询能力，遵循CQRS架构
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
public interface AllocOrderQueryRepository {

    /**
     * 分页查询分账订单V2（双维度查询）
     * <p>
     * 查询条件：(partner_code = ? OR alloc_partner_code = ?)
     * </p>
     *
     * @param partnerCode 合作方编码（必传）
     * @param allocPartnerCode 分账主体方编码（可选）
     * @param allocOrderCode 分账订单编码（可选）
     * @param status 分账状态（可选）
     * @param allocTimeStart 分账时间开始（可选）
     * @param allocTimeEnd 分账时间结束（可选）
     * @param pageParam 分页参数
     * @return 分页查询结果
     */
    PageResult<PageQueryAllocOrderQueryResult> pageQueryAllocOrderV2(
            String partnerCode,
            String allocPartnerCode,
            String allocOrderCode,
            Integer status,
            LocalDateTime allocTimeStart,
            LocalDateTime allocTimeEnd,
            PageParam pageParam
    );

    /**
     * 聚合查询分账订单V2（统计count和totalAmount）
     *
     * @param partnerCode 公司编码（必填）
     * @param allocPartnerCode 分账主体方编码（可选）
     * @param allocOrderCode 分账订单编码（可选）
     * @param status 分账状态（可选）
     * @param allocTimeStart 分账时间开始（可选）
     * @param allocTimeEnd 分账时间结束（可选）
     * @return 聚合结果，包含count和totalAmount
     */
    AllocOrderAggregateResult selectAggregateAllocOrderV2(
            String partnerCode,
            String allocPartnerCode,
            String allocOrderCode,
            Integer status,
            LocalDateTime allocTimeStart,
            LocalDateTime allocTimeEnd
    );
}
