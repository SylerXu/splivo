package io.splivo.settlement.bootstrap.config.threadpool.properties;

import lombok.Getter;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.ConstructorBinding;
import org.springframework.boot.context.properties.bind.DefaultValue;

/**
 * 缓存失效线程池配置属性
 * <p>
 * 用于异步处理缓存失效广播，避免阻塞主事务
 * <p>
 * 使用不可变类设计，符合 Spring Boot 3.x 最佳实践
 *
 * @author cyborgee
 * @since 2025-12-24
 */
@Getter
@ConfigurationProperties(prefix = "settlement.thread-pool.cache-invalidation")
public class CacheInvalidationThreadPoolProperties {

    /**
     * 核心线程数
     */
    private final int coreSize;

    /**
     * 最大线程数
     */
    private final int maxSize;

    /**
     * 队列容量
     */
    private final int queueCapacity;

    /**
     * 线程空闲时间（秒）
     */
    private final int keepAliveSeconds;

    /**
     * 关闭时等待时间（秒）
     */
    private final int awaitTerminationSeconds;

    /**
     * 构造器注入配置属性
     * <p>
     * 使用 @ConstructorBinding 和 @DefaultValue 注解
     * Spring Boot 会自动绑定配置文件中的值，未配置时使用默认值
     * <p>
     * 默认值说明：
     * - 核心线程数=1：缓存失效是轻量级操作，单线程即可
     * - 最大线程数=3：高峰时支持少量并发
     * - 队列容量=50：缓冲短期峰值
     *
     * @param coreSize 核心线程数
     * @param maxSize 最大线程数
     * @param queueCapacity 队列容量
     * @param keepAliveSeconds 线程空闲时间
     * @param awaitTerminationSeconds 关闭时等待时间
     */
    @ConstructorBinding
    public CacheInvalidationThreadPoolProperties(
            @DefaultValue("1") int coreSize,
            @DefaultValue("3") int maxSize,
            @DefaultValue("50") int queueCapacity,
            @DefaultValue("60") int keepAliveSeconds,
            @DefaultValue("30") int awaitTerminationSeconds) {
        this.coreSize = coreSize;
        this.maxSize = maxSize;
        this.queueCapacity = queueCapacity;
        this.keepAliveSeconds = keepAliveSeconds;
        this.awaitTerminationSeconds = awaitTerminationSeconds;
    }
}
