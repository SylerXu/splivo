package io.splivo.settlement.bootstrap.config.threadpool;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

import io.splivo.settlement.adapter.log.TraceAsyncWrapper;
import io.splivo.settlement.bootstrap.config.threadpool.properties.AsyncTaskThreadPoolProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

/**
 * 异步任务线程池配置
 * 专门用于处理异步业务任务，如报表规则同步等
 *
 * @author Cyborg
 * @since 2025-01-20
 */
@Slf4j
@Configuration
@RequiredArgsConstructor
@EnableConfigurationProperties(AsyncTaskThreadPoolProperties.class)
public class AsyncTaskThreadPoolConfig {

    private final AsyncTaskThreadPoolProperties properties;

    /**
     * 异步任务专用线程池
     * 用于处理报表规则同步等非关键异步任务
     *
     * @return 线程池执行器
     */
    @Bean("asyncTaskExecutor")
    public Executor asyncTaskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();

        // 从配置文件读取线程池参数
        executor.setCorePoolSize(properties.getCoreSize());
        executor.setMaxPoolSize(properties.getMaxSize());
        executor.setQueueCapacity(properties.getQueueCapacity());
        executor.setThreadNamePrefix("async-task-");
        executor.setKeepAliveSeconds(properties.getKeepAliveSeconds());

        // 等待所有任务结束后再关闭线程池
        executor.setWaitForTasksToCompleteOnShutdown(true);
        executor.setAwaitTerminationSeconds(properties.getAwaitTerminationSeconds());

        // 拒绝策略：由调用线程处理（避免任务丢失）
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());

        // 初始化线程池
        executor.initialize();

        // 用 TTL 包装线程池
        executor.setTaskDecorator(TraceAsyncWrapper.createTraceDecorator());
        return executor;
    }
} 