package io.splivo.settlement.bootstrap.config.caffeine;

import java.util.List;
import java.util.concurrent.TimeUnit;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import io.splivo.settlement.infrastructure.entity.AllocRulePO;
import lombok.RequiredArgsConstructor;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 分账规则缓存配置
 *
 * @author cyborgee
 * @since 2025-12-17
 */
@Configuration
@RequiredArgsConstructor
@EnableConfigurationProperties(AllocRuleCacheProperties.class)
public class AllocRuleCacheConfig {

    private final AllocRuleCacheProperties properties;

    /**
     * 创建分账规则 Caffeine 本地缓存
     * <p>
     * Key格式: alloc:rule:set:{initiatorPartnerCode}:{bizType}:{bizCode}
     * Value: 该维度下的所有分账规则列表
     *
     * @return Caffeine缓存实例
     */
    @Bean("allocRuleCache")
    public Cache<String, List<AllocRulePO>> allocRuleCache() {
        var cacheBuilder = Caffeine.newBuilder()
                .maximumSize(properties.getMaximumSize())
                .expireAfterWrite(properties.getExpireAfterWriteHours(), TimeUnit.HOURS);

        if (properties.isEnableStatistics()) {
            cacheBuilder.recordStats();
        }

        return cacheBuilder.build();
    }
}

