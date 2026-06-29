package io.splivo.settlement.infrastructure.mapper.logic.query;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.splivo.settlement.infrastructure.dto.query.AllocRefundQueryRow;
import io.splivo.settlement.infrastructure.entity.AllocRefundPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 分账退款查询Mapper接口
 * <p>
 * 遵循CQRS架构，专门用于查询操作（只读）
 * </p>
 *
 * @author Cyborg
 * @since 2025/10/28
 */
@Mapper
public interface AllocRefundLogicQueryMapper extends BaseMapper<AllocRefundPO> {

    /**
     * 分页查询分账退款记录
     *
     * @param page                    分页参数
     * @param partnerCode             公司编码
     * @param allocPartnerCode        分账伙伴编码（可选）
     * @param allocRefundCode         分账退款编码（可选）
     * @param allocRefundTimeStart    退款时间开始（可选）
     * @param allocRefundTimeEnd      退款时间结束（可选）
     * @return 分页查询结果
     */
    @Select("""
            <script>
            SELECT
                ar.refund_date,
                ar.alloc_refund_code,
                ar.refund_amount,
                ar.biz_type,
                ar.biz_name,
                ar.biz_code,
                ar.alloc_order_code,
                ar.alloc_order_item_code,
                aoi.input_date AS alloc_date_time,
                aoi.amount AS alloc_amount,
                aoi.source_partner_code,
                aoi.source_partner_name,
                aoi.order_amount AS source_order_amount,
                aoi.alloc_partner_name
            FROM alloc_refund ar
            LEFT JOIN alloc_order_item aoi ON ar.alloc_order_item_code = aoi.alloc_order_item_code
            WHERE ar.partner_code = #{partnerCode}
              <if test="allocPartnerCode != null and allocPartnerCode != ''">
                  AND ar.alloc_partner_code = #{allocPartnerCode}
              </if>
              <if test="allocRefundCode != null and allocRefundCode != ''">
                  AND ar.alloc_refund_code = #{allocRefundCode}
              </if>
              <if test="allocRefundTimeStart != null">
                  AND ar.refund_date &gt;= #{allocRefundTimeStart}
              </if>
              <if test="allocRefundTimeEnd != null">
                  AND ar.refund_date &lt;= #{allocRefundTimeEnd}
              </if>
            ORDER BY ar.refund_date DESC
            </script>
            """)
    IPage<AllocRefundQueryRow> selectPageAllocRefund(
            Page<AllocRefundQueryRow> page,
            @Param("partnerCode") String partnerCode,
            @Param("allocPartnerCode") String allocPartnerCode,
            @Param("allocRefundCode") String allocRefundCode,
            @Param("allocRefundTimeStart") LocalDateTime allocRefundTimeStart,
            @Param("allocRefundTimeEnd") LocalDateTime allocRefundTimeEnd
    );
}
