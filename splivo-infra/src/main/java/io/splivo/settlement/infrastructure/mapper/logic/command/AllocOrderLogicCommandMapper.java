package io.splivo.settlement.infrastructure.mapper.logic.command;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import io.splivo.settlement.infrastructure.entity.AllocOrderPO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 分配订单Mapper接口
 *
 * @author Cyborg
 * @since 2024-01-01
 */
@Mapper
public interface AllocOrderLogicCommandMapper extends BaseMapper<AllocOrderPO> {

    /**
     * 批量插入分账订单
     *
     * @param allocOrderPOS 分账订单列表
     * @return 插入成功的记录数
     */
    @Insert("""
            <script>
            INSERT INTO alloc_order (
            	input_date, update_date, alloc_order_code, alloc_rule_code, biz_type, biz_code, biz_name,
                source_batch_code, alloc_partner_code, acquired_partner_code, acquired_merchant_code,
                partner_code, out_order_code, recharge_code, channel_order_id,
            	alloc_amount, status, channel_order_date, remark, delete_flag
            ) VALUES
            <foreach collection="allocOrderPOS" item="order" separator=",">
            	(
            		#{order.inputDate}, #{order.updateDate}, #{order.allocOrderCode}, #{order.allocRuleCode},
            		#{order.bizType}, #{order.bizCode}, #{order.bizName},
                    #{order.sourceBatchCode}, #{order.allocPartnerCode}, #{order.acquiredPartnerCode}, #{order.acquiredMerchantCode},
                    #{order.partnerCode}, #{order.outOrderCode}, #{order.rechargeCode}, #{order.channelOrderId}, #{order.allocAmount},
            		#{order.status}, #{order.channelOrderDate}, #{order.remark}, #{order.deleteFlag}
            	)
            </foreach>
            </script>
            """)
    int insertBatch(@Param("allocOrderPOS") List<AllocOrderPO> allocOrderPOS);
//
//    /**
//     * 分页查询分账订单及规则信息（使用MyBatis-Plus分页）
//     * 只联表allocOrder和rule，不包含明细数量统计
//     */
//    @Select("""
//            <script>
//            SELECT
//            	ao.id,
//            	ao.input_date,
//            	ao.update_date,
//            	ao.alloc_order_code,
//            	ao.alloc_rule_code,
//            	ao.source_batch_code,
//            	ao.alloc_merchant_code,
//            	ao.alloc_partner_code,
//            	ao.partner_code,
//            	ao.out_order_code,
//            	ao.alloc_amount,
//            	ao.status,
//            	ao.channel_order_date,
//            	ao.remark,
//            	ao.delete_flag,
//            	ar.biz_type,
//            	ar.biz_name
//            FROM alloc_order ao
//            LEFT JOIN alloc_rule ar ON ao.alloc_rule_code = ar.rule_code AND ar.delete_flag = 0
//            WHERE ao.delete_flag = 0
//            <if test="status != null">
//            	AND ao.status = #{status}
//            </if>
//            <if test="statusList != null and statusList.size() &gt; 0">
//            	AND ao.status IN
//            	<foreach item="status" collection="statusList" open="(" separator="," close=")">
//            		#{status}
//            	</foreach>
//            </if>
//            <if test="partnerCode != null and partnerCode != ''">
//            	AND ao.partner_code = #{partnerCode}
//            </if>
//            <if test="allocPartnerCode != null and allocPartnerCode != ''">
//            	AND ao.alloc_partner_code = #{allocPartnerCode}
//            </if>
//            <if test="allocDateStart != null">
//            	AND ao.channel_order_date &gt;= #{allocDateStart}
//            </if>
//            <if test="allocDateEnd != null">
//            	AND ao.channel_order_date &lt;= #{allocDateEnd}
//            </if>
//            ORDER BY ao.channel_order_date DESC
//            </script>
//            """)
//    IPage<AllocOrderWithRuleResult> selectPageWithRule(
//            IPage<AllocOrderWithRuleResult> page,
//            @Param("status") Integer status,
//            @Param("statusList") List<Integer> statusList,
//            @Param("partnerCode") String partnerCode,
//            @Param("allocPartnerCode") String allocPartnerCode,
//            @Param("allocDateStart") LocalDateTime allocDateStart,
//            @Param("allocDateEnd") LocalDateTime allocDateEnd);
//
//    /**
//     * 批量查询分账订单明细数量
//     *
//     * @param allocOrderCodes 分账订单编码列表
//     * @return 分账订单明细数量DTO列表
//     */
//    @Select("""
//            <script>
//            SELECT alloc_order_code as allocOrderCode, COUNT(*) as itemCount
//            FROM alloc_order_item
//            WHERE delete_flag = 0
//            AND alloc_order_code IN
//            <foreach item="code" collection="allocOrderCodes" open="(" separator="," close=")">
//            	#{code}
//            </foreach>
//            GROUP BY alloc_order_code
//            </script>
//            """)
//    List<AllocOrderItemCountDto> batchCountItemsByAllocOrderCodes(@Param("allocOrderCodes") List<String> allocOrderCodes);
//
//    /**
//     * 根据分账订单编码统计明细数量（保留单个查询方法作为备用）
//     */
//    @Select("SELECT COUNT(*) FROM alloc_order_item WHERE alloc_order_code = #{allocOrderCode} AND delete_flag = 0")
//    Integer countItemsByAllocOrderCode(@Param("allocOrderCode") String allocOrderCode);
//
//    /**
//     * 分页查询分账订单V2（双维度查询）
//     *
//     * @param page 分页参数
//     * @param partnerCode 公司编码（必填）
//     * @param allocPartnerCode 分账主体方编码（可选）
//     * @param allocOrderCode 分账订单编码（可选）
//     * @param status 分账状态（可选）
//     * @param allocTimeStart 分账时间开始（可选）
//     * @param allocTimeEnd 分账时间结束（可选）
//     * @return 分页结果
//     * @since 2025/10/24
//     */
//    @Select("""
//            <script>
//            SELECT
//            	ao.channel_order_date AS channelOrderDate,
//            	ao.alloc_order_code AS allocOrderCode,
//            	ao.acquired_partner_code AS acquiredPartnerCode,
//            	ao.acquired_merchant_code AS acquiredMerchantCode,
//            	ao.alloc_amount AS allocAmount,
//            	ao.channel_order_id AS channelOrderId,
//            	ao.recharge_code AS rechargeCode,
//            	ao.source_batch_code AS sourceBatchOrderCode,
//            	ao.alloc_partner_code AS allocPartnerCode,
//            	ao.remark AS remark
//            FROM alloc_order ao
//            WHERE ao.delete_flag = 0
//              AND (ao.partner_code = #{partnerCode} OR ao.alloc_partner_code = #{partnerCode})
//            <if test="allocPartnerCode != null and allocPartnerCode != ''">
//              AND ao.alloc_partner_code = #{allocPartnerCode}
//            </if>
//            <if test="allocOrderCode != null and allocOrderCode != ''">
//              AND ao.alloc_order_code = #{allocOrderCode}
//            </if>
//            <if test="status != null">
//              AND ao.status = #{status}
//            </if>
//            <if test="allocTimeStart != null">
//              AND ao.channel_order_date &gt;= #{allocTimeStart}
//            </if>
//            <if test="allocTimeEnd != null">
//              AND ao.channel_order_date &lt;= #{allocTimeEnd}
//            </if>
//            ORDER BY ao.channel_order_date DESC
//            </script>
//            """)
//    IPage<PageQueryAllocOrderResult> selectPageAllocOrderV2(
//            IPage<PageQueryAllocOrderResult> page,
//            @Param("partnerCode") String partnerCode,
//            @Param("allocPartnerCode") String allocPartnerCode,
//            @Param("allocOrderCode") String allocOrderCode,
//            @Param("status") Integer status,
//            @Param("allocTimeStart") LocalDateTime allocTimeStart,
//            @Param("allocTimeEnd") LocalDateTime allocTimeEnd);
//
//    /**
//     * 聚合查询分账订单V2（统计count和totalAmount）
//     *
//     * @param partnerCode 公司编码（必填）
//     * @param allocPartnerCode 分账主体方编码（可选）
//     * @param allocOrderCode 分账订单编码（可选）
//     * @param status 分账状态（可选）
//     * @param allocTimeStart 分账时间开始（可选）
//     * @param allocTimeEnd 分账时间结束（可选）
//     * @return 聚合结果，包含count和totalAmount
//     * @since 2025/01/XX
//     */
//    @Select("""
//            <script>
//            SELECT
//            	COUNT(*) AS count,
//            	COALESCE(SUM(ao.alloc_amount), 0) AS totalAmount
//            FROM alloc_order ao
//            WHERE ao.delete_flag = 0
//              AND (ao.partner_code = #{partnerCode} OR ao.alloc_partner_code = #{partnerCode})
//            <if test="allocPartnerCode != null and allocPartnerCode != ''">
//              AND ao.alloc_partner_code = #{allocPartnerCode}
//            </if>
//            <if test="allocOrderCode != null and allocOrderCode != ''">
//              AND ao.alloc_order_code = #{allocOrderCode}
//            </if>
//            <if test="status != null">
//              AND ao.status = #{status}
//            </if>
//            <if test="allocTimeStart != null">
//              AND ao.channel_order_date &gt;= #{allocTimeStart}
//            </if>
//            <if test="allocTimeEnd != null">
//              AND ao.channel_order_date &lt;= #{allocTimeEnd}
//            </if>
//            </script>
//            """)
//    AllocOrderAggregateResult selectAggregateAllocOrderV2(
//            @Param("partnerCode") String partnerCode,
//            @Param("allocPartnerCode") String allocPartnerCode,
//            @Param("allocOrderCode") String allocOrderCode,
//            @Param("status") Integer status,
//            @Param("allocTimeStart") LocalDateTime allocTimeStart,
//            @Param("allocTimeEnd") LocalDateTime allocTimeEnd);
}
