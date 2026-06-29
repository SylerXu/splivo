package io.splivo.settlement.infrastructure.mapper.logic.query;

import java.time.LocalDateTime;
import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.splivo.settlement.domain.alloc.value.AllocOrderAggregateResult;
import io.splivo.settlement.domain.alloc.value.PageQueryAllocOrderItemQueryResult;
import io.splivo.settlement.domain.alloc.value.QueryBySourceOrderCodesV2QueryResult;
import io.splivo.settlement.infrastructure.entity.AllocOrderItemPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 分配订单项查询Mapper接口
 * <p>
 * 遵循CQRS架构，专门用于查询操作（只读）
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Mapper
public interface AllocOrderItemLogicQueryMapper extends BaseMapper<AllocOrderItemPO> {

    /**
     * 分页查询分账订单明细V2（双维度查询）
     * <p>
     * 查询条件：(partner_code = ? OR alloc_partner_code = ?)
     *
     * @param page 分页参数
     * @param partnerCode 合作方编码（必传）
     * @param allocPartnerCode 分账公司编码（可选）
     * @param allocOrderItemCode 分账明细单号（可选）
     * @param status 状态（可选）
     * @param sourcePartnerCode 支付来源方编码（可选）
     * @param allocTimeStart 分账时间开始（可选）
     * @param allocTimeEnd 分账时间结束（可选）
     * @return 分页结果
     */
    @Select("""
            <script>
            SELECT
                item.input_date AS allocDateTime,
                item.alloc_order_item_code AS allocOrderItemCode,
                item.biz_type AS bizType,
                item.amount AS allocAmount,
                item.order_amount AS orderAmount,
                item.alloc_partner_code AS allocPartnerCode,
                item.alloc_partner_name AS allocPartnerName,
                item.source_partner_code AS sourcePartnerCode,
                item.source_partner_name AS sourcePartnerName,
                item.source_order_code AS sourceOrderCode,
                item.acquired_partner_code AS acquiredPartnerCode,
                item.acquired_partner_name AS acquiredPartnerName,
                item.acquired_merchant_code AS acquiredMerchantCode,
                item.acquired_merchant_name AS acquiredMerchantName,
                item.alloc_order_code AS allocOrderCode,
                item.alloc_rule_code AS allocRuleCode,
                item.remark AS remark
            FROM alloc_order_item item
            WHERE item.delete_flag = 0
              AND (item.partner_code = #{partnerCode} OR item.alloc_partner_code = #{partnerCode})
            <if test="allocPartnerCode != null and allocPartnerCode != ''">
              AND item.alloc_partner_code = #{allocPartnerCode}
            </if>
            <if test="allocOrderItemCode != null and allocOrderItemCode != ''">
              AND item.alloc_order_item_code = #{allocOrderItemCode}
            </if>
            <if test="status != null">
              AND item.status = #{status}
            </if>
            <if test="sourcePartnerCode != null and sourcePartnerCode != ''">
              AND item.source_partner_code = #{sourcePartnerCode}
            </if>
            <if test="allocTimeStart != null">
              AND item.input_date &gt;= #{allocTimeStart}
            </if>
            <if test="allocTimeEnd != null">
              AND item.input_date &lt;= #{allocTimeEnd}
            </if>
            ORDER BY item.input_date DESC
            </script>
            """)
    IPage<PageQueryAllocOrderItemQueryResult> selectPageAllocOrderItemV2(
            Page<PageQueryAllocOrderItemQueryResult> page,
            @Param("partnerCode") String partnerCode,
            @Param("allocPartnerCode") String allocPartnerCode,
            @Param("allocOrderItemCode") String allocOrderItemCode,
            @Param("status") Integer status,
            @Param("sourcePartnerCode") String sourcePartnerCode,
            @Param("allocTimeStart") LocalDateTime allocTimeStart,
            @Param("allocTimeEnd") LocalDateTime allocTimeEnd);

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
    @Select("""
            <script>
            SELECT
            	COUNT(*) AS count,
            	COALESCE(SUM(item.amount), 0) AS totalAmount
            FROM alloc_order_item item
            WHERE item.delete_flag = 0
              AND (item.partner_code = #{partnerCode} OR item.alloc_partner_code = #{partnerCode})
            <if test="allocPartnerCode != null and allocPartnerCode != ''">
              AND item.alloc_partner_code = #{allocPartnerCode}
            </if>
            <if test="allocOrderItemCode != null and allocOrderItemCode != ''">
              AND item.alloc_order_item_code = #{allocOrderItemCode}
            </if>
            <if test="status != null">
              AND item.status = #{status}
            </if>
            <if test="sourcePartnerCode != null and sourcePartnerCode != ''">
              AND item.source_partner_code = #{sourcePartnerCode}
            </if>
            <if test="allocTimeStart != null">
              AND item.input_date &gt;= #{allocTimeStart}
            </if>
            <if test="allocTimeEnd != null">
              AND item.input_date &lt;= #{allocTimeEnd}
            </if>
            </script>
            """)
    AllocOrderAggregateResult selectAggregateAllocOrderItemV2(
            @Param("partnerCode") String partnerCode,
            @Param("allocPartnerCode") String allocPartnerCode,
            @Param("allocOrderItemCode") String allocOrderItemCode,
            @Param("status") Integer status,
            @Param("sourcePartnerCode") String sourcePartnerCode,
            @Param("allocTimeStart") LocalDateTime allocTimeStart,
            @Param("allocTimeEnd") LocalDateTime allocTimeEnd);

    /**
     * 根据源订单编码列表分页查询分账明细V2
     * <p>
     * 查询条件：partner_code = partnerCode AND source_order_code IN (sourceOrderCodeList) AND delete_flag = 0
     * 按 input_date DESC 排序
     * </p>
     *
     * @param page 分页参数
     * @param partnerCode 合作方编码（必传）
     * @param sourceOrderCodeList 源订单编码列表（必传）
     * @param status 状态（可选）
     * @return 分页结果
     */
    @Select("""
            <script>
            SELECT
                item.input_date AS allocDateTime,
                item.alloc_order_item_code AS allocOrderItemCode,
                item.biz_type AS bizType,
                item.amount AS allocAmount,
                item.order_amount AS orderAmount,
                item.alloc_partner_code AS allocPartnerCode,
                item.alloc_partner_name AS allocPartnerName,
                item.source_partner_code AS sourcePartnerCode,
                item.source_partner_name AS sourcePartnerName,
                item.source_order_code AS sourceOrderCode,
                item.acquired_partner_code AS acquiredPartnerCode,
                item.acquired_partner_name AS acquiredPartnerName,
                item.acquired_merchant_code AS acquiredMerchantCode,
                item.acquired_merchant_name AS acquiredMerchantName,
                item.alloc_order_code AS allocOrderCode,
                item.alloc_rule_code AS allocRuleCode,
                item.remark AS remark
            FROM alloc_order_item item
            WHERE item.delete_flag = 0
              AND item.partner_code = #{partnerCode}
              AND item.source_order_code IN
            <foreach collection="sourceOrderCodeList" item="code" open="(" separator="," close=")">
                #{code}
            </foreach>
            <if test="status != null">
              AND item.status = #{status}
            </if>
            ORDER BY item.input_date DESC
            </script>
            """)
    IPage<QueryBySourceOrderCodesV2QueryResult> selectPageBySourceOrderCodesV2(
            Page<QueryBySourceOrderCodesV2QueryResult> page,
            @Param("partnerCode") String partnerCode,
            @Param("sourceOrderCodeList") List<String> sourceOrderCodeList,
            @Param("status") Integer status);
}
