package io.splivo.settlement.domain.alloc.repository;

import java.time.LocalDateTime;
import java.util.List;

import io.splivo.settlement.common.core.PageParam;
import io.splivo.settlement.common.core.PageResult;
import io.splivo.settlement.domain.alloc.value.AllocOrderAggregateResult;
import io.splivo.settlement.domain.alloc.value.AllocOrderItem;
import io.splivo.settlement.domain.alloc.value.PageQueryAllocOrderItemQueryResult;
import io.splivo.settlement.domain.alloc.value.QueryBySourceOrderCodesV2QueryResult;

/**
 * 分账订单明细查询仓储接口（领域层定义）
 * <p>
 * 职责：提供分账订单明细的查询能力，遵循CQRS架构
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
public interface AllocOrderItemQueryRepository {

    /**
     * 分页查询分账订单明细V2（双维度查询）
     * <p>
     * 查询条件：(partner_code = ? OR alloc_partner_code = ?)
     * </p>
     *
     * @param partnerCode 合作方编码（必传）
     * @param allocPartnerCode 分账公司编码（可选）
     * @param allocOrderItemCode 分账明细单号（可选）
     * @param status 状态（可选）
     * @param sourcePartnerCode 支付来源方编码（可选）
     * @param allocTimeStart 分账时间开始（可选）
     * @param allocTimeEnd 分账时间结束（可选）
     * @param pageParam 分页参数
     * @return 分页查询结果
     */
    PageResult<PageQueryAllocOrderItemQueryResult> pageQueryAllocOrderItemV2(
            String partnerCode,
            String allocPartnerCode,
            String allocOrderItemCode,
            Integer status,
            String sourcePartnerCode,
            LocalDateTime allocTimeStart,
            LocalDateTime allocTimeEnd,
            PageParam pageParam
    );

    /**
     * 聚合查询分账订单明细V2（统计count和totalAmount）
     *
     * @param partnerCode 公司编码（必填）
     * @param allocPartnerCode 分账公司编码（可选）
     * @param allocOrderItemCode 分账明细单号（可选）
     * @param status 状态（可选）
     * @param sourcePartnerCode 支付来源方编码（可选）
     * @param allocTimeStart 分账时间开始（可选）
     * @param allocTimeEnd 分账时间结束（可选）
     * @return 聚合结果，包含count和totalAmount
     */
    AllocOrderAggregateResult selectAggregateAllocOrderItemV2(
            String partnerCode,
            String allocPartnerCode,
            String allocOrderItemCode,
            Integer status,
            String sourcePartnerCode,
            LocalDateTime allocTimeStart,
            LocalDateTime allocTimeEnd
    );

    /**
     * 按分账订单号查询明细
     * <p>
     * 根据分账订单编码查询该订单下的所有分账明细信息
     * </p>
     *
     * @param allocOrderCode 分账订单编码
     * @return 分账明细列表
     */
    List<AllocOrderItem> queryByAllocOrderCode(String allocOrderCode);

    /**
     * 根据源订单编码列表分页查询分账明细V2
     * <p>
     * 查询条件：partner_code = partnerCode AND source_order_code IN (sourceOrderCodeList) AND delete_flag = 0
     * 按 input_date DESC 排序
     * </p>
     *
     * @param partnerCode 合作方编码（必传）
     * @param sourceOrderCodeList 源订单编码列表（必传）
     * @param status 状态（可选）
     * @param pageParam 分页参数
     * @return 分页查询结果
     */
    PageResult<QueryBySourceOrderCodesV2QueryResult> pageQueryBySourceOrderCodesV2(
            String partnerCode,
            List<String> sourceOrderCodeList,
            Integer status,
            PageParam pageParam
    );
}
