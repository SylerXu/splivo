package io.splivo.settlement.domain.alloc.bo;

import java.math.BigDecimal;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@Data
@Slf4j
public class AllocRuleItemV2Bo {
    /**
     * 收单方公司编码
     */
    private String acquiredPartnerCode;

    /**
     * 收单方公司名称
     */
    private String acquiredPartnerName;

    /**
     * 收单商户编码
     */
    private String acquiredMerchantCode;

    /**
     * 收单商户名称
     */
    private String acquiredMerchantName;

    /**
     * 收单渠道组织（如：ALIPAY, WECHAT）
     */
    private String acquiredChannelOrg;

    /**
     * 分账比例
     */
    private BigDecimal allocRatio;
}