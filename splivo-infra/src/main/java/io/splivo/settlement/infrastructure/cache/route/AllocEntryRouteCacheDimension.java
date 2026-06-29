package io.splivo.settlement.infrastructure.cache.route;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

/**
 * 分账入口路由缓存维度
 * <p>
 * 用于标识一个缓存Key的维度信息，对应唯一索引 (entry_code, create_partner_code, biz_type, biz_code)
 *
 * @author Cyborg
 * @since 2026-01-15
 */
@Getter
@AllArgsConstructor
@EqualsAndHashCode
public final class AllocEntryRouteCacheDimension {

    /**
     * 用户触达入口编码
     */
    private final String entryCode;

    /**
     * 规则创建方/平台方编码
     */
    private final String createPartnerCode;

    /**
     * 业务类型
     */
    private final Integer bizType;

    /**
     * 业务子编码
     */
    private final String bizCode;
}
