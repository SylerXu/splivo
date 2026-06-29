package io.splivo.settlement.bootstrap.config.threadpool;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

import io.splivo.settlement.adapter.log.TraceAsyncWrapper;
import io.splivo.settlement.bootstrap.config.threadpool.properties.HttpClientExecutorProperties;
import lombok.extern.slf4j.Slf4j;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

/**
 * HTTP客户端专用线程池配置
 *
 * <p>专门用于处理HTTP客户端的异步请求，避免阻塞主业务线程。
 * 使用CompletableFuture进行并发调用时使用此线程池。</p>
 *
 * <p>配置特点：</p>
 * <ul>
 *   <li>核心线程数：根据业务量动态配置</li>
 *   <li>最大线程数：防止线程数过多导致系统资源耗尽</li>
 *   <li>队列容量：缓冲突发请求</li>
 *   <li>拒绝策略：CallerRunsPolicy，让调用者线程执行</li>
 * </ul>
 *
 * @author Cyborg
 * @since 2025-01-19
 */
@Slf4j
@Configuration
public class HttpClientThreadPoolConfig {

    /**
     * HTTP客户端专用线程池
     *
     * <p>用于处理微服务间的HTTP调用，特别是批量并发调用场景。</p>
     *
     * @param httpClientExecutorProperties HTTP客户端线程池配置属性
     * @return HTTP客户端线程池执行器
     */
    @Bean(name = "httpClientExecutor")
    public Executor httpClientExecutor(HttpClientExecutorProperties httpClientExecutorProperties) {
        log.info("初始化HTTP客户端线程池：核心线程数={}, 最大线程数={}, 队列容量={}",
                httpClientExecutorProperties.getCoreSize(),
                httpClientExecutorProperties.getMaxSize(),
                httpClientExecutorProperties.getQueueCapacity());

        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();

        // 核心线程数
        executor.setCorePoolSize(httpClientExecutorProperties.getCoreSize());

        // 最大线程数
        executor.setMaxPoolSize(httpClientExecutorProperties.getMaxSize());

        // 队列容量
        executor.setQueueCapacity(httpClientExecutorProperties.getQueueCapacity());

        // 线程空闲时间
        executor.setKeepAliveSeconds(httpClientExecutorProperties.getKeepAliveSeconds());

        // 线程名称前缀
        executor.setThreadNamePrefix("http-client-");

        // 拒绝策略：让调用者线程执行
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());

        // 优雅关闭
        executor.setWaitForTasksToCompleteOnShutdown(true);
        executor.setAwaitTerminationSeconds(60);

        // 初始化
        executor.initialize();

        // 用 TTL 包装线程池
        executor.setTaskDecorator(TraceAsyncWrapper.createTraceDecorator());

        return executor;
    }
} 