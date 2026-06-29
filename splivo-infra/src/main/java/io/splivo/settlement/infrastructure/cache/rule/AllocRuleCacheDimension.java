package io.splivo.settlement.infrastructure.cache.rule;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

/**
 * 分账规则缓存维度
 * <p>
 * 用于标识一个缓存Key的维度信息
 *
 * @author cyborgee
 * @since 2025-12-17
 */
@Getter
@AllArgsConstructor
@EqualsAndHashCode
public final class AllocRuleCacheDimension {

    /**
     * 发起方合作伙伴编码
     */
    private final String initiatorPartnerCode;

    /**
     * 业务类型
     */
    private final Integer bizType;

    /**
     * 业务编码
     */
    private final String bizCode;
}

