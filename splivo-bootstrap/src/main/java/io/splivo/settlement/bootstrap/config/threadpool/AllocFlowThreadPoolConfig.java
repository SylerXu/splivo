package io.splivo.settlement.bootstrap.config.threadpool;

import java.util.concurrent.ThreadPoolExecutor;

import io.splivo.settlement.adapter.log.TraceAsyncWrapper;
import io.splivo.settlement.bootstrap.config.threadpool.properties.AllocFlowThreadPoolProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

/**
 * 分账流程线程池配置
 * 专门用于处理分账流程中的并发任务
 *
 * <p>用于以下场景：</p>
 * <ul>
 *   <li>批量构建分账明细（当订单数量超过阈值时）</li>
 *   <li>批量保存分账数据（当明细数量超过阈值时）</li>
 *   <li>其他分账流程中的并发处理场景</li>
 * </ul>
 *
 * @author Cyborg
 * @since 2025-10-29
 */
@Slf4j
@Configuration
@RequiredArgsConstructor
@EnableConfigurationProperties(AllocFlowThreadPoolProperties.class)
public class AllocFlowThreadPoolConfig {

    private final AllocFlowThreadPoolProperties properties;

    /**
     * 分账流程专用线程池
     * 用于处理分账流程中的并发任务，提升分账处理性能
     *
     * @return 线程池执行器
     */
    @Bean("allocFlowExecutor")
    public ThreadPoolTaskExecutor allocFlowExecutor() {
        log.info("初始化分账流程线程池：核心线程数={}, 最大线程数={}, 队列容量={}",
                properties.getCoreSize(), properties.getMaxSize(), properties.getQueueCapacity());

        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();

        // 从配置文件读取线程池参数
        executor.setCorePoolSize(properties.getCoreSize());
        executor.setMaxPoolSize(properties.getMaxSize());
        executor.setQueueCapacity(properties.getQueueCapacity());
        executor.setThreadNamePrefix("alloc-flow-");
        executor.setKeepAliveSeconds(properties.getKeepAliveSeconds());

        // 等待所有任务结束后再关闭线程池
        executor.setWaitForTasksToCompleteOnShutdown(true);
        executor.setAwaitTerminationSeconds(properties.getAwaitTerminationSeconds());

        // 拒绝策略：由调用线程处理（避免任务丢失）
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());

        // 初始化线程池
        executor.initialize();

        // 用 TTL 包装线程池，支持链路追踪
        executor.setTaskDecorator(TraceAsyncWrapper.createTraceDecorator());

        return executor;
    }
}

