package io.splivo.settlement.adapter.log;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;

import org.springframework.stereotype.Component;

@Aspect
@Component
public class TraceAspect {

    /**
     * 环绕通知，用于为标记了@Traceable注解的方法生成和管理链路追踪ID。
     * <p>
     * 该方法会在目标方法执行前后进行拦截，主要完成以下工作：
     * 1. 为目标方法生成唯一的追踪ID（traceId）
     * 2. 将traceId设置到TraceContextHolder和MDC中，确保日志链路追踪
     * 3. 执行目标方法
     * 4. 方法执行完成后清理上下文，防止线程复用时出现ID污染
     *
     * @param pjp       连接点对象，包含目标方法的信息
     * @param traceable Traceable注解实例
     * @return 目标方法的返回值
     * @throws Throwable 目标方法可能抛出的异常
     */
    @Around("@annotation(traceable)")
    public Object around(ProceedingJoinPoint pjp, Traceable traceable) throws Throwable {
        try {
            // 每次方法调用都生成新的 traceId
            String traceId = TraceIdGenerator.getTraceId();
            TraceContextHolder.setTraceId(traceId);
            MDC.put(TraceConstants.TRACE_ID, traceId);
            return pjp.proceed();
        }
        finally {
            // 方法执行完成后立即清理上下文
            TraceContextHolder.clear();
            MDC.remove(TraceConstants.TRACE_ID);
        }
    }
}

