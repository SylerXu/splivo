package io.splivo.settlement.app.payment.dto;

import java.math.BigDecimal;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import io.splivo.settlement.common.util.BizExceptionUtils;
import io.splivo.settlement.common.util.JacksonUtils;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Strings;

/**
 * @author Cyborg
 * @since 2026/1/23 17:57
 */
@Slf4j
@Data
@Accessors(chain = true)
public class AllocRuleItemDto {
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


    /**
     * 从 JSON 中解析规则并匹配
     */
    public static AllocRuleItemDto matchRule(String ruleConfigJson, String partnerCode, String channelOrgName) {
        try {
            var ruleItems = JacksonUtils.toBean(ruleConfigJson, new TypeReference<List<AllocRuleItemDto>>() {
            });
            if (CollectionUtils.isEmpty(ruleItems)) {
                log.warn("规则配置为空 | ruleConfigJson={}", ruleConfigJson);
                return null;
            }
            return ruleItems.stream()
                    .filter(item -> item.matches(partnerCode, channelOrgName))
                    .findFirst()
                    .orElse(null);
        }
        catch (Exception e) {
            log.error("解析规则配置失败 | ruleConfigJson={} | 异常信息：{}",
                    ruleConfigJson, BizExceptionUtils.formatException(e));
            return null;
        }
    }

    /**
     * 判断当前规则是否匹配指定 partnerCode 和 channelOrgName
     */
    public boolean matches(String partnerCode, String channelOrgName) {

        return Strings.CS.equals(this.acquiredPartnerCode, partnerCode)
                && Strings.CS.equals(this.acquiredChannelOrg, channelOrgName);
    }


    /**
     * 根据当前规则生成更新后的 remark JSON
     */
    public String buildUpdatedRemark(String originalRemark) {
        try {
            AllocOrderRemarkDto allocOrderRemarkBo;
            if (StringUtils.isNotEmpty(originalRemark)) {
                allocOrderRemarkBo = JacksonUtils.toBean(originalRemark, AllocOrderRemarkDto.class);
            }
            else {
                allocOrderRemarkBo = new AllocOrderRemarkDto();
            }

            // 添加 matchedRuleItem 字段
            allocOrderRemarkBo.setAcquiredPartnerMerchant(AcquiredPartnerMerchantDto.copyOf(this));

            return JacksonUtils.toJson(allocOrderRemarkBo);
        }
        catch (Exception e) {
            log.warn("构建remark JSON失败，使用原始remark | originalRemark={}, error={}", originalRemark, e.getMessage());
            return originalRemark;
        }
    }
}
