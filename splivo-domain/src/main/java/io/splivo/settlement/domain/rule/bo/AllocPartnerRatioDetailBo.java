package io.splivo.settlement.domain.rule.bo;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 分账公司分账比例明细BO
 * 用于记录单个分账公司的分账比例详情
 *
 * @author Cyborg
 * @since 2025/10/21
 */
@Getter
@AllArgsConstructor
public class AllocPartnerRatioDetailBo {

    /**
     * 分账公司编码
     */
    private final String allocPartnerCode;

    /**
     * 分账公司名称
     */
    private final String allocPartnerName;

    /**
     * 分账比例
     */
    private final BigDecimal ratio;

    @Override
    public String toString() {
        return String.format("%s(%s):%.4f", allocPartnerName, allocPartnerCode, ratio);
    }
}

