package io.splivo.settlement.infrastructure.mapper.logic.query;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.splivo.settlement.domain.alloc.value.AllocOrderAggregateResult;
import io.splivo.settlement.infrastructure.dto.query.PageQueryAllocOrderInfraRow;
import io.splivo.settlement.infrastructure.entity.AllocOrderPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 分配订单查询Mapper接口
 * <p>
 * 遵循CQRS架构，专门用于查询操作（只读）
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Mapper
public interface AllocOrderLogicQueryMapper extends BaseMapper<AllocOrderPO> {

    /**
     * 分页查询分账订单V2（双维度查询）
     * <p>
     * 查询条件：(partner_code = ? OR alloc_partner_code = ?)
     *
     * @param page 分页参数
     * @param partnerCode 公司编码（必填）
     * @param allocPartnerCode 分账主体方编码（可选）
     * @param allocOrderCode 分账订单编码（可选）
     * @param status 分账状态（可选）
     * @param allocTimeStart 分账时间开始（可选）
     * @param allocTimeEnd 分账时间结束（可选）
     * @return 分页结果
     */
    @Select("""
            <script>
            SELECT
            	ao.channel_order_date AS channelOrderDate,
            	ao.alloc_order_code AS allocOrderCode,
            	ao.acquired_partner_code AS acquiredPartnerCode,
            	ao.acquired_merchant_code AS acquiredMerchantCode,
            	ao.alloc_amount AS allocAmount,
            	ao.channel_order_id AS channelOrderId,
            	ao.recharge_code AS rechargeCode,
            	ao.source_batch_code AS sourceBatchOrderCode,
            	ao.alloc_partner_code AS allocPartnerCode,
            	ao.remark AS remark
            FROM alloc_order ao
            WHERE ao.delete_flag = 0
              AND (ao.partner_code = #{partnerCode} OR ao.alloc_partner_code = #{partnerCode})
            <if test="allocPartnerCode != null and allocPartnerCode != ''">
              AND ao.alloc_partner_code = #{allocPartnerCode}
            </if>
            <if test="allocOrderCode != null and allocOrderCode != ''">
              AND ao.alloc_order_code = #{allocOrderCode}
            </if>
            <if test="status != null">
              AND ao.status = #{status}
            </if>
            <if test="allocTimeStart != null">
              AND ao.channel_order_date &gt;= #{allocTimeStart}
            </if>
            <if test="allocTimeEnd != null">
              AND ao.channel_order_date &lt;= #{allocTimeEnd}
            </if>
            ORDER BY ao.channel_order_date DESC
            </script>
            """)
    IPage<PageQueryAllocOrderInfraRow> selectPageAllocOrderV2(
            Page<PageQueryAllocOrderInfraRow> page,
            @Param("partnerCode") String partnerCode,
            @Param("allocPartnerCode") String allocPartnerCode,
            @Param("allocOrderCode") String allocOrderCode,
            @Param("status") Integer status,
            @Param("allocTimeStart") LocalDateTime allocTimeStart,
            @Param("allocTimeEnd") LocalDateTime allocTimeEnd);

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
    @Select("""
            <script>
            SELECT
            	COUNT(*) AS count,
            	COALESCE(SUM(ao.alloc_amount), 0) AS totalAmount
            FROM alloc_order ao
            WHERE ao.delete_flag = 0
              AND (ao.partner_code = #{partnerCode} OR ao.alloc_partner_code = #{partnerCode})
            <if test="allocPartnerCode != null and allocPartnerCode != ''">
              AND ao.alloc_partner_code = #{allocPartnerCode}
            </if>
            <if test="allocOrderCode != null and allocOrderCode != ''">
              AND ao.alloc_order_code = #{allocOrderCode}
            </if>
            <if test="status != null">
              AND ao.status = #{status}
            </if>
            <if test="allocTimeStart != null">
              AND ao.channel_order_date &gt;= #{allocTimeStart}
            </if>
            <if test="allocTimeEnd != null">
              AND ao.channel_order_date &lt;= #{allocTimeEnd}
            </if>
            </script>
            """)
    AllocOrderAggregateResult selectAggregateAllocOrderV2(
            @Param("partnerCode") String partnerCode,
            @Param("allocPartnerCode") String allocPartnerCode,
            @Param("allocOrderCode") String allocOrderCode,
            @Param("status") Integer status,
            @Param("allocTimeStart") LocalDateTime allocTimeStart,
            @Param("allocTimeEnd") LocalDateTime allocTimeEnd);
}
