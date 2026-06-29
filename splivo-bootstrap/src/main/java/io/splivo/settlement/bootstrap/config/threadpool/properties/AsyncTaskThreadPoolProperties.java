package io.splivo.settlement.bootstrap.config.threadpool.properties;

import lombok.Getter;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.ConstructorBinding;
import org.springframework.boot.context.properties.bind.DefaultValue;

/**
 * 异步任务线程池配置属性
 * 从配置文件中读取线程池相关配置
 *
 * 使用不可变类设计，符合Spring Boot 3.x最佳实践
 *
 * @author Cyborg
 * @since 2025-01-20
 */
@Getter
@ConfigurationProperties(prefix = "settlement.thread-pool.async-task")
public class AsyncTaskThreadPoolProperties {

    // Getter 方法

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
     * 使用 @ConstructorBinding 注解和 @DefaultValue 注解
     * Spring Boot 会自动绑定配置文件中的值，未配置时使用默认值
     */
    @ConstructorBinding
    public AsyncTaskThreadPoolProperties(
            @DefaultValue("2") int coreSize,
            @DefaultValue("5") int maxSize,
            @DefaultValue("100") int queueCapacity,
            @DefaultValue("60") int keepAliveSeconds,
            @DefaultValue("30") int awaitTerminationSeconds) {
        this.coreSize = coreSize;
        this.maxSize = maxSize;
        this.queueCapacity = queueCapacity;
        this.keepAliveSeconds = keepAliveSeconds;
        this.awaitTerminationSeconds = awaitTerminationSeconds;
    }
} 