package io.splivo.settlement.infrastructure.mapper.manual.query;

import java.util.List;
import java.util.Set;

import io.splivo.settlement.domain.rule.value.AllocRuleGroupEnableInfo;
import io.splivo.settlement.infrastructure.entity.AllocRulePO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 分配规则查询Mapper接口（手动SQL）
 * <p>
 * 遵循CQRS架构，专门用于查询操作（只读）
 * 使用注解方式定义SQL语句，适用于复杂查询场景
 * </p>
 *
 * @author Cyborg
 * @since 2025/11/07
 */
@Mapper
public interface AllocRuleManualQueryMapper {


    /**
     * 根据规则编码查询分账规则（不考虑逻辑删除）
     * <p>
     * 使用唯一索引匹配，不过滤逻辑删除的数据
     * </p>
     *
     * @param ruleCode 规则编码
     * @return 分账规则，如果不存在则返回null
     */
    @Select("""
            SELECT id, input_date, update_date, rule_code, biz_type, biz_name, alloc_type,
                   group_code, initiator_partner_code, initiator_partner_name,
                   create_partner_code, create_partner_name,
                   source_partner_code, source_partner_name,
                   alloc_partner_code, alloc_partner_name,
                   biz_code, rule_config, enable_flag, delete_flag
            FROM alloc_rule
            WHERE rule_code = #{ruleCode}
            LIMIT 1
            """)
    AllocRulePO selectByRuleCode(@Param("ruleCode") String ruleCode);


    /**
     * 批量根据规则编码查询分账规则
     *
     * @param ruleCodes 规则编码列表
     * @return 分账规则列表
     */
    @Select("""
            <script>
            SELECT id, input_date, update_date, rule_code, biz_type, biz_name, alloc_type,
                   group_code, initiator_partner_code, initiator_partner_name,
                   create_partner_code, create_partner_name,
                   source_partner_code, source_partner_name,
                   alloc_partner_code, alloc_partner_name,
                   biz_code, rule_config, enable_flag, delete_flag
            FROM alloc_rule
            WHERE rule_code IN
            <foreach collection="ruleCodes" item="ruleCode" open="(" separator="," close=")">
            	#{ruleCode}
            </foreach>
            </script>
            """)
    List<AllocRulePO> selectByRuleCodes(@Param("ruleCodes") List<String> ruleCodes);

    /**
     * 查询已存在的分组编码和启用标志
     * <p>
     * 根据业务维度（bizType、bizCode、createPartnerCode）查询是否已存在分组编码和启用标志。
     * 用于判断是首次添加还是增量添加，以及确定新规则的启用标志。
     * </p>
     *
     * @param bizType 业务类型
     * @param bizCode 业务编码
     * @param createPartnerCode 创建方编码
     * @param deleteFlag 删除标志
     * @return 分组信息（包含分组编码和启用标志），如果不存在则返回null
     */
    @Select("""
            SELECT group_code AS groupCode, enable_flag AS enableFlag
            FROM alloc_rule
            WHERE biz_type = #{bizType}
              AND biz_code = #{bizCode}
              AND create_partner_code = #{createPartnerCode}
              AND delete_flag = #{deleteFlag}
            LIMIT 1
            """)
    AllocRuleGroupEnableInfo findExistingGroupInfo(
            @Param("bizType") Integer bizType,
            @Param("bizCode") String bizCode,
            @Param("createPartnerCode") String createPartnerCode,
            @Param("deleteFlag") Integer deleteFlag
    );

    /**
     * 检查支付发起方是否已存在
     * <p>
     * 根据业务维度（bizType、bizCode、createPartnerCode）和支付发起方编码，
     * 检查该支付发起方是否已经存在于该分组中。
     * </p>
     *
     * @param bizType 业务类型
     * @param bizCode 业务编码
     * @param createPartnerCode 创建方编码
     * @param initiatorPartnerCode 支付发起方编码
     * @param deleteFlag 删除标志
     * @return 存在的记录数（大于0表示存在）
     */
    @Select("""
            SELECT COUNT(1)
            FROM alloc_rule
            WHERE biz_type = #{bizType}
              AND biz_code = #{bizCode}
              AND create_partner_code = #{createPartnerCode}
              AND initiator_partner_code = #{initiatorPartnerCode}
              AND delete_flag = #{deleteFlag}
            LIMIT 1
            """)
    int countExistingInitiatorPartner(
            @Param("bizType") Integer bizType,
            @Param("bizCode") String bizCode,
            @Param("createPartnerCode") String createPartnerCode,
            @Param("initiatorPartnerCode") String initiatorPartnerCode,
            @Param("deleteFlag") Integer deleteFlag
    );


    /**
     * 根据分组编码和支付发起方编码查询分账规则列表
     * <p>
     * 用于编辑场景，查询指定分组编码和支付发起方编码下的已存在规则
     * </p>
     *
     * @param groupCode 分组编码
     * @param initiatorPartnerCode 支付发起方编码
     * @param deleteFlag 删除标志
     * @return 分账规则列表，按ruleCode升序排序
     */
    @Select("""
            SELECT id, input_date, update_date, rule_code, biz_type, biz_name, alloc_type,
                   group_code, initiator_partner_code, initiator_partner_name,
                   create_partner_code, create_partner_name,
                   source_partner_code, source_partner_name,
                   alloc_partner_code, alloc_partner_name,
                   biz_code, rule_config, enable_flag, delete_flag
            FROM alloc_rule
            WHERE group_code = #{groupCode}
              AND initiator_partner_code = #{initiatorPartnerCode}
              AND delete_flag = #{deleteFlag}
            ORDER BY rule_code ASC
            """)
    List<AllocRulePO> findByGroupCodeAndInitiatorPartnerCode(
            @Param("groupCode") String groupCode,
            @Param("initiatorPartnerCode") String initiatorPartnerCode,
            @Param("deleteFlag") Integer deleteFlag
    );

