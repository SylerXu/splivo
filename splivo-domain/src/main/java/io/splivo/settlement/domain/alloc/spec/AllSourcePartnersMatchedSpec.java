package io.splivo.settlement.domain.alloc.spec;

import java.util.List;
import java.util.Set;

import com.google.common.collect.Sets;
import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.error.AllocFlowErrorCodeEnum;
import io.splivo.settlement.common.util.StreamUtils;
import io.splivo.settlement.domain.alloc.context.CreateAllocOrderContext;
import io.splivo.settlement.domain.alloc.value.AllocRule;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;

/**
 * 规格：所有来源方必须匹配到分账规则
 */
@Slf4j
public class AllSourcePartnersMatchedSpec {

    private final String initiatorPartnerCode;

    private final String bizType;

    private final String bizCode;

    private final Set<String> sourcePartnerCodes;

    public AllSourcePartnersMatchedSpec(CreateAllocOrderContext context) {
        this.initiatorPartnerCode = context.getInitiatorPartnerCode();
        this.bizType = String.valueOf(context.getBizType());
        this.bizCode = context.getBizCode();
        this.sourcePartnerCodes = StreamUtils.mapToSet(
                context.getSourceOrderItems(),
                CreateAllocOrderContext.SourceOrderItem::sourcePartnerCode
        );
    }

    /**
     * 确保所有来源方都匹配到分账规则，不满足则抛出业务异常
     *
     * @param allocRules 已查询到的分账规则列表
     */
    public void ensureAllMatched(List<AllocRule> allocRules) {
        if (CollectionUtils.isEmpty(allocRules)) {
            log.error("未找到匹配的分账规则 | 发起方={}, 业务类型={}, 业务编码={}, 来源方={}",
                    initiatorPartnerCode, bizType, bizCode, sourcePartnerCodes);
            throw new BizException(AllocFlowErrorCodeEnum.RULE_NOT_FOUND);
        }

        Set<String> unmatchedCodes = Sets.difference(
                sourcePartnerCodes,
                StreamUtils.mapToSet(allocRules, AllocRule::getSourcePartnerCode)
        );
        if (!unmatchedCodes.isEmpty()) {
            log.error("部分来源方未匹配到分账规则 | 发起方={}, 业务类型={}, 业务编码={}, 未匹配的来源方={}",
                    initiatorPartnerCode, bizType, bizCode, unmatchedCodes);
            throw new BizException(AllocFlowErrorCodeEnum.RULE_NOT_FOUND);
        }
    }
}
