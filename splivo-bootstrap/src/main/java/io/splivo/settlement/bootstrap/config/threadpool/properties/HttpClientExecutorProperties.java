package io.splivo.settlement.bootstrap.config.threadpool.properties;

import lombok.Getter;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * HTTP客户端专用线程池配置 (HTTP Client Dedicated Thread Pool Configuration)
 * <p>
 * <b>YML配置示例 (YML Configuration Example):</b>
 * <pre>
 * settlement:
 *   httpclient-executor:
 *     thread-pool:
 *       # 核心线程数 (Core thread count)
 *       core-size: 8
 *       # 最大线程数 (Maximum thread count)
 *       max-size: 16
 *       # 任务队列容量 (Task queue capacity)
 *       queue-capacity: 100
 *       # 线程空闲存活时间(秒) (Thread keep-alive time in seconds)
 *       keep-alive-seconds: 60
 * </pre>
 *
 * @author Cyborg
 * @since 2025-01-19
 */
@Getter
@ConfigurationProperties(prefix = "settlement.httpclient-executor.thread-pool")
public class HttpClientExecutorProperties {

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
     * 构造函数
     *
     * @param coreSize 核心线程数
     * @param maxSize 最大线程数
     * @param queueCapacity 队列容量
     * @param keepAliveSeconds 线程空闲时间（秒）
     */
    public HttpClientExecutorProperties(
            int coreSize,
            int maxSize,
            int queueCapacity,
            int keepAliveSeconds) {
        this.coreSize = coreSize;
        this.maxSize = maxSize;
        this.queueCapacity = queueCapacity;
        this.keepAliveSeconds = keepAliveSeconds;
    }
}