    /**
     * 根据合作方编码查询分账规则
     * <p>
     * 查询条件：create_partner_code = partnerCode AND delete_flag = 0
     * </p>
     *
     * @param partnerCode 合作方编码
     * @param deleteFlag 删除标志
     * @return 分账规则列表，按id降序排序
     */
    @Select("""
            SELECT id, input_date, update_date, rule_code, biz_type, biz_name, alloc_type,
                   group_code, initiator_partner_code, initiator_partner_name,
                   create_partner_code, create_partner_name,
                   source_partner_code, source_partner_name,
                   alloc_partner_code, alloc_partner_name,
                   biz_code, rule_config, enable_flag, delete_flag
            FROM alloc_rule
            WHERE create_partner_code = #{partnerCode}
              AND delete_flag = #{deleteFlag}
            ORDER BY id DESC
            """)
    List<AllocRulePO> findByPartnerCode(
            @Param("partnerCode") String partnerCode,
            @Param("deleteFlag") Integer deleteFlag
    );

    /**
     * 根据分组编码查询分账规则列表
     * <p>
     * 用于启用/禁用场景，查询指定分组编码下的分账规则
     * </p>
     *
     * @param groupCode 分组编码
     * @param deleteFlag 删除标志
     * @return 分账规则列表，按ruleCode升序排序
     */
    @Select("""
            SELECT id, input_date, update_date, rule_code, biz_type, biz_name, alloc_type,
                   group_code, initiator_partner_code, initiator_partner_name,
                   create_partner_code, create_partner_name,
                   source_partner_code, source_partner_name,
                   alloc_partner_code, alloc_partner_name,
                   biz_code, rule_config, enable_flag, delete_flag
            FROM alloc_rule
            WHERE group_code = #{groupCode}
              AND delete_flag = #{deleteFlag}
            ORDER BY rule_code ASC
            """)
    List<AllocRulePO> findByGroupCode(
            @Param("groupCode") String groupCode,
            @Param("deleteFlag") Integer deleteFlag
    );

    /**
     * 根据规则维度查询所有分账规则（用于缓存）
     * <p>
     * 查询维度：initiatorPartnerCode + bizType + bizCode
     * 不包含sourcePartnerCode过滤，返回该维度下的所有规则
     * 用于本地缓存全量加载，业务层根据sourcePartnerCodeSet进行过滤
     * </p>
     *
     * @param initiatorPartnerCode 发起方伙伴编码
     * @param bizType 业务类型
     * @param bizCode 业务编码
     * @param enableFlag 启用标志
     * @param deleteFlag 删除标志
     * @return 该维度下的所有分账规则列表，按ruleCode升序排序
     */
    @Select("""
            SELECT id, input_date, update_date, rule_code, biz_type, biz_name, alloc_type,
                   group_code, initiator_partner_code, initiator_partner_name,
                   create_partner_code, create_partner_name,
                   source_partner_code, source_partner_name,
                   alloc_partner_code, alloc_partner_name,
                   biz_code, rule_config, enable_flag, delete_flag
            FROM alloc_rule
            WHERE initiator_partner_code = #{initiatorPartnerCode}
              AND biz_type = #{bizType}
              AND biz_code = #{bizCode}
              AND enable_flag = #{enableFlag}
              AND delete_flag = #{deleteFlag}
            ORDER BY rule_code ASC
            """)
    List<AllocRulePO> findByInitiatorAndBizDimension(
            @Param("initiatorPartnerCode") String initiatorPartnerCode,
            @Param("bizType") Integer bizType,
            @Param("bizCode") String bizCode,
            @Param("enableFlag") Integer enableFlag,
            @Param("deleteFlag") Integer deleteFlag
    );

    /**
     * 查找匹配的分账规则列表V2
     * <p>
     * 查询维度：initiatorPartnerCode + bizType + bizCode + sourcePartnerCode (IN)
     * 返回多条allocRule记录（每个分账公司对应一条）
     * </p>
     *
     * @param initiatorPartnerCode 发起方伙伴编码
     * @param bizType 业务类型
     * @param bizCode 业务编码
     * @param sourcePartnerCodeSet 来源方伙伴编码集合
     * @param enableFlag 启用标志
     * @param deleteFlag 删除标志
     * @return 匹配的分账规则列表，按ruleCode升序排序
     */
    @Select("""
            <script>
            SELECT id, input_date, update_date, rule_code, biz_type, biz_name, alloc_type,
                   group_code, initiator_partner_code, initiator_partner_name,
                   create_partner_code, create_partner_name,
                   source_partner_code, source_partner_name,
                   alloc_partner_code, alloc_partner_name,
                   biz_code, rule_config, enable_flag, delete_flag
            FROM alloc_rule
            WHERE initiator_partner_code = #{initiatorPartnerCode}
              AND biz_type = #{bizType}
              AND biz_code = #{bizCode}
              AND source_partner_code IN
              <foreach collection="sourcePartnerCodeSet" item="code" open="(" separator="," close=")">
                  #{code}
              </foreach>
              AND enable_flag = #{enableFlag}
              AND delete_flag = #{deleteFlag}
            ORDER BY rule_code ASC
            </script>
            """)
    List<AllocRulePO> findMatchingAllocRulesV2(
            @Param("initiatorPartnerCode") String initiatorPartnerCode,
            @Param("bizType") Integer bizType,
            @Param("bizCode") String bizCode,
            @Param("sourcePartnerCodeSet") Set<String> sourcePartnerCodeSet,
            @Param("enableFlag") Integer enableFlag,
            @Param("deleteFlag") Integer deleteFlag
    );

}
