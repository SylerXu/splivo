package io.splivo.settlement.domain.alloc.bo;

import lombok.Data;

/**
 * @author Cyborg
 * @since 2025/10/24 13:47
 */
@Data
public class AcquiredPartnerMerchantBo {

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
     * 复制AllocRuleItemV2Bo对象的属性到新的AcquiredPartnerMerchantBo对象
     * <p>将源对象中的收单方公司编码、名称，收单商户编码、名称以及收单渠道组织信息复制到新创建的目标对象中</p>
     *
     * @param source 源对象AllocRuleItemV2Bo实例，包含需要复制的属性信息
     * @return 返回复制后的AcquiredPartnerMerchantBo对象，如果源对象为null则返回null
     */
    public static AcquiredPartnerMerchantBo copyOf(AllocRuleItemV2Bo source) {
        if (source == null) {
            return null;
        }

        AcquiredPartnerMerchantBo target = new AcquiredPartnerMerchantBo();
        target.setAcquiredPartnerCode(source.getAcquiredPartnerCode());
        target.setAcquiredPartnerName(source.getAcquiredPartnerName());
        target.setAcquiredMerchantCode(source.getAcquiredMerchantCode());
        target.setAcquiredMerchantName(source.getAcquiredMerchantName());
        target.setAcquiredChannelOrg(source.getAcquiredChannelOrg());
        return target;
    }
}