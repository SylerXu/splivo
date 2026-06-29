package io.splivo.settlement.app.rule.command;

import java.math.BigDecimal;
import java.util.List;

import lombok.Builder;
import lombok.Getter;

/**
 * 编辑支付发起方分账规则命令（Application层输入）
 * <p>
 * 从Request转换而来，不包含框架注解，用于Application层业务处理
 * </p>
 *
 * @author Cyborg
 * @since 2025/11/28
 */
@Getter
@Builder
public class EditInitiatorAllocRuleCommand {

    /**
     * 业务类型：1-联合追缴，2-包月
     */
    private Integer bizType;

    /**
     * 业务名称
     */
    private String bizName;

    /**
     * 业务编码：联合追缴的库ID或车场编号
     */
    private String bizCode;

    /**
     * 分组编码，用于对分账规则进行分组管理
     */
    private String groupCode;

    /**
     * 分账规则创建方编码
     */
    private String createPartnerCode;

    /**
     * 分账规则创建方名称
     */
    private String createPartnerName;

    /**
     * 支付发起方信息（编辑场景下每次只编辑一个支付发起方）
     */
    private InitiatorPartner initiatorPartner;

    /**
     * 启用标志：0-禁用，1-启用
     */
    private Integer enableFlag;

    /**
     * 支付发起方信息
     */
    @Getter
    @Builder
    public static class InitiatorPartner {

        /**
         * 支付发起方编码
         */
        private String initiatorPartnerCode;

        /**
         * 支付发起方名称
         */
        private String initiatorPartnerName;

        /**
         * 订单来源方列表
         */
        private List<SourcePartner> sourcePartnerList;
    }

    /**
     * 订单来源方信息
     */
    @Getter
    @Builder
    public static class SourcePartner {
        /**
         * 订单来源方编码，标识订单的来源渠道
         */
        private String sourcePartnerCode;

        /**
         * 订单来源方名称
         */
        private String sourcePartnerName;

        /**
         * 分账方列表，配置该订单来源方下的所有分账方及其分账规则
         */
        private List<AllocPartner> allocPartnerList;
    }

    /**
     * 分账方信息
     */
    @Getter
    @Builder
    public static class AllocPartner {

        /**
         * 分账类型：1-线上，2-线下
         */
        private Integer allocType;

        /**
         * 分账方公司编码
         */
        private String allocPartnerCode;

        /**
         * 分账方公司名称
         */
        private String allocPartnerName;

        /**
         * 分账规则项列表，定义该分账方下的收单方信息及分账比例
         */
        private List<AllocRuleItem> allocRuleItemList;
    }

    /**
     * 分账规则项
     */
    @Getter
    @Builder
    public static class AllocRuleItem {

        /**
         * 收单方公司编码
         */
        private String acquiredPartnerCode;

        /**
         * 收单方公司名称
         */
        private String acquiredPartnerName;

        /**
         * 收单方商户编码
         */
        private String acquiredMerchantCode;

        /**
         * 收单方商户名称
         */
        private String acquiredMerchantName;

        /**
         * 收单渠道机构，如：ALIPAY-支付宝，WECHAT-微信支付
         */
        private String acquiredChannelOrg;

        /**
         * 分账比例（百分制，精确到小数点后4位，取值范围：0.0000 ~ 1.0000）
         */
        private BigDecimal allocRatio;
    }
}
