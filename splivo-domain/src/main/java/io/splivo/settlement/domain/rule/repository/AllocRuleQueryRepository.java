package io.splivo.settlement.domain.rule.repository;

import java.util.List;

import io.splivo.settlement.common.core.PageParam;
import io.splivo.settlement.common.core.PageResult;
import io.splivo.settlement.domain.alloc.value.AllocRule;
import io.splivo.settlement.domain.rule.value.PageQueryAllocRuleListQueryResult;
import io.splivo.settlement.domain.rule.value.QueryAllocPartnerQueryResult;
import io.splivo.settlement.domain.rule.value.QueryAllocRuleGroupQueryResult;
import io.splivo.settlement.domain.rule.value.QueryInitiatorAllocRuleDetailQueryResult;

/**
 * 分账规则查询仓储接口（领域层定义）
 * <p>
 * 职责：提供分账规则的查询能力，遵循CQRS架构
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/24
 */
public interface AllocRuleQueryRepository {

    /**
     * 分页查询分账规则列表（按groupCode和initiatorPartnerCode分组统计）
     *
     * @param bizType 业务类型（可选）
     * @param bizCode 业务编码（可选）
     * @param createPartnerCode 创建方编码（可选）
     * @param initiatorPartnerCode 支付发起方编码（可选）
     * @param deleteFlag 删除标志
     * @param pageParam 分页参数
     * @return 分页查询结果
     */
    PageResult<PageQueryAllocRuleListQueryResult> pageQueryAllocRuleList(
            Integer bizType,
            String bizCode,
            String createPartnerCode,
            String initiatorPartnerCode,
            Integer deleteFlag,
            PageParam pageParam
    );

    /**
     * 根据合作方编码查询分账规则
     * <p>
     * 查询条件：create_partner_code = partnerCode AND delete_flag = 0
     * </p>
     *
     * @param partnerCode 合作方编码
     * @return 分账规则查询结果列表
     */
    List<QueryAllocPartnerQueryResult> findByPartnerCode(String partnerCode);

    /**
     * 根据分组编码和支付发起方编码查询分账规则详情
     * <p>
     * 查询条件：group_code = groupCode AND initiator_partner_code = initiatorPartnerCode AND delete_flag = 0
     * 按 rule_code 升序排序
     * </p>
     *
     * @param groupCode 分组编码
     * @param initiatorPartnerCode 支付发起方编码
     * @return 分账规则详情查询结果列表
     */
    List<QueryInitiatorAllocRuleDetailQueryResult> findByGroupCodeAndInitiatorPartnerCode(
            String groupCode,
            String initiatorPartnerCode
    );

    /**
     * 根据规则编码列表查询分账规则
     * <p>
     * 用于批量查询规则信息，主要用于查询规则配置
     * </p>
     *
     * @param ruleCodes 规则编码列表
     * @return 分账规则列表
     */
    List<AllocRule> findByRuleCodes(List<String> ruleCodes);

    /**
     * 根据分组编码查询分账规则组详情
     * <p>
     * 查询条件：group_code = groupCode AND delete_flag = 0
     * 按 rule_code 升序排序
     * </p>
     *
     * @param groupCode 分组编码
     * @return 分账规则查询结果列表（扁平结构）
     */
    List<QueryAllocRuleGroupQueryResult> findByGroupCode(String groupCode);
}
