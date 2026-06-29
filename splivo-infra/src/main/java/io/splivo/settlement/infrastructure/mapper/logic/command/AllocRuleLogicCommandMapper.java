package io.splivo.settlement.infrastructure.mapper.logic.command;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.splivo.settlement.domain.rule.value.PageQueryAllocRuleListQueryResult;
import io.splivo.settlement.infrastructure.entity.AllocRulePO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 分配规则Mapper接口
 *
 * @author Cyborg
 * @since 2024-01-01
 */
@Mapper
public interface AllocRuleLogicCommandMapper extends BaseMapper<AllocRulePO> {

    /**
     * 批量插入分账规则
     * 使用 MyBatis 的批量插入语法，一次性插入多条记录
     * 简化逻辑：所有字段都插入，让数据库处理默认值
     *
     * @param allocRulePOS 分账规则列表
     * @return 插入成功的记录数
     */
    @Insert("""
            <script>
            INSERT INTO alloc_rule (
            	input_date, update_date, rule_code, biz_type, biz_name, alloc_type,
            	group_code, initiator_partner_code, initiator_partner_name, create_partner_code, create_partner_name,
            	source_partner_code, source_partner_name, alloc_partner_code, alloc_partner_name,
            	biz_code, rule_config, enable_flag, delete_flag
            ) VALUES
            <foreach collection="allocRulePOS" item="rule" separator=",">
            	(
            		#{rule.inputDate}, #{rule.updateDate}, #{rule.ruleCode}, #{rule.bizType}, #{rule.bizName},
            		#{rule.allocType}, #{rule.groupCode}, #{rule.initiatorPartnerCode}, #{rule.initiatorPartnerName},
            		#{rule.createPartnerCode}, #{rule.createPartnerName}, #{rule.sourcePartnerCode}, #{rule.sourcePartnerName},
            		#{rule.allocPartnerCode}, #{rule.allocPartnerName}, #{rule.bizCode}, #{rule.ruleConfig},
            		#{rule.enableFlag}, #{rule.deleteFlag}
            	)
            </foreach>
            </script>
            """)
    int insertBatch(@Param("allocRulePOS") List<AllocRulePO> allocRulePOS);
//
//	/**
//	 * 按创建方编码分页查询分账规则（按group_code聚合）
//	 */
//	@Select("""
//			<script>
//			SELECT MIN(id) AS id,
//			       MIN(input_date) AS input_date,
//			       MAX(update_date) AS update_date,
//			       MIN(rule_code) AS rule_code,
//			       biz_type,
//			       MIN(biz_name) AS biz_name,
//			       alloc_type,
//			       group_code,
//			       MIN(initiator_partner_code) AS initiator_partner_code,
//			       create_partner_code,
//			       biz_code,
//			       MIN(rule_config) AS rule_config,
//			       enable_flag,
//			       delete_flag
//			FROM alloc_rule
//			WHERE create_partner_code = #{partnerCode}
//			  AND delete_flag = 0
//			<if test="bizType != null">
//			  AND biz_type = #{bizType}
//			</if>
//			<if test="bizName != null and bizName != ''">
//			  AND biz_name LIKE CONCAT('%', #{bizName}, '%')
//			</if>
//			<if test="enableFlag != null">
//			  AND enable_flag = #{enableFlag}
//			</if>
//			GROUP BY group_code, biz_type, alloc_type, create_partner_code, biz_code, enable_flag, delete_flag
//			ORDER BY MAX(input_date) DESC
//			</script>
//			""")
//	IPage<AllocRule> selectPageByCreatePartnerCode(Page<AllocRule> page,
//			@Param("partnerCode") String partnerCode,
//			@Param("bizType") Integer bizType,
//			@Param("bizName") String bizName,
//			@Param("enableFlag") Integer enableFlag);
//
//	/**
//	 * 按JSON中allocPartnerCode分页查询分账规则（按group_code聚合）
//	 */
//	@Select("""
//			<script>
//			SELECT MIN(id) AS id,
//			       MIN(input_date) AS input_date,
//			       MAX(update_date) AS update_date,
//			       MIN(rule_code) AS rule_code,
//			       biz_type,
//			       MIN(biz_name) AS biz_name,
//			       alloc_type,
//			       group_code,
//			       MIN(initiator_partner_code) AS initiator_partner_code,
//			       MIN(create_partner_code) AS create_partner_code,
//			       biz_code,
//			       MIN(rule_config) AS rule_config,
//			       enable_flag,
//			       delete_flag
//			FROM alloc_rule
//			WHERE JSON_SEARCH(rule_config, 'all', #{partnerCode}, NULL, '$[*].allocPartnerMerchantList[*].allocPartnerCode') IS NOT NULL
//			  AND delete_flag = 0
//			<if test="bizType != null">
//			  AND biz_type = #{bizType}
//			</if>
//			<if test="bizName != null and bizName != ''">
//			  AND biz_name LIKE CONCAT('%', #{bizName}, '%')
//			</if>
//			<if test="enableFlag != null">
//			  AND enable_flag = #{enableFlag}
//			</if>
//			GROUP BY group_code, biz_type, alloc_type, create_partner_code, biz_code, enable_flag, delete_flag
//			ORDER BY MAX(input_date) DESC
//			</script>
//			""")
//	IPage<AllocRule> selectPageByAllocPartnerCode(Page<AllocRule> page,
//			@Param("partnerCode") String partnerCode,
//			@Param("bizType") Integer bizType,
//			@Param("bizName") String bizName,
//			@Param("enableFlag") Integer enableFlag);
//
//	/**
//	 * 按group_code统计每个分组的不同allocMerchantCode数量
//	 */
//	@Select("""
//			<script>
//			SELECT ar.group_code AS groupCode,
//			       COUNT(DISTINCT json_data.alloc_merchant_code) AS count
//			FROM alloc_rule ar,
//			     JSON_TABLE(ar.rule_config, '$[*].allocPartnerMerchantList[*]'
//			         COLUMNS(alloc_merchant_code VARCHAR(50) PATH '$.allocMerchantCode')
//			     ) AS json_data
//			WHERE ar.group_code IN
//			<foreach item="groupCode" collection="groupCodes" open="(" separator="," close=")">
//			    #{groupCode}
//			</foreach>
//			  AND ar.delete_flag = 0
//			GROUP BY ar.group_code
//			</script>
//			""")
//	List<GroupCodeMerchantCountDto> countAllocMerchantsByGroupCode(@Param("groupCodes") List<String> groupCodes);
//
//	/**
//	 * 按创建方编码查询所有分账规则（不分页）
//	 */
//	@Select("""
//			<script>
//			SELECT id, input_date, update_date, rule_code, biz_type, biz_name, alloc_type,
//			       group_code, initiator_partner_code, create_partner_code, biz_code,
//			       rule_config, enable_flag, delete_flag
//			FROM alloc_rule
//			WHERE create_partner_code = #{partnerCode}
//			  AND delete_flag = 0
//			<if test="bizType != null">
//			  AND biz_type = #{bizType}
//			</if>
//			<if test="bizName != null and bizName != ''">
//			  AND biz_name LIKE CONCAT('%', #{bizName}, '%')
//			</if>
//			<if test="enableFlag != null">
//			  AND enable_flag = #{enableFlag}
//			</if>
//			ORDER BY input_date DESC
//			</script>
//			""")
//	List<AllocRule> selectAllByCreatePartnerCode(@Param("partnerCode") String partnerCode,
//			@Param("bizType") Integer bizType,
//			@Param("bizName") String bizName,
//			@Param("enableFlag") Integer enableFlag);
//
//	/**
//	 * 按JSON中allocPartnerCode查询所有分账规则（不分页）
//	 */
//	@Select("""
//			<script>
//			SELECT id, input_date, update_date, rule_code, biz_type, biz_name, alloc_type,
//			       group_code, initiator_partner_code, create_partner_code, biz_code,
//			       rule_config, enable_flag, delete_flag
//			FROM alloc_rule
//			WHERE JSON_SEARCH(rule_config, 'all', #{partnerCode}, NULL, '$[*].allocPartnerMerchantList[*].allocPartnerCode') IS NOT NULL
//			  AND delete_flag = 0
//			<if test="bizType != null">
//			  AND biz_type = #{bizType}
//			</if>
//			<if test="bizName != null and bizName != ''">
//			  AND biz_name LIKE CONCAT('%', #{bizName}, '%')
//			</if>
//			<if test="enableFlag != null">
//			  AND enable_flag = #{enableFlag}
//			</if>
//			ORDER BY input_date DESC
//			</script>
//			""")
//	List<AllocRule> selectAllByAllocPartnerCode(@Param("partnerCode") String partnerCode,
//			@Param("bizType") Integer bizType,
//			@Param("bizName") String bizName,
//			@Param("enableFlag") Integer enableFlag);
//
//	/**
//	 * 根据规则编码查询分账规则
//	 *
//	 * @param ruleCode 规则编码
//	 * @return 分账规则
//	 */
//	@Select("""
//			SELECT id, input_date, update_date, rule_code, biz_type, biz_name, alloc_type,
//			       group_code, initiator_partner_code, create_partner_code, biz_code,
//			       rule_config, enable_flag, delete_flag
//			FROM alloc_rule
//			WHERE rule_code = #{ruleCode}
//			LIMIT 1
//			""")
//	AllocRule selectByRuleCode(@Param("ruleCode") String ruleCode);
//
//    /**
//     * 批量根据规则编码查询分账规则
//     *
//     * @param ruleCodes 规则编码列表
//     * @return 分账规则列表
//     */
//    @Select("""
//            <script>
//            SELECT id, input_date, update_date, rule_code, biz_type, biz_name, alloc_type,
//                   group_code, initiator_partner_code, initiator_partner_name,
//                   create_partner_code, create_partner_name,
//                   source_partner_code, source_partner_name,
//                   alloc_partner_code, alloc_partner_name,
//                   biz_code, rule_config, enable_flag, delete_flag
//            FROM alloc_rule
//            WHERE rule_code IN
//            <foreach collection="ruleCodes" item="ruleCode" open="(" separator="," close=")">
//            	#{ruleCode}
//            </foreach>
//            </script>
//            """)
//    List<AllocRule> selectByRuleCodes(@Param("ruleCodes") List<String> ruleCodes);
//
//	/**
//	 * 查找匹配的分账规则
//	 *
//	 * 根据业务条件查找唯一匹配的分账规则，确保业务逻辑的准确性。
//	 * 使用原生SQL实现，提供更好的性能和可控性。
//	 *
//	 * @param initiatorPartnerCode 发起方伙伴编码
//	 * @param bizType 业务类型
//	 * @param allocType 分账类型
//	 * @param bizCode 业务编码
//	 * @return 匹配的分账规则，如果未找到返回null
//	 */
//	@Select("""
//			SELECT id, input_date, update_date, rule_code, biz_type, biz_name, alloc_type,
//			       group_code, initiator_partner_code, create_partner_code, biz_code,
//			       rule_config, enable_flag, delete_flag
//			FROM alloc_rule
//			WHERE initiator_partner_code = #{initiatorPartnerCode}
//			  AND biz_type = #{bizType}
//			  AND alloc_type = #{allocType}
//			  AND biz_code = #{bizCode}
//			  AND enable_flag = #{enableFlag}
//			  AND delete_flag = #{deleteFlag}
//			ORDER BY input_date DESC
//			LIMIT 1
//			""")
//	AllocRule findMatchingAllocRule(@Param("initiatorPartnerCode") String initiatorPartnerCode,
//			@Param("bizType") Integer bizType,
//			@Param("allocType") Integer allocType,
//			@Param("bizCode") String bizCode,
//			@Param("enableFlag") Integer enableFlag,
//			@Param("deleteFlag") Integer deleteFlag);
//
//    /**
//     * 分页查询分账规则组V2（按group_code聚合）
//     * <p>
//     * 按照 partnerCode 维度聚合查询分账规则组信息，返回每个组的基本信息和分配合作伙伴数量
//     * <p>
//     * 查询逻辑：先按创建方编码(create_partner_code)查询，查询不到时再按JSON配置中的allocPartnerCode查询
//     *
//     * @param page 分页对象
//     * @param partnerCode 合作方编码（必传）
//     * @param bizType 业务类型
//     * @param bizName 业务名称（模糊搜索）
//     * @param bizCode 业务编码
//     * @param enableFlag 启用标志
//     * @return 分页查询结果
//     * @since 2025-10-23
//     */
//    @Select("""
//            <script>
//            SELECT
//                biz_type AS bizType,
//                group_code AS groupCode,
//                MIN(input_date) AS createTime,
//                MAX(update_date) AS updateTime,
//                enable_flag AS enableFlag,
//                COUNT(DISTINCT alloc_partner_code) AS allocPartnerCount
//            FROM alloc_rule
//            WHERE delete_flag = 0
//              AND create_partner_code = #{partnerCode}
//            <if test="bizType != null">
//              AND biz_type = #{bizType}
//            </if>
//            <if test="bizName != null and bizName != ''">
//              AND biz_name LIKE CONCAT('%', #{bizName}, '%')
//            </if>
//            <if test="bizCode != null and bizCode != ''">
//              AND biz_code = #{bizCode}
//            </if>
//            <if test="enableFlag != null">
//              AND enable_flag = #{enableFlag}
//            </if>
//            GROUP BY group_code, biz_code, biz_type, enable_flag
//            ORDER BY MAX(update_date) DESC
//            </script>
//            """)
//    IPage<AllocRuleGroupResult> selectPageAllocRuleGroup(
//            Page<AllocRuleGroupResult> page,
//            @Param("partnerCode") String partnerCode,
//            @Param("bizType") Integer bizType,
//            @Param("bizName") String bizName,
//            @Param("bizCode") String bizCode,
//            @Param("enableFlag") Integer enableFlag);
//
//    /**
//     * 查询启用规则创建方的分账公司
//     * <p>
//     * 根据创建方编码查询该创建方下所有启用状态分账规则的分账公司列表。
//     * 按照创建方、分账公司、业务类型、业务编码四个维度进行聚合去重。
//     * </p>
//     *
//     * @param createPartnerCode 创建方编码
//     * @return 分账规则列表（聚合去重后）
//     * @since 2025-10-30
//     */
//    @Select("""
//            SELECT
//                create_partner_code,
//                alloc_partner_code,
//                biz_type,
//                MIN(biz_name) AS biz_name,
//                biz_code
//            FROM alloc_rule
//            WHERE create_partner_code = #{createPartnerCode}
//              AND enable_flag = 1
//              AND delete_flag = 0
//            GROUP BY create_partner_code, alloc_partner_code, biz_type, biz_code
//            ORDER BY alloc_partner_code, biz_type, biz_code
//            """)
//    List<AllocRule> selectAllocPartnersByCreator(@Param("createPartnerCode") String createPartnerCode);
//

