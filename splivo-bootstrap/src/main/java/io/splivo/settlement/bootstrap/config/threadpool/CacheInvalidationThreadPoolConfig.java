package io.splivo.settlement.bootstrap.config.threadpool;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

import io.splivo.settlement.adapter.log.TraceAsyncWrapper;
import io.splivo.settlement.bootstrap.config.threadpool.properties.CacheInvalidationThreadPoolProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

/**
 * 缓存失效线程池配置
 * <p>
 * 专门用于异步处理缓存失效广播，避免阻塞主事务
 * <p>
 * 设计说明：
 * - 使用专用线程池，与业务线程池隔离
 * - 支持 TTL 包装，确保 TraceId 传递
 * - 缓存失效失败不影响业务（拒绝策略为调用者执行）
 *
 * @author cyborgee
 * @since 2025-12-24
 */
@Slf4j
@Configuration
@RequiredArgsConstructor
@EnableConfigurationProperties(CacheInvalidationThreadPoolProperties.class)
public class CacheInvalidationThreadPoolConfig {

    private final CacheInvalidationThreadPoolProperties properties;

    /**
     * 缓存失效专用线程池
     * <p>
     * 用于异步处理缓存失效广播，避免阻塞主事务
     *
     * @return 线程池执行器
     */
    @Bean("cacheInvalidationExecutor")
    public Executor cacheInvalidationExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();

        // 从配置文件读取线程池参数
        executor.setCorePoolSize(properties.getCoreSize());
        executor.setMaxPoolSize(properties.getMaxSize());
        executor.setQueueCapacity(properties.getQueueCapacity());
        executor.setThreadNamePrefix("cache-invalidation-");
        executor.setKeepAliveSeconds(properties.getKeepAliveSeconds());

        // 等待所有任务结束后再关闭线程池
        executor.setWaitForTasksToCompleteOnShutdown(true);
        executor.setAwaitTerminationSeconds(properties.getAwaitTerminationSeconds());

        // 拒绝策略：由调用线程处理（避免任务丢失）
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());

        // 初始化线程池
        executor.initialize();

        // 用 TTL 包装线程池（支持 TraceId 传递）
        executor.setTaskDecorator(TraceAsyncWrapper.createTraceDecorator());

        log.info("缓存失效线程池初始化完成 | coreSize={}, maxSize={}, queueCapacity={}",
                properties.getCoreSize(),
                properties.getMaxSize(),
                properties.getQueueCapacity());

        return executor;
    }
}
