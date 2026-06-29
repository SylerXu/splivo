package io.splivo.settlement.app.rule.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 查询分账规则组响应DTO
 * <p>
 * 四层嵌套结构：支付发起方 → 订单来源方 → 分账方 → 分账规则项
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/28
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QueryAllocRuleGroupDto {

    /**
     * 业务类型
     */
    private Integer bizType;

    /**
     * 业务类型名称
     */
    private String bizTypeName;

    /**
     * 业务名称
     */
    private String bizName;

    /**
     * 业务编码
     */
    private String bizCode;

    /**
     * 分组编码
     */
    private String groupCode;

    /**
     * 创建方伙伴编码
     */
    private String createPartnerCode;

    /**
     * 创建方伙伴名称
     */
    private String createPartnerName;

    /**
     * 支付发起方列表（第1层）
     */
    private List<InitiatorPartnerDto> initiatorPartnerList;

    /**
     * 支付发起方DTO（第1层）
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class InitiatorPartnerDto {

        /**
         * 支付发起方编码
         */
        private String initiatorPartnerCode;

        /**
         * 支付发起方名称
         */
        private String initiatorPartnerName;

        /**
         * 订单来源方列表（第2层）
         */
        private List<SourcePartnerDto> sourcePartnerList;
    }

    /**
     * 订单来源方DTO（第2层）
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SourcePartnerDto {

        /**
         * 订单来源方编码
         */
        private String sourcePartnerCode;

        /**
         * 订单来源方名称
         */
        private String sourcePartnerName;

        /**
         * 分账方列表（第3层）
         */
        private List<AllocPartnerDto> allocPartnerList;
    }

    /**
     * 分账方DTO（第3层）
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AllocPartnerDto {

        /**
         * 分账方编码
         */
        private String allocPartnerCode;

        /**
         * 分账方名称
         */
        private String allocPartnerName;

        /**
         * 分账类型
         */
        private Integer allocType;

        /**
         * 分账类型名称
         */
        private String allocTypeName;

        /**
         * 分账规则项列表（第4层）
         */
        private List<AllocRuleItemDto> allocRuleItemList;
    }

    /**
     * 分账规则项DTO（第4层）
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AllocRuleItemDto {

        /**
         * 规则编码
         */
        private String ruleCode;

        /**
         * 受账方伙伴编码
         */
        private String acquiredPartnerCode;

        /**
         * 受账方伙伴名称
         */
        private String acquiredPartnerName;

        /**
         * 受账商户编码
         */
        private String acquiredMerchantCode;

        /**
         * 受账商户名称
         */
        private String acquiredMerchantName;

        /**
         * 受账渠道组织（如：ALIPAY, WECHAT）
         */
        private String acquiredChannelOrg;

        /**
         * 分账比例
         */
        private String allocRatio;
    }
}