    /**
     * 分页查询分账规则列表（按groupCode和initiatorPartnerCode分组）
     *
     * @param page 分页对象
     * @param bizType 业务类型
     * @param bizCode 业务编码
     * @param createPartnerCode 创建方编码
     * @param initiatorPartnerCode 支付发起方编码
     * @return 分页查询结果
     */
    @Select("""
            <script>
            SELECT
                biz_type AS bizType,
                group_code AS groupCode,
                initiator_partner_code AS initiatorPartnerCode,
                MIN(initiator_partner_name) AS initiatorPartnerName,
                COUNT(DISTINCT source_partner_code) AS sourcePartnerCount,
                MIN(input_date) AS inputDate,
                MAX(update_date) AS updateDate,
                MIN(enable_flag) AS enableFlag
            FROM alloc_rule
            WHERE delete_flag = 0
            <if test="bizType != null and bizType != ''">
              AND biz_type = #{bizType}
            </if>
            <if test="bizCode != null and bizCode != ''">
              AND biz_code = #{bizCode}
            </if>
            <if test="createPartnerCode != null and createPartnerCode != ''">
              AND create_partner_code = #{createPartnerCode}
            </if>
            <if test="initiatorPartnerCode != null and initiatorPartnerCode != ''">
              AND initiator_partner_code = #{initiatorPartnerCode}
            </if>
            GROUP BY group_code, initiator_partner_code, biz_type
            ORDER BY MAX(update_date) DESC
            </script>
            """)
    IPage<PageQueryAllocRuleListQueryResult> selectPageAllocRuleList(
            Page<PageQueryAllocRuleListQueryResult> page,
            @Param("bizType") Integer bizType,
            @Param("bizCode") String bizCode,
            @Param("createPartnerCode") String createPartnerCode,
            @Param("initiatorPartnerCode") String initiatorPartnerCode);
} 