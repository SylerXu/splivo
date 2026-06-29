package io.splivo.settlement.bootstrap.config.threadpool.properties;

import lombok.Getter;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.ConstructorBinding;
import org.springframework.boot.context.properties.bind.DefaultValue;

/**
 * 支付回调处理线程池配置属性
 *
 * <p>专门用于处理支付回调消息的线程池配置</p>
 *
 * @author Cyborg
 * @since 2025/11/12
 */
@Getter
@ConfigurationProperties(prefix = "settlement.thread-pool.payment-callback")
public class AllocPaymentCallbackThreadPoolProperties {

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

    @ConstructorBinding
    public AllocPaymentCallbackThreadPoolProperties(
            @DefaultValue("5") int coreSize,
            @DefaultValue("10") int maxSize,
            @DefaultValue("200") int queueCapacity,
            @DefaultValue("60") int keepAliveSeconds,
            @DefaultValue("30") int awaitTerminationSeconds) {
        this.coreSize = coreSize;
        this.maxSize = maxSize;
        this.queueCapacity = queueCapacity;
        this.keepAliveSeconds = keepAliveSeconds;
        this.awaitTerminationSeconds = awaitTerminationSeconds;
    }
}

