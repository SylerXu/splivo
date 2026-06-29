package io.splivo.settlement.domain.alloc.bo;

import java.util.List;

import io.splivo.settlement.common.util.JacksonUtils;
import io.splivo.settlement.domain.alloc.value.AllocOrderItem;
import io.splivo.settlement.domain.alloc.value.AllocRule;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class AllocOrderRemarkBo {

    /**
     * 分账规则编码列表
     */
    private List<String> allocRuleCodeList;

    /**
     * 源订单来源方列表
     */
    private List<SourPartner> sourPartnerList;

    /**
     * 收单方商户信息
     */
    private AcquiredPartnerMerchantBo acquiredPartnerMerchant;

    /**
     * 分账公司名称
     */
    private String allocPartnerName;

    @Data
    public static class SourPartner {
        /**
         * 来源方编码
         */
        private String sourcePartCode;

        /**
         * 来源方名称
         */
        private String sourcePartName;


        public static SourPartner of(AllocOrderItem item) {
            return new SourPartner()
                    .setSourcePartCode(item.getSourcePartnerCode())
                    .setSourcePartName(item.getSourcePartnerName());
        }
    }


    /**
     * 从分账规则和首条明细构造备注对象
     */
    public static AllocOrderRemarkBo from(List<AllocRule> matchingRuleList, AllocOrderItem firstItem) {
        return new AllocOrderRemarkBo()
                .setAllocRuleCodeList(matchingRuleList.stream().map(AllocRule::getRuleCode).distinct().toList())
                .setAllocPartnerName(firstItem.getAllocPartnerName());
    }

    /**
     * 序列化为 JSON 字符串
     */
    public String toJson() {
        return JacksonUtils.toJson(this);
    }

}