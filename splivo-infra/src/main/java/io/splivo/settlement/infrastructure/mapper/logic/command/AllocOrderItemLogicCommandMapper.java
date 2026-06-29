package io.splivo.settlement.infrastructure.mapper.logic.command;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import io.splivo.settlement.infrastructure.entity.AllocOrderItemPO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 分配订单项Mapper接口
 *
 * @author Cyborg
 * @since 2024-01-01
 */
@Mapper
public interface AllocOrderItemLogicCommandMapper extends BaseMapper<AllocOrderItemPO> {

    /**
     * 批量插入分账订单明细
     *
     * @param allocOrderItemPOS 分账订单明细列表
     * @return 插入成功的记录数
     */
    @Insert("""
            <script>
            INSERT INTO alloc_order_item (
            	input_date, update_date, alloc_order_code, alloc_rule_code, alloc_order_item_code,
            	biz_type, biz_code, biz_name,
                alloc_partner_code, acquired_partner_code, acquired_partner_name,
                acquired_merchant_code, acquired_merchant_name, alloc_partner_name,
            	source_order_code, source_partner_code, source_partner_name, partner_code,
            	ratio, amount, order_amount, remark, status, delete_flag
            ) VALUES
            <foreach collection="allocOrderItemPOS" item="item" separator=",">
            	(
            		#{item.inputDate}, #{item.updateDate}, #{item.allocOrderCode}, #{item.allocRuleCode},
            		#{item.allocOrderItemCode}, #{item.bizType}, #{item.bizCode}, #{item.bizName},
                    #{item.allocPartnerCode}, #{item.acquiredPartnerCode}, #{item.acquiredPartnerName},
                    #{item.acquiredMerchantCode}, #{item.acquiredMerchantName}, #{item.allocPartnerName},
            		#{item.sourceOrderCode}, #{item.sourcePartnerCode}, #{item.sourcePartnerName}, #{item.partnerCode},
            		#{item.ratio}, #{item.amount}, #{item.orderAmount}, #{item.remark},
            		#{item.status}, #{item.deleteFlag}
            	)
            </foreach>
            </script>
            """)
    int insertBatch(@Param("allocOrderItemPOS") List<AllocOrderItemPO> allocOrderItemPOS);
//
//    /**
//     * 根据伙伴编码统计分配金额
//     */
//    @Select("""
//            SELECT alloc_partner_code,
//                   alloc_partner_name,
//                   COUNT(*) AS itemCount,
//                   SUM(amount) AS totalAmount
//            FROM alloc_order_item
//            WHERE delete_flag = 0
//            GROUP BY alloc_partner_code, alloc_partner_name
//            ORDER BY totalAmount DESC
//            """)
//    List<Map<String, Object>> selectPartnerStats();
//
//    /**
//     * 按alloc_partner_code维度分页查询订单明细
//     *
//     * @param page 分页参数
//     * @param partnerCode 合作方编码
//     * @param allocMerchantCode 分账商户编码（可选）
//     * @param allocMerchantName 分账商户名称（可选）
//     * @param sourcePartnerCode 来源伙伴编码（可选）
//     * @param allocTimeStart 分账时间开始（可选）
//     * @param allocTimeEnd 分账时间结束（可选）
//     * @return 分页结果
//     */
//    @Select("""
//            <script>
//            SELECT
//              id,
//              input_date,
//              update_date,
//              alloc_order_code,
//              alloc_rule_code,
//              alloc_order_item_code,
//              alloc_merchant_code,
//              alloc_merchant_name,
//              alloc_partner_code,
//              alloc_partner_name,
//              source_order_code,
//              source_partner_code,
//              source_partner_name,
//              partner_code,
//              ratio,
//              amount,
//              order_amount,
//              remark,
//              status,
//              delete_flag
//            FROM alloc_order_item
//            WHERE delete_flag = 0
//              AND alloc_partner_code = #{partnerCode}
//            <if test="allocMerchantCode != null and allocMerchantCode != ''">
//              AND alloc_merchant_code = #{allocMerchantCode}
//            </if>
//            <if test="allocMerchantName != null and allocMerchantName != ''">
//              AND alloc_merchant_name LIKE CONCAT('%', #{allocMerchantName}, '%')
//            </if>
//            <if test="sourcePartnerCode != null and sourcePartnerCode != ''">
//              AND source_partner_code = #{sourcePartnerCode}
//            </if>
//            <if test="allocTimeStart != null">
//              AND input_date &gt;= #{allocTimeStart}
//            </if>
//            <if test="allocTimeEnd != null">
//              AND input_date &lt;= #{allocTimeEnd}
//            </if>
//            ORDER BY input_date DESC
//            </script>
//            """)
//    IPage<AllocOrderItem> selectPageByAllocPartnerCode(
//            Page<AllocOrderItem> page,
//            @Param("partnerCode") String partnerCode,
//            @Param("allocMerchantCode") String allocMerchantCode,
//            @Param("allocMerchantName") String allocMerchantName,
//            @Param("sourcePartnerCode") String sourcePartnerCode,
//            @Param("allocTimeStart") LocalDateTime allocTimeStart,
//            @Param("allocTimeEnd") LocalDateTime allocTimeEnd);
//
//    /**
//     * 按order的partner_code维度分页查询订单明细
//     *
//     * @param page 分页参数
//     * @param partnerCode 合作方编码
//     * @param allocMerchantCode 分账商户编码（可选）
//     * @param allocMerchantName 分账商户名称（可选）
//     * @param sourcePartnerCode 来源伙伴编码（可选）
//     * @param allocTimeStart 分账时间开始（可选）
//     * @param allocTimeEnd 分账时间结束（可选）
//     * @return 分页结果
//     */
//    @Select("""
//            <script>
//            SELECT
//              id,
//              input_date,
//              update_date,
//              alloc_order_code,
//              alloc_rule_code,
//              alloc_order_item_code,
//              alloc_merchant_code,
//              alloc_merchant_name,
//              alloc_partner_code,
//              alloc_partner_name,
//              source_order_code,
//              source_partner_code,
//              source_partner_name,
//              partner_code,
//              ratio,
//              amount,
//              order_amount,
//              remark,
//              status,
//              delete_flag
//            FROM alloc_order_item
//            WHERE delete_flag = 0
//              AND partner_code = #{partnerCode}
//            <if test="allocMerchantCode != null and allocMerchantCode != ''">
//              AND alloc_merchant_code = #{allocMerchantCode}
//            </if>
//            <if test="allocMerchantName != null and allocMerchantName != ''">
//              AND alloc_merchant_name LIKE CONCAT('%', #{allocMerchantName}, '%')
//            </if>
//            <if test="sourcePartnerCode != null and sourcePartnerCode != ''">
//              AND source_partner_code = #{sourcePartnerCode}
//            </if>
//            <if test="allocTimeStart != null">
//              AND input_date &gt;= #{allocTimeStart}
//            </if>
//            <if test="allocTimeEnd != null">
//              AND input_date &lt;= #{allocTimeEnd}
//            </if>
//            ORDER BY input_date DESC
//            </script>
//            """)
//    IPage<AllocOrderItem> selectPageByOrderPartnerCode(
//            Page<AllocOrderItem> page,
//            @Param("partnerCode") String partnerCode,
//            @Param("allocMerchantCode") String allocMerchantCode,
//            @Param("allocMerchantName") String allocMerchantName,
//            @Param("sourcePartnerCode") String sourcePartnerCode,
//            @Param("allocTimeStart") LocalDateTime allocTimeStart,
//            @Param("allocTimeEnd") LocalDateTime allocTimeEnd);
//
//    /**
//     * 按order的partner_code维度分页查询订单明细及关联规则（高性能版本）
//     * 先分页查询明细，再关联规则表
//     *
//     * @param page 分页参数
//     * @param partnerCode 合作方编码
//     * @param allocMerchantName 分账商户名称（可选）
//     * @param bizName 业务名称（可选）
//     * @param allocTimeStart 分账时间开始（可选）
//     * @param allocTimeEnd 分账时间结束（可选）
//     * @param status 单个状态筛选（可选）
//     * @param statusList 状态列表筛选（可选，优先级高于status）
//     * @return 分页结果
//     */
//    @Select("""
//            <script>
//            SELECT
//            	/* 明细信息 */
//            	item.id AS id,
//            	item.input_date AS inputDate,
//            	item.update_date AS updateDate,
//            	item.alloc_order_code AS allocOrderCode,
//            	item.alloc_rule_code AS allocRuleCode,
//            	item.alloc_order_item_code AS allocOrderItemCode,
//            	item.alloc_merchant_code AS allocMerchantCode,
//            	item.alloc_merchant_name AS allocMerchantName,
//            	item.alloc_partner_code AS allocPartnerCode,
//            	item.alloc_partner_name AS allocPartnerName,
//            	item.source_order_code AS sourceOrderCode,
//            	item.source_partner_code AS sourcePartnerCode,
//            	item.source_partner_name AS sourcePartnerName,
//            	item.partner_code AS partnerCode,
//            	item.ratio AS ratio,
//            	item.amount AS amount,
//            	item.order_amount AS orderAmount,
//            	item.remark AS remark,
//            	item.status AS status,
//            	item.delete_flag AS deleteFlag,
//            	/* 规则信息 */
//            	rule.id AS ruleId,
//            	rule.biz_type AS bizType,
//            	rule.biz_name AS bizName,
//            	rule.alloc_type AS allocType,
//            	rule.group_code AS groupCode,
//            	rule.initiator_partner_code AS initiatorPartnerCode,
//            	rule.rule_config AS ruleConfig
//            FROM alloc_order_item item
//            LEFT JOIN alloc_rule rule ON item.alloc_rule_code = rule.rule_code
//            WHERE item.delete_flag = 0
//            	AND item.partner_code = #{partnerCode}
//            <if test="allocMerchantName != null and allocMerchantName != ''">
//            	AND item.alloc_merchant_name LIKE CONCAT('%', #{allocMerchantName}, '%')
//            </if>
//            <if test="allocTimeStart != null">
//            	AND item.update_date &gt;= #{allocTimeStart}
//            </if>
//            <if test="allocTimeEnd != null">
//            	AND item.update_date &lt;= #{allocTimeEnd}
//            </if>
//            <if test="bizName != null and bizName != ''">
//            	AND rule.biz_name LIKE CONCAT('%', #{bizName}, '%')
//            </if>
//            <choose>
//            	<when test="statusList != null and statusList.size() &gt; 0">
//            		AND item.status IN
//            		<foreach collection="statusList" item="item" open="(" separator="," close=")">
//            			#{item}
//            		</foreach>
//            	</when>
//            	<when test="status != null">
//            		AND item.status = #{status}
//            	</when>
//            </choose>
//            ORDER BY item.update_date DESC
//            </script>
//            """)
//    IPage<AllocOrderItemWithRuleResult> selectPageItemWithRuleByOrderPartnerCode(
//            Page<AllocOrderItemWithRuleResult> page,
//            @Param("partnerCode") String partnerCode,
//            @Param("allocMerchantName") String allocMerchantName,
//            @Param("bizName") String bizName,
//            @Param("allocTimeStart") LocalDateTime allocTimeStart,
//            @Param("allocTimeEnd") LocalDateTime allocTimeEnd,
//            @Param("status") Integer status,
//            @Param("statusList") List<Integer> statusList);
//
//    /**
//     * 按alloc_partner_code维度分页查询订单明细及关联规则（高性能版本）
//     * 先分页查询明细，再关联规则表
//     *
//     * @param page 分页参数
//     * @param partnerCode 合作方编码
//     * @param allocMerchantName 分账商户名称（可选）
//     * @param bizName 业务名称（可选）
//     * @param allocTimeStart 分账时间开始（可选）
//     * @param allocTimeEnd 分账时间结束（可选）
//     * @param status 单个状态筛选（可选）
//     * @param statusList 状态列表筛选（可选，优先级高于status）
//     * @return 分页结果
//     */
//    @Select("""
//            <script>
//            SELECT
//            	/* 明细信息 */
//            	item.id AS id,
//            	item.input_date AS inputDate,
//            	item.update_date AS updateDate,
//            	item.alloc_order_code AS allocOrderCode,
//            	item.alloc_rule_code AS allocRuleCode,
//            	item.alloc_order_item_code AS allocOrderItemCode,
//            	item.alloc_merchant_code AS allocMerchantCode,
//            	item.alloc_merchant_name AS allocMerchantName,
//            	item.alloc_partner_code AS allocPartnerCode,
//            	item.alloc_partner_name AS allocPartnerName,
//            	item.source_order_code AS sourceOrderCode,
//            	item.source_partner_code AS sourcePartnerCode,
//            	item.source_partner_name AS sourcePartnerName,
//            	item.partner_code AS partnerCode,
//            	item.ratio AS ratio,
//            	item.amount AS amount,
//            	item.order_amount AS orderAmount,
//            	item.remark AS remark,
//            	item.status AS status,
//            	item.delete_flag AS deleteFlag,
//            	/* 规则信息 */
//            	rule.id AS ruleId,
//            	rule.biz_type AS bizType,
//            	rule.biz_name AS bizName,
//            	rule.alloc_type AS allocType,
//            	rule.group_code AS groupCode,
//            	rule.initiator_partner_code AS initiatorPartnerCode,
//            	rule.rule_config AS ruleConfig
//            FROM alloc_rule rule
//            INNER JOIN alloc_order_item item ON rule.rule_code = item.alloc_rule_code
//            WHERE item.delete_flag = 0
//            	AND item.alloc_partner_code = #{partnerCode}
//            <if test="allocMerchantName != null and allocMerchantName != ''">
//            	AND item.alloc_merchant_name LIKE CONCAT('%', #{allocMerchantName}, '%')
//            </if>
//            <if test="allocTimeStart != null">
//            	AND item.update_date &gt;= #{allocTimeStart}
//            </if>
//            <if test="allocTimeEnd != null">
//            	AND item.update_date &lt;= #{allocTimeEnd}
//            </if>
//            <if test="bizName != null and bizName != ''">
//            	AND rule.biz_name LIKE CONCAT('%', #{bizName}, '%')
//            </if>
//            <choose>
//            	<when test="statusList != null and statusList.size() &gt; 0">
//            		AND item.status IN
//            		<foreach collection="statusList" item="item" open="(" separator="," close=")">
//            			#{item}
//            		</foreach>
//            	</when>
//            	<when test="status != null">
//            		AND item.status = #{status}
//            	</when>
//            </choose>
//            ORDER BY item.update_date DESC
//            </script>
//            """)
//    IPage<AllocOrderItemWithRuleResult> selectPageItemWithRuleByAllocPartnerCode(
//            Page<AllocOrderItemWithRuleResult> page,
//            @Param("partnerCode") String partnerCode,
//            @Param("allocMerchantName") String allocMerchantName,
//            @Param("bizName") String bizName,
//            @Param("allocTimeStart") LocalDateTime allocTimeStart,
//            @Param("allocTimeEnd") LocalDateTime allocTimeEnd,
//            @Param("status") Integer status,
//            @Param("statusList") List<Integer> statusList);
//
//    /**
//     * 根据源订单编码查询分账明细（创建者维度 - 可查询全部）
//     * 当请求方是创建者时，可以查询该源订单的所有分账明细
//     *
//     * @param sourceOrderCode 源订单编码
//     * @param partnerCode 合作方编码（作为创建者）
//     * @param status 单个状态筛选（可选）
//     * @param statusList 状态列表筛选（可选，优先级高于status）
//     * @return 分账明细列表
//     */
//    @Select("""
//            <script>
//            SELECT
//            	id,
//            	input_date,
//            	update_date,
//            	alloc_order_code,
//            	alloc_rule_code,
//            	alloc_order_item_code,
//            	alloc_merchant_code,
//            	alloc_merchant_name,
//            	alloc_partner_code,
//            	alloc_partner_name,
//            	source_order_code,
//            	source_partner_code,
//            	source_partner_name,
//            	partner_code,
//            	ratio,
//            	amount,
//            	order_amount,
//            	remark,
//            	status,
//            	delete_flag
//            FROM alloc_order_item
//            WHERE delete_flag = 0
//            	AND source_order_code = #{sourceOrderCode}
//            	AND partner_code = #{partnerCode}
//            <choose>
//            	<when test="statusList != null and statusList.size() &gt; 0">
//            		AND status IN
//            		<foreach collection="statusList" item="item" open="(" separator="," close=")">
//            			#{item}
//            		</foreach>
//            	</when>
//            	<when test="status != null">
//            		AND status = #{status}
//            	</when>
//            </choose>
//            ORDER BY input_date DESC
//            </script>
//            """)
//    List<AllocOrderItem> selectBySourceOrderCodeAndCreatorPartnerCode(
//            @Param("sourceOrderCode") String sourceOrderCode,
//            @Param("partnerCode") String partnerCode,
//            @Param("status") Integer status,
//            @Param("statusList") List<Integer> statusList);
//
//    /**
//     * 根据源订单编码查询分账明细（分账方维度 - 只能查询自己分账的）
//     * 当请求方是分账方时，只能查询自己参与分账的明细
//     *
//     * @param sourceOrderCode 源订单编码
//     * @param partnerCode 合作方编码（作为分账方）
//     * @param status 单个状态筛选（可选）
//     * @param statusList 状态列表筛选（可选，优先级高于status）
//     * @return 分账明细列表
//     */
//    @Select("""
//            <script>
//            SELECT
//            	id,
//            	input_date,
//            	update_date,
//            	alloc_order_code,
//            	alloc_rule_code,
//            	alloc_order_item_code,
//            	alloc_merchant_code,
//            	alloc_merchant_name,
//            	alloc_partner_code,
//            	alloc_partner_name,
//            	source_order_code,
//            	source_partner_code,
//            	source_partner_name,
//            	partner_code,
//            	ratio,
//            	amount,
//            	order_amount,
//            	remark,
//            	status,
//            	delete_flag
//            FROM alloc_order_item
//            WHERE delete_flag = 0
//            	AND source_order_code = #{sourceOrderCode}
//            	AND alloc_partner_code = #{partnerCode}
//            <choose>
//            	<when test="statusList != null and statusList.size() &gt; 0">
//            		AND status IN
//            		<foreach collection="statusList" item="item" open="(" separator="," close=")">
//            			#{item}
//            		</foreach>
//            	</when>
//            	<when test="status != null">
//            		AND status = #{status}
//            	</when>
//            </choose>
//            ORDER BY input_date DESC
//            </script>
//            """)
//    List<AllocOrderItem> selectBySourceOrderCodeAndAllocPartnerCode(
//            @Param("sourceOrderCode") String sourceOrderCode,
//            @Param("partnerCode") String partnerCode,
//            @Param("status") Integer status,
//            @Param("statusList") List<Integer> statusList);
//
//    /**
//     * 根据源订单编码查询分账支付明细（简化版本）
//     * 只根据源订单编码和状态进行查询，不做权限过滤
//     *
//     * @param sourceOrderCode 源订单编码
//     * @param status 单个状态筛选（可选）
//     * @param statusList 状态列表筛选（可选，优先级高于status）
//     * @return 分账明细列表
//     */
//    @Select("""
//            <script>
//            SELECT
//            	id,
//            	input_date,
//            	update_date,
//            	alloc_order_code,
//            	alloc_rule_code,
//            	alloc_order_item_code,
//            	alloc_merchant_code,
//            	alloc_merchant_name,
//            	alloc_partner_code,
//            	alloc_partner_name,
//            	source_order_code,
//            	source_partner_code,
//            	source_partner_name,
//            	partner_code,
//            	ratio,
//            	amount,
//            	order_amount,
//            	remark,
//            	status,
//            	delete_flag
//            FROM alloc_order_item
//            WHERE delete_flag = 0
//            	AND source_order_code = #{sourceOrderCode}
//            <choose>
//            	<when test="statusList != null and statusList.size() &gt; 0">
//            		AND status IN
//            		<foreach collection="statusList" item="item" open="(" separator="," close=")">
//            			#{item}
//            		</foreach>
//            	</when>
//            	<when test="status != null">
//            		AND status = #{status}
//            	</when>
//            </choose>
//            ORDER BY input_date DESC
//            </script>
//            """)
//    List<AllocOrderItem> selectBySourceOrderCodeAndStatus(
//            @Param("sourceOrderCode") String sourceOrderCode,
//            @Param("status") Integer status,
//            @Param("statusList") List<Integer> statusList);
//
//    /**
//     * 根据源订单编码列表查询分账明细（创建者维度 - 可查询全部）
//     * 当请求方是创建者时，可以查询这些源订单的所有分账明细
//     *
//     * @param sourceOrderCodeList 源订单编码列表
//     * @param partnerCode 合作方编码（作为创建者）
//     * @param status 单个状态筛选（可选）
//     * @param statusList 状态列表筛选（可选，优先级高于status）
//     * @return 分账明细列表
//     */
//    @Select("""
//            <script>
//            SELECT
//            	id,
//            	input_date,
//            	update_date,
//            	alloc_order_code,
//            	alloc_rule_code,
//            	alloc_order_item_code,
//            	alloc_merchant_code,
//            	alloc_merchant_name,
//            	alloc_partner_code,
//            	alloc_partner_name,
//            	source_order_code,
//            	source_partner_code,
//            	source_partner_name,
//            	partner_code,
//            	ratio,
//            	amount,
//            	order_amount,
//            	remark,
//            	status,
//            	delete_flag
//            FROM alloc_order_item
//            WHERE delete_flag = 0
//            	AND source_order_code IN
//            	<foreach collection="sourceOrderCodeList" item="item" open="(" separator="," close=")">
//            		#{item}
//            	</foreach>
//            	AND partner_code = #{partnerCode}
//            <choose>
//            	<when test="statusList != null and statusList.size() &gt; 0">
//            		AND status IN
//            		<foreach collection="statusList" item="item" open="(" separator="," close=")">
//            			#{item}
//            		</foreach>
//            	</when>
//            	<when test="status != null">
//            		AND status = #{status}
//            	</when>
//            </choose>
//            ORDER BY source_order_code, input_date DESC
//            </script>
//            """)
//    List<AllocOrderItem> selectBySourceOrderCodeListAndCreatorPartnerCode(
//            @Param("sourceOrderCodeList") List<String> sourceOrderCodeList,
//            @Param("partnerCode") String partnerCode,
//            @Param("status") Integer status,
//            @Param("statusList") List<Integer> statusList);
//
//    /**
//     * 根据源订单编码列表查询分账明细（分账方维度 - 只能查询自己分账的）
//     * 当请求方是分账方时，只能查询自己参与分账的明细
//     *
//     * @param sourceOrderCodeList 源订单编码列表
//     * @param partnerCode 合作方编码（作为分账方）
//     * @param status 单个状态筛选（可选）
//     * @param statusList 状态列表筛选（可选，优先级高于status）
//     * @return 分账明细列表
//     */
//    @Select("""
//            <script>
//            SELECT
//            	id,
//            	input_date,
//            	update_date,
//            	alloc_order_code,
//            	alloc_rule_code,
//            	alloc_order_item_code,
//            	alloc_merchant_code,
//            	alloc_merchant_name,
//            	alloc_partner_code,
//            	alloc_partner_name,
//            	source_order_code,
//            	source_partner_code,
//            	source_partner_name,
//            	partner_code,
//            	ratio,
//            	amount,
//            	order_amount,
//            	remark,
//            	status,
//            	delete_flag
//            FROM alloc_order_item
//            WHERE delete_flag = 0
//            	AND source_order_code IN
//            	<foreach collection="sourceOrderCodeList" item="item" open="(" separator="," close=")">
//            		#{item}
//            	</foreach>
//            	AND alloc_partner_code = #{partnerCode}
//            <choose>
//            	<when test="statusList != null and statusList.size() &gt; 0">
//            		AND status IN
//            		<foreach collection="statusList" item="item" open="(" separator="," close=")">
//            			#{item}
//            		</foreach>
//            	</when>
//            	<when test="status != null">
//            		AND status = #{status}
//            	</when>
//            </choose>
//            ORDER BY source_order_code, input_date DESC
//            </script>
//            """)
//    List<AllocOrderItem> selectBySourceOrderCodeListAndAllocPartnerCode(
//            @Param("sourceOrderCodeList") List<String> sourceOrderCodeList,
//            @Param("partnerCode") String partnerCode,
//            @Param("status") Integer status,
//            @Param("statusList") List<Integer> statusList);
//
//    /**
//     * 分页查询分账订单明细V2（双维度查询）
//     * <p>
//     * 查询条件：(partner_code = ? OR alloc_partner_code = ?)
//     *
//     * @param page 分页参数
//     * @param partnerCode 合作方编码（必传）
//     * @param allocOrderItemCode 分账明细单号（可选）
//     * @param status 状态（可选）
//     * @param sourcePartnerCode 支付来源方编码（可选）
//     * @param allocTimeStart 分账时间开始（可选）
//     * @param allocTimeEnd 分账时间结束（可选）
//     * @return 分页结果
//     * @since 2025/10/24
//     */
//    @Select("""
//            <script>
//            SELECT
//                item.input_date AS allocDateTime,
//                item.alloc_order_item_code AS allocOrderItemCode,
//                item.biz_type AS bizType,
//                item.amount AS allocAmount,
//                item.order_amount AS orderAmount,
//                item.alloc_partner_code AS allocPartnerCode,
//                item.alloc_partner_name AS allocPartnerName,
//                item.source_partner_code AS sourcePartnerCode,
//                item.source_partner_name AS sourcePartnerName,
//                item.source_order_code AS sourceOrderCode,
//                item.acquired_partner_code AS acquiredPartnerCode,
//                item.acquired_partner_name AS acquiredPartnerName,
//                item.acquired_merchant_code AS acquiredMerchantCode,
//                item.acquired_merchant_name AS acquiredMerchantName,
//                item.alloc_order_code AS allocOrderCode,
//                item.alloc_rule_code AS allocRuleCode,
//                item.remark AS remark
//            FROM alloc_order_item item
//            WHERE item.delete_flag = 0
//              AND (item.partner_code = #{partnerCode} OR item.alloc_partner_code = #{partnerCode})
//            <if test="allocPartnerCode != null and allocPartnerCode != ''">
//              AND item.alloc_partner_code = #{allocPartnerCode}
//            </if>
//            <if test="allocOrderItemCode != null and allocOrderItemCode != ''">
//              AND item.alloc_order_item_code = #{allocOrderItemCode}
//            </if>
//            <if test="status != null">
//              AND item.status = #{status}
//            </if>
//            <if test="sourcePartnerCode != null and sourcePartnerCode != ''">
//              AND item.source_partner_code = #{sourcePartnerCode}
//            </if>
//            <if test="allocTimeStart != null">
//              AND item.input_date &gt;= #{allocTimeStart}
//            </if>
//            <if test="allocTimeEnd != null">
//              AND item.input_date &lt;= #{allocTimeEnd}
//            </if>
//            ORDER BY item.input_date DESC
//            </script>
//            """)
//    IPage<PageQueryAllocOrderItemResult> selectPageAllocOrderItemV2(
//            Page<PageQueryAllocOrderItemResult> page,
//            @Param("partnerCode") String partnerCode,
//            @Param("allocPartnerCode") String allocPartnerCode,
//            @Param("allocOrderItemCode") String allocOrderItemCode,
//            @Param("status") Integer status,
//            @Param("sourcePartnerCode") String sourcePartnerCode,
//            @Param("allocTimeStart") LocalDateTime allocTimeStart,
//            @Param("allocTimeEnd") LocalDateTime allocTimeEnd);
//
//    /**
//     * 聚合查询分账订单明细V2（统计count和totalAmount）
//     *
//     * @param partnerCode 公司编码（必填）
//     * @param allocPartnerCode 分账公司编码（可选）
//     * @param allocOrderItemCode 分账明细单号（可选）
//     * @param status 状态（可选）
//     * @param sourcePartnerCode 支付来源方编码（可选）
//     * @param allocTimeStart 分账时间开始（可选）
//     * @param allocTimeEnd 分账时间结束（可选）
//     * @return 聚合结果，包含count和totalAmount
//     * @since 2025/01/XX
//     */
//    @Select("""
//            <script>
//            SELECT
//            	COUNT(*) AS count,
//            	COALESCE(SUM(item.amount), 0) AS totalAmount
//            FROM alloc_order_item item
//            WHERE item.delete_flag = 0
//              AND (item.partner_code = #{partnerCode} OR item.alloc_partner_code = #{partnerCode})
//            <if test="allocPartnerCode != null and allocPartnerCode != ''">
//              AND item.alloc_partner_code = #{allocPartnerCode}
//            </if>
//            <if test="allocOrderItemCode != null and allocOrderItemCode != ''">
//              AND item.alloc_order_item_code = #{allocOrderItemCode}
//            </if>
//            <if test="status != null">
//              AND item.status = #{status}
//            </if>
//            <if test="sourcePartnerCode != null and sourcePartnerCode != ''">
//              AND item.source_partner_code = #{sourcePartnerCode}
//            </if>
//            <if test="allocTimeStart != null">
//              AND item.input_date &gt;= #{allocTimeStart}
//            </if>
//            <if test="allocTimeEnd != null">
//              AND item.input_date &lt;= #{allocTimeEnd}
//            </if>
//            </script>
//            """)
//    AllocOrderAggregateResult selectAggregateAllocOrderItemV2(
//            @Param("partnerCode") String partnerCode,
//            @Param("allocPartnerCode") String allocPartnerCode,
//            @Param("allocOrderItemCode") String allocOrderItemCode,
//            @Param("status") Integer status,
//            @Param("sourcePartnerCode") String sourcePartnerCode,
//            @Param("allocTimeStart") LocalDateTime allocTimeStart,
//            @Param("allocTimeEnd") LocalDateTime allocTimeEnd);
//
//    /**
//     * 根据源订单编码列表分页查询分账明细V2
//     * <p>
//     * 查询条件：partnerCode（必传）、sourceOrderCodeList（必传）、status（可选）
//     *
//     * @param page 分页参数
//     * @param partnerCode 合作方编码（必传）
//     * @param sourceOrderCodeList 源订单编码列表（必传）
//     * @param status 状态（可选）
//     * @return 分页结果
//     * @since 2025/11/5
//     */
//    @Select("""
//            <script>
//            SELECT
//                item.input_date AS allocDateTime,
//                item.alloc_order_item_code AS allocOrderItemCode,
//                item.biz_type AS bizType,
//                item.amount AS allocAmount,
//                item.order_amount AS orderAmount,
//                item.alloc_partner_code AS allocPartnerCode,
//                item.alloc_partner_name AS allocPartnerName,
//                item.source_partner_code AS sourcePartnerCode,
//                item.source_partner_name AS sourcePartnerName,
//                item.source_order_code AS sourceOrderCode,
//                item.acquired_partner_code AS acquiredPartnerCode,
//                item.acquired_partner_name AS acquiredPartnerName,
//                item.acquired_merchant_code AS acquiredMerchantCode,
//                item.acquired_merchant_name AS acquiredMerchantName,
//                item.alloc_order_code AS allocOrderCode,
//                item.alloc_rule_code AS allocRuleCode,
//                item.remark AS remark
//            FROM alloc_order_item item
//            WHERE item.delete_flag = 0
//              AND item.partner_code = #{partnerCode}
//              AND item.source_order_code IN
//            <foreach collection="sourceOrderCodeList" item="code" open="(" separator="," close=")">
//                #{code}
//            </foreach>
//            <if test="status != null">
//              AND item.status = #{status}
//            </if>
//            ORDER BY item.input_date DESC
//            </script>
//            """)
//    IPage<PageQueryAllocOrderItemResult> selectPageBySourceOrderCodesV2(
//            Page<PageQueryAllocOrderItemResult> page,
//            @Param("partnerCode") String partnerCode,
//            @Param("sourceOrderCodeList") List<String> sourceOrderCodeList,
//            @Param("status") Integer status);
//
//    /**
//     * 按条件分页查询已支付分账明细（用于统计）
//     *
//     * @param page 分页参数
//     * @param partnerCode 合作方编码（可选）
//     * @param allocPartnerCode 分账公司编码（可选）
//     * @param bizType 业务类型（可选）
//     * @param bizCode 业务编码（可选）
//     * @param startDate 统计开始时间
//     * @param endDate 统计结束时间
//     * @return 分页结果
//     * @since 2025-10-30
//     */
//    @Select("""
//            <script>
//            SELECT
//                id,
//                alloc_order_item_code AS allocOrderItemCode,
//                amount,
//                input_date AS inputDate
//            FROM alloc_order_item
//            WHERE delete_flag = 0
//              AND status = 1
//              AND input_date &gt;= #{startDate}
//              AND input_date &lt;= #{endDate}
//            <if test="partnerCode != null and partnerCode != ''">
//              AND partner_code = #{partnerCode}
//            </if>
//            <if test="allocPartnerCode != null and allocPartnerCode != ''">
//              AND alloc_partner_code = #{allocPartnerCode}
//            </if>
//            <if test="bizType != null">
//              AND biz_type = #{bizType}
//            </if>
//            <if test="bizCode != null and bizCode != ''">
//              AND biz_code = #{bizCode}
//            </if>
//            ORDER BY id
//            </script>
//            """)
//    IPage<AllocOrderItemStatisticsResult> selectItemsForStatistics(
//            Page<AllocOrderItemStatisticsResult> page,
//            @Param("partnerCode") String partnerCode,
//            @Param("allocPartnerCode") String allocPartnerCode,
//            @Param("bizType") Integer bizType,
//            @Param("bizCode") String bizCode,
//            @Param("startDate") LocalDateTime startDate,
//            @Param("endDate") LocalDateTime endDate);
}
