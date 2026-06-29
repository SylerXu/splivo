package io.splivo.settlement.adapter.log;

import java.util.concurrent.Callable;
import java.util.function.Supplier;

import com.alibaba.ttl.TtlRunnable;
import org.slf4j.MDC;

import org.springframework.core.task.TaskDecorator;

/**
 * 异步任务包装工具类（静态）
 * 自动将提交线程的 TraceId 传递到异步线程，保证 MDC 日志可用
 * @author Cyborg
 * @since 2025/9/24 14:42
 */
public class TraceAsyncWrapper {

    /**
     * 包装 Runnable
     */
    public static Runnable wrapRunnable(Runnable task) {
        String traceId = TraceContextHolder.getTraceId();
        return () -> {
            try {
                MDC.put(TraceConstants.TRACE_ID, traceId);
                task.run();
            }
            finally {
                TraceContextHolder.clear();
                MDC.remove(TraceConstants.TRACE_ID);
            }
        };
    }

    /**
     * 包装 Supplier，适用于 CompletableFuture.supplyAsync
     */
    public static <T> Supplier<T> wrapSupplier(Supplier<T> supplier) {
        String traceId = TraceContextHolder.getTraceId();
        return () -> {
            try {
                MDC.put(TraceConstants.TRACE_ID, traceId);
                return supplier.get();
            }
            finally {
                TraceContextHolder.clear();
                MDC.remove(TraceConstants.TRACE_ID);
            }
        };
    }

    /**
     * 包装 Callable
     */
    public static <T> Callable<T> wrapCallable(Callable<T> callable) {
        String traceId = TraceContextHolder.getTraceId();
        return () -> {
            try {
                MDC.put(TraceConstants.TRACE_ID, traceId);
                return callable.call();
            }
            finally {
                TraceContextHolder.clear();
                MDC.remove(TraceConstants.TRACE_ID);
            }
        };
    }


    /**
     * 获取 TraceId 的 TaskDecorator
     */
    public static TaskDecorator createTraceDecorator() {
        return runnable -> TtlRunnable.get(() -> {
            try {
                MDC.put(TraceConstants.TRACE_ID, TraceContextHolder.getTraceId());
                runnable.run();
            }
            finally {
                MDC.clear();
            }
        });
    }
}