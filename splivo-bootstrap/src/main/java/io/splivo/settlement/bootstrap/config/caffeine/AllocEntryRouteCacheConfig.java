package io.splivo.settlement.bootstrap.config.caffeine;

import java.util.concurrent.TimeUnit;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import io.splivo.settlement.domain.alloc.value.AllocEntryRouteResult;
import lombok.RequiredArgsConstructor;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 分账入口路由缓存配置
 *
 * @author Cyborg
 * @since 2026-01-15
 */
@Configuration
@RequiredArgsConstructor
@EnableConfigurationProperties(AllocEntryRouteCacheProperties.class)
public class AllocEntryRouteCacheConfig {

    private final AllocEntryRouteCacheProperties properties;

    /**
     * 创建分账入口路由 Caffeine 本地缓存
     * <p>
     * Key格式: alloc:entry:route:{hash}
     * Value: 单个分账入口路由结果（一对一关系）
     *
     * @return Caffeine缓存实例
     */
    @Bean("allocEntryRouteCache")
    public Cache<String, AllocEntryRouteResult> allocEntryRouteCache() {
        var cacheBuilder = Caffeine.newBuilder()
                .maximumSize(properties.getMaximumSize())
                .expireAfterWrite(properties.getExpireAfterWriteHours(), TimeUnit.HOURS);

        if (properties.isEnableStatistics()) {
            cacheBuilder.recordStats();
        }

        return cacheBuilder.build();
    }
}
