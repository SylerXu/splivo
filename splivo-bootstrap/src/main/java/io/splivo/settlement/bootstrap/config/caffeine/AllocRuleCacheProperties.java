package io.splivo.settlement.bootstrap.config.caffeine;

import lombok.Getter;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.ConstructorBinding;
import org.springframework.boot.context.properties.bind.DefaultValue;

/**
 * 分账规则缓存配置属性
 *
 * @author cyborgee
 * @since 2025-12-17
 */
@Getter
@ConfigurationProperties(prefix = "settlement.cache.alloc-rule")
public final class AllocRuleCacheProperties {

    /**
     * 缓存最大条目数
     * <p>默认值：1000</p>
     */
    private final int maximumSize;

    /**
     * 写入后过期时间（小时）
     * <p>默认值：24小时</p>
     */
    private final int expireAfterWriteHours;

    /**
     * 是否启用统计
     * <p>默认值：true</p>
     */
    private final boolean enableStatistics;

    @ConstructorBinding
    public AllocRuleCacheProperties(
            @DefaultValue("1000") int maximumSize,
            @DefaultValue("24") int expireAfterWriteHours,
            @DefaultValue("true") boolean enableStatistics) {
        this.maximumSize = maximumSize;
        this.expireAfterWriteHours = expireAfterWriteHours;
        this.enableStatistics = enableStatistics;
    }
}

