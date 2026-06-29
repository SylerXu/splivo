package io.splivo.settlement.domain.alloc.bo;

import java.util.List;

import io.splivo.settlement.domain.alloc.value.AllocRule;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.collections4.IterableUtils;

/**
 * 分账规则与首个配置项的组合BO
 * <p>
 * 用于V2版本的分账订单拆分逻辑。
 * 由于V2版本的allocRule按allocPartnerCode维度存储，每条规则的ruleConfig是一个扁平化的商户数组。
 * 在订单拆分时，对于同一个sourcePartnerCode，会查询到多条allocRule（每个分账公司一条）。
 * 此BO用于将每条allocRule与其ruleConfig中的第一个商户配置项（包含分账比例、收款公司信息）组合在一起，
 * 便于后续的末尾补差算法按规则组进行金额拆分。
 * </p>
 *
 * @author Cyborg
 * @since 2025/10/21
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AllocRuleWithFirstItemBo {

    /**
     * 分账规则记录
     */
    private AllocRule allocRule;

    /**
     * 该规则的第一个商户配置项
     * 包含：分账比例、收款公司编码/名称、收单商户编码/名称、渠道组织等
     */
    private AllocRuleItemV2Bo firstItem;


    public AllocRuleWithFirstItemBo(AllocRule allocRule, List<AllocRuleItemV2Bo> ruleItems) {
        this.allocRule = allocRule;
        this.firstItem = IterableUtils.first(ruleItems);
    }
}

