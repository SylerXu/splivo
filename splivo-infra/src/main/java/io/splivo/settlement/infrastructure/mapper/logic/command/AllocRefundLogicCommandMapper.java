package io.splivo.settlement.infrastructure.mapper.logic.command;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import io.splivo.settlement.infrastructure.entity.AllocRefundPO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 分账退款Mapper
 *
 * @author Cyborg
 * @since 2025/10/28
 */
@Mapper
public interface AllocRefundLogicCommandMapper extends BaseMapper<AllocRefundPO> {
//
//    /**
//     * 计算指定分账明细的已退款金额总和
//     *
//     * @param allocOrderItemCode 分账订单明细编码
//     * @return 已退款金额总和，如果没有退款记录则返回0
//     */
//    @Select("""
//            SELECT COALESCE(SUM(refund_amount), 0)
//            FROM alloc_refund
//            WHERE alloc_order_item_code = #{allocOrderItemCode}
//              AND refund_status IN (1, 2, 3)
//            """)
//    BigDecimal sumRefundedAmount(@Param("allocOrderItemCode") String allocOrderItemCode);
//
//    /**
//     * 分页查询分账退款记录
//     *
//     * @param page                    分页参数
//     * @param partnerCode             公司编码
//     * @param allocPartnerCode        分账伙伴编码
//     * @param allocRefundCode         分账退款编码（可选）
//     * @param allocRefundTimeStart    退款时间开始（可选）
//     * @param allocRefundTimeEnd      退款时间结束（可选）
//     * @return 分页查询结果
//     */
//    @Select("""
//            <script>
//            SELECT
//                ar.refund_date AS refundDate,
//                ar.alloc_refund_code AS allocRefundCode,
//                ar.refund_amount AS refundAmount,
//                ar.biz_type AS bizType,
//                ar.biz_name AS bizName,
//                ar.biz_code AS bizCode,
//                ar.alloc_order_code AS allocOrderCode,
//                ar.alloc_order_item_code AS allocOrderItemCode,
//                aoi.input_date AS allocDateTime,
//                aoi.amount AS allocAmount,
//                aoi.source_partner_code AS sourcePartnerCode,
//                aoi.source_partner_name AS sourcePartnerName,
//                aoi.order_amount AS sourceOrderAmount,
//                aoi.alloc_partner_name AS allocPartnerName
//            FROM alloc_refund ar
//            LEFT JOIN alloc_order_item aoi ON ar.alloc_order_item_code = aoi.alloc_order_item_code
//            WHERE ar.partner_code = #{partnerCode}
//              <if test="allocPartnerCode != null and allocPartnerCode != ''">
//                  AND ar.alloc_partner_code = #{allocPartnerCode}
//              </if>
//              <if test="allocRefundCode != null and allocRefundCode != ''">
//                  AND ar.alloc_refund_code = #{allocRefundCode}
//              </if>
//              <if test="allocRefundTimeStart != null">
//                  AND ar.refund_date &gt;= #{allocRefundTimeStart}
//              </if>
//              <if test="allocRefundTimeEnd != null">
//                  AND ar.refund_date &lt;= #{allocRefundTimeEnd}
//              </if>
//            ORDER BY ar.refund_date DESC
//            </script>
//            """)
//    IPage<PageQueryAllocRefundResult> selectPageAllocRefund(
//            Page<PageQueryAllocRefundResult> page,
//            @Param("partnerCode") String partnerCode,
//            @Param("allocPartnerCode") String allocPartnerCode,
//            @Param("allocRefundCode") String allocRefundCode,
//            @Param("allocRefundTimeStart") LocalDateTime allocRefundTimeStart,
//            @Param("allocRefundTimeEnd") LocalDateTime allocRefundTimeEnd
//    );
//
//    /**
//     * 根据分账明细编码列表查询退款成功记录
//     * <p>
//     * 根据分账明细编码列表查询对应的退款成功记录（refund_status=3）。
//     * 用于统计指定分账明细的退款情况。
//     * </p>
//     *
//     * @param allocOrderItemCodes 分账明细编码列表
//     * @return 退款记录列表
//     * @since 2025-10-30
//     */
//    @Select("""
//            <script>
//            SELECT
//                id,
//                alloc_order_item_code AS allocOrderItemCode,
//                refund_amount AS refundAmount,
//                refund_date AS refundDate
//            FROM alloc_refund
//            WHERE refund_status = 3
//              AND alloc_order_item_code IN
//            <foreach collection="allocOrderItemCodes" item="code" open="(" separator="," close=")">
//                #{code}
//            </foreach>
//            </script>
//            """)
//    List<AllocRefundStatisticsResult> selectRefundsByItemCodes(
//            @Param("allocOrderItemCodes") List<String> allocOrderItemCodes);
}

