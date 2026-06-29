package io.splivo.settlement.bootstrap.config.threadpool;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

import io.splivo.settlement.adapter.log.TraceAsyncWrapper;
import io.splivo.settlement.bootstrap.config.threadpool.properties.AllocPaymentCallbackThreadPoolProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

/**
 * 支付回调处理线程池配置
 *
 * <p>专门用于处理支付回调消息的异步处理</p>
 *
 * @author Cyborg
 * @since 2025/11/12
 */
@Slf4j
@Configuration
@RequiredArgsConstructor
@EnableConfigurationProperties(AllocPaymentCallbackThreadPoolProperties.class)
public class AllocPaymentCallbackThreadPoolConfig {

    private final AllocPaymentCallbackThreadPoolProperties properties;

    /**
     * 支付回调处理线程池
     *
     * @return 线程池执行器
     */
    @Bean("paymentCallbackExecutor")
    public Executor paymentCallbackExecutor() {
        log.info("初始化支付回调处理线程池：核心线程数={}, 最大线程数={}, 队列容量={}",
                properties.getCoreSize(), properties.getMaxSize(), properties.getQueueCapacity());

        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();

        executor.setCorePoolSize(properties.getCoreSize());
        executor.setMaxPoolSize(properties.getMaxSize());
        executor.setQueueCapacity(properties.getQueueCapacity());
        executor.setThreadNamePrefix("payment-callback-");
        executor.setKeepAliveSeconds(properties.getKeepAliveSeconds());

        executor.setWaitForTasksToCompleteOnShutdown(true);
        executor.setAwaitTerminationSeconds(properties.getAwaitTerminationSeconds());

        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());

        executor.initialize();

        // 支持链路追踪
        executor.setTaskDecorator(TraceAsyncWrapper.createTraceDecorator());

        return executor;
    }
}

