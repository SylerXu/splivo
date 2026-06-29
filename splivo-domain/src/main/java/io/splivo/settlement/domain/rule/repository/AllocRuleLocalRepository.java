package io.splivo.settlement.domain.rule.repository;

import java.util.List;

import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.domain.alloc.context.AllocRuleMatchContext;
import io.splivo.settlement.domain.alloc.value.AllocRule;


/**
 * 分账规则本地缓存查询仓储接口（领域层定义）
 * <p>
 * 职责：提供基于本地缓存的分账规则查询能力
 * <p>
 * 设计说明：
 * - 领域层定义接口契约，基础设施层提供具体实现
 * - 缓存策略对领域层透明，由基础设施层决定
 * - 查询失败时自动降级到数据库直查
 *
 * @author cyborgee
 * @since 2025-12-17
 */
public interface AllocRuleLocalRepository {


    /**
     * 查询匹配的分账规则（带本地缓存）
     * <p>
     * 查询流程：
     * 1. 根据规则维度生成缓存Key
     * 2. 先查询本地缓存
     * 3. 缓存未命中则查询数据库并缓存
     * 4. 在代码层面根据sourcePartnerCodeSet进行过滤和校验
     *
     * @param context 分账规则匹配上下文
     * @return 匹配的分账规则列表
     * @throws BizException 当规则未找到或部分来源方未匹配时抛出异常
     */
    List<AllocRule> findMatchingRulesWithCache(AllocRuleMatchContext context);
}

