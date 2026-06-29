package io.splivo.settlement.domain.rule.entity;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

import io.splivo.settlement.common.enums.AllocTypeEnum;
import io.splivo.settlement.common.enums.BizTypeEnum;
import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.error.AllocRuleErrorCodeEnum;
import io.splivo.settlement.domain.rule.bo.SourcePartnerRatioInfoBo;
import lombok.Builder;
import lombok.Getter;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.collections4.IterableUtils;
import org.apache.commons.lang3.StringUtils;

/**
 * 支付发起方分账规则领域实体
 *
 * @author Cyborg
 * @since 2026/1/24 11:47
 */
@Getter
@Builder
public class InitiatorAllocRule {

    private static final String SOURCE_UNIQUE_KEY_FORMAT = "%s-%s";

    /**
     * 分组编码，用于对分账规则进行分组管理
     */
    private String groupCode;

    /**
     * 启用标志：0-禁用，1-启用
     */
    private Integer enableFlag;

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
     * 分账规则创建方编码
     */
    private String createPartnerCode;

    /**
     * 分账规则创建方名称
     */
    private String createPartnerName;

    /**
     * 支付发起方信息（新增场景下每次只新增一个支付发起方）
     */
    private InitiatorPartner initiatorPartner;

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

        /**
         * 校验分账方自身的业务规则
         * <p>
         * 包括：allocType 合法性、微信/支付宝共存约束、ruleItemList 扁平化约束
         * </p>
         */
        public void validate() {
            validateAllocType();
            validateChannelCoexistence();
            validateRuleItemConstraints();
        }

        /**
         * 校验分账类型合法性
         */
        private void validateAllocType() {
            if (!AllocTypeEnum.isValidCode(allocType)) {
                throw new BizException(AllocRuleErrorCodeEnum.INVALID_ALLOC_TYPE);
            }
        }

        /**
         * 校验微信、支付宝渠道必须同时存在
         * <p>
         * 规则：若配置了微信或支付宝其中一个，则另一个也必须存在
         * </p>
         */
        private void validateChannelCoexistence() {
            if (CollectionUtils.isEmpty(allocRuleItemList)) {
                throw new BizException(AllocRuleErrorCodeEnum.ALLOC_RATIO_VALIDATION_FAILED);
            }

            var channelOrgSet = allocRuleItemList.stream()
                    .map(AllocRuleItem::getAcquiredChannelOrg)
                    .filter(StringUtils::isNotBlank)
                    .collect(Collectors.toSet());

            if (channelOrgSet.contains("微信") != channelOrgSet.contains("支付宝")) {
                throw new BizException(AllocRuleErrorCodeEnum.WECHAT_ALIPAY_MUST_COEXIST);
            }
        }

        /**
         * 校验 ruleItemList 扁平化设计约束
         * <p>
         * 约束规则：
         * <ul>
         *   <li>allocRatio、acquiredPartnerCode、acquiredPartnerName 必须与第一个元素相同</li>
         *   <li>acquiredChannelOrg 必须唯一，不能重复</li>
         * </ul>
         * </p>
         */
        private void validateRuleItemConstraints() {
            var firstItem = allocRuleItemList.get(0);
            var seenChannelOrgSet = new HashSet<String>();
            for (var ruleItem : allocRuleItemList) {
                if (ruleItem.getAllocRatio().compareTo(firstItem.getAllocRatio()) != 0) {
                    throw new BizException(AllocRuleErrorCodeEnum.ALLOC_RATIO_VALIDATION_FAILED);
                }
                if (!ruleItem.getAcquiredPartnerCode().equals(firstItem.getAcquiredPartnerCode())) {
                    throw new BizException(AllocRuleErrorCodeEnum.ALLOC_RATIO_VALIDATION_FAILED);
                }
                if (!ruleItem.getAcquiredPartnerName().equals(firstItem.getAcquiredPartnerName())) {
                    throw new BizException(AllocRuleErrorCodeEnum.ALLOC_RATIO_VALIDATION_FAILED);
                }
                if (!seenChannelOrgSet.add(ruleItem.getAcquiredChannelOrg())) {
                    throw new BizException(AllocRuleErrorCodeEnum.ALLOC_RATIO_VALIDATION_FAILED);
                }
            }
        }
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

    /**
     * 新增场景自校验
     * <p>
     * 校验业务类型、分账类型合法性，微信/支付宝共存约束，以及分账比例总和等于1.0000。
     * </p>
     */
    public void validateForAdd() {
        validateParams();
        validateAllocRatiosBySourcePartner();
    }

    /**
     * 编辑场景自校验
     * <p>
     * 与新增校验相同，但编辑场景下额外允许对已有规则的 allocType 进行变更校验。
     * </p>
     */
    public void validateForEdit() {
        validateParams();
        validateAllocRatiosBySourcePartner();
    }

    private void validateParams() {
        // 校验业务类型合法性
        if (!BizTypeEnum.isValidCode(bizType)) {
            throw new BizException(AllocRuleErrorCodeEnum.INVALID_BIZ_TYPE);
        }

        // 每个分账方自校验（allocType、微信支付宝共存、ruleItemList 扁平化约束）
        initiatorPartner.getSourcePartnerList().stream()
                .flatMap(source -> source.getAllocPartnerList().stream())
                .forEach(AllocPartner::validate);
    }

    private void validateAllocRatiosBySourcePartner() {
        // 第一层：统计每个订单来源方下所有分账公司的分账比例总和
        HashMap<String, SourcePartnerRatioInfoBo> sourcePartnerRatioMap = new HashMap<>();

        String initiatorCode = initiatorPartner.getInitiatorPartnerCode();

        for (SourcePartner sourcePartner : initiatorPartner.getSourcePartnerList()) {
            String sourceCode = sourcePartner.getSourcePartnerCode();

            // 构建订单来源方的唯一标识（支付发起方 + 订单来源方）
            String sourceUniqueKey = String.format(SOURCE_UNIQUE_KEY_FORMAT, initiatorCode, sourceCode);

            // 获取或创建该订单来源方的比例汇总信息
            SourcePartnerRatioInfoBo sourceRatioInfo = sourcePartnerRatioMap.computeIfAbsent(
                    sourceUniqueKey,
                    k -> new SourcePartnerRatioInfoBo(initiatorCode, sourceCode)
            );

            // 遍历该来源方下的所有分账公司
            for (AllocPartner allocPartner : sourcePartner.getAllocPartnerList()) {
                String allocPartnerCode = allocPartner.getAllocPartnerCode();
                String allocPartnerName = allocPartner.getAllocPartnerName();

                // 获取分账规则项列表，并取第一条规则（业务约束保证所有元素比例相同）
                AllocRuleItem firstRuleItem = IterableUtils.first(allocPartner.getAllocRuleItemList());

                // 累加该分账公司的分账比例
                sourceRatioInfo.addAllocPartnerRatio(allocPartnerCode, allocPartnerName, firstRuleItem.getAllocRatio());
            }
        }

        // 校验每个订单来源方的分账比例总和是否为100%
        sourcePartnerRatioMap.values().forEach(SourcePartnerRatioInfoBo::validateTotalRatio);
    }
}
