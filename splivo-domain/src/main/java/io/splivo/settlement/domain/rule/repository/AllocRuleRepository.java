package io.splivo.settlement.domain.rule.repository;

import java.time.LocalDateTime;
import java.util.List;

import io.splivo.settlement.domain.rule.value.AllocRuleDbInfo;
import io.splivo.settlement.domain.rule.value.AllocRuleEntity;
import io.splivo.settlement.domain.rule.value.AllocRuleGroupEnableInfo;

/**
 * 分账规则仓库接口（领域层定义），这里初步设计没有将它按照CQRS架构拆分，因为这里操作太少了，等复杂起来最好按照CQRS架构拆分
 * <p>
 * 职责：提供分账规则的数据访问能力，不依赖具体实现
 * </p>
 *
 * @author Cyborg
 * @since 2025/11/14
 */
public interface AllocRuleRepository {

    /**
     * 查询已存在的分组信息（命令操作）
     * <p>
     * 根据业务维度（bizType、bizCode、createPartnerCode）查询是否已存在分组编码和启用标志。
     * 用于判断是首次添加还是增量添加，以及确定新规则的启用标志。
     * </p>
     *
     * @param bizType 业务类型
     * @param bizCode 业务编码
     * @param createPartnerCode 创建方编码
     * @return 分组信息（包含分组编码和启用标志），如果不存在返回null
     */
    AllocRuleGroupEnableInfo findExistingGroupInfo(Integer bizType, String bizCode, String createPartnerCode);

    /**
     * 检查支付发起方是否已存在（命令操作）
     * <p>
     * 根据业务维度（bizType、bizCode、createPartnerCode）和支付发起方编码，
     * 检查该支付发起方是否已经存在于该分组中。
     * </p>
     *
     * @param bizType 业务类型
     * @param bizCode 业务编码
     * @param createPartnerCode 创建方编码
     * @param initiatorPartnerCode 支付发起方编码
     * @return 如果支付发起方已存在返回true，否则返回false
     */
    boolean existsInitiatorPartner(Integer bizType, String bizCode, String createPartnerCode, String initiatorPartnerCode);


    /**
     * 批量保存分账规则（命令操作）
     * <p>
     * 将领域实体列表持久化到数据库
     * </p>
     *
     * @param allocRuleEntities 分账规则领域实体列表
     */
    void batchSaveAllocRules(List<AllocRuleEntity> allocRuleEntities);


    /**
     * 查询已存在的支付发起方分账规则（查询操作）
     * <p>
     * 用于编辑场景，查询指定分组编码和支付发起方编码下的已存在规则。
     * 返回QueryResult，隔离数据库实体变更的影响。
     * </p>
     *
     * @param groupCode 分组编码
     * @param initiatorPartnerCode 支付发起方编码
     * @return 分账规则查询结果列表
     */
    List<AllocRuleDbInfo> findExistingInitiatorAllocRules(String groupCode, String initiatorPartnerCode);

    /**
     * 归档旧规则并保存新规则（命令操作）
     * <p>
     * 在事务中执行：
     * 1. 根据ruleCode列表归档旧规则（逻辑删除）
     * 2. 批量保存新的规则实体列表（复用旧的创建时间）
     * </p>
     *
     * @param oldRuleCodes 旧规则的ruleCode列表
     * @param createTime 创建时间（编辑场景下复用旧的创建时间）
     * @param newAllocRuleEntities 新的分账规则领域实体列表
     */
    void archiveOldAndSaveNewAllocRules(List<String> oldRuleCodes, LocalDateTime createTime, List<AllocRuleEntity> newAllocRuleEntities);


    /**
     * 根据分组编码和支付发起方编码删除分账规则（命令操作）
     * <p>
     * 逻辑删除指定分组编码和支付发起方编码下的所有分账规则。
     * </p>
     *
     * @param groupCode 分组编码
     * @param initiatorPartnerCode 支付发起方编码
     */
    void deleteByGroupCodeAndInitiatorPartnerCode(String groupCode, String initiatorPartnerCode);

    /**
     * 根据分组编码更新启用标志（命令操作）
     * <p>
     * 更新指定分组编码下所有分账规则的启用标志。
     * </p>
     *
     * @param groupCode 分组编码
     * @param enableFlag 启用标志：0-禁用，1-启用
     */
    void updateEnableFlagByGroupCode(String groupCode, Integer enableFlag);

    /**
     * 根据分组编码查询分账规则列表（查询操作）
     * <p>
     * 用于启用/禁用场景，查询指定分组编码下的分账规则，获取bizType和bizCode。
     * 返回QueryResult，隔离数据库实体变更的影响。
     * </p>
     *
     * @param groupCode 分组编码
     * @return 分账规则查询结果列表
     */
    List<AllocRuleDbInfo> queryAllocRulesByGroupCode(String groupCode);
}