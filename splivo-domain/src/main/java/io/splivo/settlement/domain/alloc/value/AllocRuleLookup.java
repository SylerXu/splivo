package io.splivo.settlement.domain.alloc.value;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.core.type.TypeReference;
import com.google.common.collect.Maps;
import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.error.AllocFlowErrorCodeEnum;
import io.splivo.settlement.common.util.BizExceptionUtils;
import io.splivo.settlement.common.util.JacksonUtils;
import io.splivo.settlement.common.util.StreamUtils;
import io.splivo.settlement.domain.alloc.bo.AllocRuleItemV2Bo;
import io.splivo.settlement.domain.alloc.bo.AllocRuleWithFirstItemBo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;

/**
 * 分账规则查找表
 * <p>
 * 将规则列表按多个维度预建索引，供工厂在拆分和聚合时快速查找。
 * </p>
 */
@Slf4j
public class AllocRuleLookup {

    /**
     * 规则配置索引：key=ruleCode, value=规则与首个配置项的组合
     */
    private final Map<String, AllocRuleWithFirstItemBo> ruleConfigByCode;

    /**
     * 来源方索引：key=sourcePartnerCode, value=该来源方对应的所有分账规则
     */
    private final Map<String, List<AllocRule>> rulesBySourcePartner;

    /**
     * 分账方索引：key=allocPartnerCode, value=该分账方对应的所有分账规则
     */
    private final Map<String, List<AllocRule>> rulesByAllocPartner;

    private AllocRuleLookup(List<AllocRule> allocRules) {
        this.ruleConfigByCode = buildRuleConfigByCode(allocRules);
        this.rulesBySourcePartner = StreamUtils.groupBy(allocRules, AllocRule::getSourcePartnerCode);
        this.rulesByAllocPartner = StreamUtils.groupBy(allocRules, AllocRule::getAllocPartnerCode);
    }

    public static AllocRuleLookup of(List<AllocRule> allocRules) {
        return new AllocRuleLookup(allocRules);
    }

    public Map<String, List<AllocRule>> getRulesByAllocPartner() {
        return rulesByAllocPartner;
    }

    /**
     * 按来源方编码查找匹配的分账规则列表（按规则编码排序）
     *
     * @param sourcePartnerCode 来源方编码
     * @return 排序后的分账规则列表，不存在则返回空列表
     */
    public List<AllocRule> findRulesBySourcePartner(String sourcePartnerCode) {
        var rules = rulesBySourcePartner.get(sourcePartnerCode);
        if (rules == null) {
            return List.of();
        }
        return rules.stream().sorted(Comparator.comparing(AllocRule::getRuleCode)).toList();
    }

    /**
     * 按规则编码查找规则与首个配置项的组合
     *
     * @param ruleCode 规则编码
     * @return 规则与首个配置项的组合，不存在返回 null
     */
    public AllocRuleWithFirstItemBo findRuleWithFirstItem(String ruleCode) {
        return ruleConfigByCode.get(ruleCode);
    }

    /**
     * 解析规则配置JSON，按 ruleCode 建立索引
     * <p>
     * 每条规则的 ruleConfig 是 JSON 数组，取第一个配置项与规则组合存入索引。
     * 后续如需按支付渠道等条件取不同配置项，在此方法扩展即可。
     * </p>
     */
    private Map<String, AllocRuleWithFirstItemBo> buildRuleConfigByCode(List<AllocRule> allocRules) {
        Map<String, AllocRuleWithFirstItemBo> result = Maps.newHashMapWithExpectedSize(allocRules.size());
        for (AllocRule rule : allocRules) {
            try {
                List<AllocRuleItemV2Bo> ruleItems = JacksonUtils.toBean(rule.getRuleConfig(), new TypeReference<>() {
                });
                if (CollectionUtils.isNotEmpty(ruleItems)) {
                    result.put(rule.getRuleCode(), new AllocRuleWithFirstItemBo(rule, ruleItems));
                }
            }
            catch (Exception e) {
                log.error("分账规则配置JSON解析失败V2 | ruleCode={}, ruleConfig={} | 异常信息：{}",
                        rule.getRuleCode(), rule.getRuleConfig(), BizExceptionUtils.formatException(e));
                throw new BizException(AllocFlowErrorCodeEnum.RULE_CONFIG_PARSE_ERROR);
            }
        }
        return result;
    }
}
