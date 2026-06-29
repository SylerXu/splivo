package io.splivo.settlement.infrastructure.repository;

import java.util.List;
import java.util.Set;
import java.util.function.Function;

import com.github.benmanes.caffeine.cache.Cache;
import io.splivo.settlement.common.enums.DeleteFlagEnum;
import io.splivo.settlement.common.enums.EnableFlagEnum;
import io.splivo.settlement.common.util.BizExceptionUtils;
import io.splivo.settlement.domain.alloc.context.AllocRuleMatchContext;
import io.splivo.settlement.domain.alloc.value.AllocRule;
import io.splivo.settlement.domain.rule.repository.AllocRuleLocalRepository;
import io.splivo.settlement.infrastructure.assembler.AllocRuleInfraAssembler;
import io.splivo.settlement.infrastructure.cache.rule.AllocRuleCacheDimension;
import io.splivo.settlement.infrastructure.cache.rule.AllocRuleCacheKeyGenerator;
import io.splivo.settlement.infrastructure.entity.AllocRulePO;
import io.splivo.settlement.infrastructure.mapper.convert.AllocRuleDomainConverter;
import io.splivo.settlement.infrastructure.mapper.manual.query.AllocRuleManualQueryMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

/**
 * @author Cyborg
 * @since 2026/1/24 15:54
 */
@Repository
@Slf4j
public class AllocRuleLocalRepositoryImpl implements AllocRuleLocalRepository {

    private final Cache<String, List<AllocRulePO>> cache;

    private final AllocRuleManualQueryMapper mapper;

    public AllocRuleLocalRepositoryImpl(
            @Qualifier("allocRuleCache") Cache<String, List<AllocRulePO>> cache,
            AllocRuleManualQueryMapper mapper) {
        this.cache = cache;
        this.mapper = mapper;
    }

    @Override
    public List<AllocRule> findMatchingRulesWithCache(AllocRuleMatchContext context) {
        // 1. 生成缓存Key（只包含规则维度）
        var dimension = AllocRuleInfraAssembler.toCacheDimension(context);
        var cacheKey = AllocRuleCacheKeyGenerator.generateAllocRuleCacheDimensionKey(dimension);

        // 2. 从缓存获取规则并过滤（未命中则查询数据库）
        try {
            var allRulesInCache = cache.get(cacheKey, loadAllocRulesByDimensionOnCacheMiss(dimension));

            // 3. 将基础设施实体转换为领域对象
            var domainRules = AllocRuleDomainConverter.INSTANCE.toDomainValue(allRulesInCache);

            // 4. 在代码层面根据sourcePartnerCodeSet进行过滤
            return filterRulesBySourcePartnerCodes(domainRules, context.sourcePartnerCodeSet());
        }
        catch (Exception e) {
            log.error("查询分账规则缓存异常，降级查询数据库 | cacheKey={}, error={}", cacheKey, BizExceptionUtils.formatException(e));
            return findMatchingRulesFromDatabase(context);
        }
    }

    /**
     * 根据sourcePartnerCodeSet过滤规则
     * <p>
     * 从全量规则中筛选出sourcePartnerCode匹配的规则
     *
     * @param allRules             全量规则列表（领域对象）
     * @param sourcePartnerCodeSet 来源方合作伙伴编码集合
     * @return 匹配的规则列表（领域对象）
     */
    private List<AllocRule> filterRulesBySourcePartnerCodes(
            List<AllocRule> allRules,
            Set<String> sourcePartnerCodeSet) {
        if (CollectionUtils.isEmpty(allRules)) {
            return List.of();
        }

        return allRules.stream()
                .filter(rule -> sourcePartnerCodeSet.contains(rule.getSourcePartnerCode()))
                .toList();
    }

    /**
     * 从数据库查询匹配的分账规则（降级方案）
     * <p>
     * 当缓存查询异常时，直接查询数据库获取匹配的规则
     *
     * @param context 分账规则匹配上下文
     * @return 匹配的分账规则列表（领域对象）
     */
    private List<AllocRule> findMatchingRulesFromDatabase(AllocRuleMatchContext context) {
        // 调用Mapper查询基础设施实体
        var infraRules = mapper.findMatchingAllocRulesV2(
                context.initiatorPartnerCode(),
                context.bizType(),
                context.bizCode(),
                context.sourcePartnerCodeSet(),
                EnableFlagEnum.ENABLED.getCode(),
                DeleteFlagEnum.NOT_DELETED.getCode()
        );

        // 转换为领域对象
        return AllocRuleDomainConverter.INSTANCE.toDomainValue(infraRules);
    }

    /**
     * 创建查询规则的函数
     * <p>
     * 用于缓存未命中时的数据库查询，根据命令中的维度信息查询规则
     *
     * @param dimension 缓存维度
     * @return 查询规则的函数（返回基础设施实体，用于缓存）
     */
    private Function<String, List<AllocRulePO>> loadAllocRulesByDimensionOnCacheMiss(AllocRuleCacheDimension dimension) {
        return key -> queryAllRulesFromDatabase(
                dimension.getInitiatorPartnerCode(),
                dimension.getBizType(),
                dimension.getBizCode());
    }

    /**
     * 从数据库查询规则维度下的所有规则
     * <p>
     * 查询条件：initiatorPartnerCode + bizType + bizCode + 已启用 + 未删除
     * 不包含sourcePartnerCode过滤，返回该维度下的全量规则
     *
     * @param initiatorPartnerCode 发起方合作伙伴编码
     * @param bizType              业务类型
     * @param bizCode              业务编码
     * @return 该维度下的所有分账规则列表（基础设施实体，用于缓存）
     */
    private List<AllocRulePO> queryAllRulesFromDatabase(
            String initiatorPartnerCode,
            Integer bizType,
            String bizCode) {
        var rules = mapper.findByInitiatorAndBizDimension(
                initiatorPartnerCode,
                bizType,
                bizCode,
                EnableFlagEnum.ENABLED.getCode(),
                DeleteFlagEnum.NOT_DELETED.getCode());

        log.info("从数据库查询分账规则 | initiatorPartnerCode={}, bizType={}, bizCode={}, 查询结果数量={}",
                initiatorPartnerCode, bizType, bizCode, rules.size());

        return rules;
    }
}
