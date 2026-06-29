package io.splivo.settlement.domain.rule.bo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.error.AllocRuleErrorCodeEnum;
import lombok.Getter;

/**
 * 订单来源方分账比例信息BO
 * 用于统计和校验同一订单来源方下所有分账公司的分账比例总和
 *
 * @author Cyborg
 * @since 2025/10/21
 */
@Getter
public class SourcePartnerRatioInfoBo {

    /**
     * 分账比例精度：小数点后4位
     */
    private static final int ALLOC_RATIO_SCALE = 4;

    /**
     * 支付发起方编码
     */
    private final String initiatorPartnerCode;

    /**
     * 订单来源方编码
     */
    private final String sourcePartnerCode;

    /**
     * 分账公司明细列表
     */
    private final List<AllocPartnerRatioDetailBo> allocPartnerDetails = new ArrayList<>();

    /**
     * 分账比例总和
     */
    private BigDecimal totalRatio = BigDecimal.ZERO;

    public SourcePartnerRatioInfoBo(String initiatorPartnerCode, String sourcePartnerCode) {
        this.initiatorPartnerCode = initiatorPartnerCode;
        this.sourcePartnerCode = sourcePartnerCode;
    }

    /**
     * 添加分账公司的分账比例
     *
     * @param allocPartnerCode 分账公司编码
     * @param allocPartnerName 分账公司名称
     * @param ratio 分账比例
     */
    public void addAllocPartnerRatio(String allocPartnerCode, String allocPartnerName, BigDecimal ratio) {
        this.allocPartnerDetails.add(new AllocPartnerRatioDetailBo(allocPartnerCode, allocPartnerName, ratio));
        this.totalRatio = this.totalRatio.add(ratio);
    }

    /**
     * 校验该来源方下所有分账公司的比例总和是否等于100%（精度不超过4位小数）
     */
    public void validateTotalRatio() {
        if (totalRatio.scale() > ALLOC_RATIO_SCALE) {
            throw new BizException(AllocRuleErrorCodeEnum.ALLOC_RATIO_VALIDATION_FAILED);
        }
        if (totalRatio.setScale(ALLOC_RATIO_SCALE, RoundingMode.HALF_UP).compareTo(BigDecimal.ONE) != 0) {
            throw new BizException(AllocRuleErrorCodeEnum.ALLOC_RATIO_VALIDATION_FAILED);
        }
    }
}

