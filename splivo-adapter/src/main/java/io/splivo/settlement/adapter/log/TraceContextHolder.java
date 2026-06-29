package io.splivo.settlement.adapter.log;

import com.alibaba.ttl.TransmittableThreadLocal;

/**
 * 日志链路上下文工具类。
 *
 * <p>
 * 背景问题：
 * 在单系统链路追踪场景中，通常需要为每个请求生成唯一的 TraceId，
 * 并通过日志（MDC）进行打点，保证同一次请求的所有日志能够串联。
 * 但是，当应用中存在异步调用或使用线程池执行任务时，
 * 普通的 {@link ThreadLocal} 无法保证 TraceId 的正确传递。
 * 原因在于：
 * <ul>
 *   <li>线程池中的线程会被复用，导致父子线程之间 ThreadLocal 值无法自然继承；</li>
 *   <li>可能出现 TraceId 丢失，或线程间 TraceId 串号的问题。</li>
 * </ul>
 * </p>
 *
 * <p>
 * 解决方案：
 * 本类采用 {@link com.alibaba.ttl.TransmittableThreadLocal}（TTL）作为底层存储机制，
 * 替代原生 {@link ThreadLocal}，从而实现：
 * <ul>
 *   <li>在异步线程和线程池中，能够自动捕获并传递 TraceId；</li>
 *   <li>在任务执行前恢复上下文，任务执行后清理上下文，避免线程复用时污染；</li>
 *   <li>通过 {@link org.slf4j.MDC} 保证日志打印时包含 TraceId。</li>
 * </ul>
 * </p>
 *
 * <p>
 * 核心原理：
 * <ol>
 *   <li>请求进入时，通过 Filter 生成唯一 TraceId，存入 TTL 与 MDC；</li>
 *   <li>当任务提交到 Spring 的 {@link org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor} 时，
 *       配置的 {@link org.springframework.core.task.TaskDecorator} 会对任务进行包装；</li>
 *   <li>包装逻辑内部使用 {@link com.alibaba.ttl.TtlRunnable} 捕获父线程的 TraceId 快照，
 *       并在子线程执行任务前恢复 TraceId 到当前线程；</li>
 *   <li>任务执行完毕后清理 MDC，保证线程池线程下次使用时不会串号。</li>
 * </ol>
 * </p>
 *
 * <p>
 * 使用方式：
 * <pre>{@code
 * // 在 Filter 中初始化 TraceId
 * String traceId = LogTraceContext.generateTraceId();
 * LogTraceContext.setTraceId(traceId);
 * MDC.put(CommonCode.TRACE_ID, traceId);
 *
 * // 在 Executor 上配置 TTL 装饰器
 * executor.setTaskDecorator(LogTraceContext.getTraceContextDecorator());
 * }</pre>
 * </p>
 *
 * <p>
 * 效果：
 * <ul>
 *   <li>主线程与异步线程共享同一 TraceId；</li>
 *   <li>日志链路完整，便于排查与追踪；</li>
 *   <li>避免异步任务中出现 TraceId 丢失或污染。</li>
 * </ul>
 * </p>
 *
 * @author Cyborg
 * @since 1.0
 */
public class TraceContextHolder {

    /**
     * TRACE_ID是一个线程本地变量，用于存储和传递跟踪ID。
     * 该变量使用TransmittableThreadLocal实现，可以在父子线程之间传递值，
     * 适用于分布式链路追踪场景，确保同一个请求在不同线程间的traceId一致性。
     */
    private static final TransmittableThreadLocal<String> traceIdHolder = new TransmittableThreadLocal<>();


    /**
     * 设置 TraceId，同时写入 MDC
     */
    public static void setTraceId(String traceIdHolder) {
        TraceContextHolder.traceIdHolder.set(traceIdHolder);
    }

    /**
     * 获取 TraceId
     */
    public static String getTraceId() {
        return traceIdHolder.get();
    }

    /**
     * 清理 TraceId，避免线程复用污染
     */
    public static void clear() {
        traceIdHolder.remove();
    }
}
