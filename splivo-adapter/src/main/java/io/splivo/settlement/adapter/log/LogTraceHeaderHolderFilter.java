package io.splivo.settlement.adapter.log;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.MDC;

import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Order(Ordered.HIGHEST_PRECEDENCE)
@Component
@RequiredArgsConstructor
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
public class LogTraceHeaderHolderFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain)
            throws ServletException, IOException {

        try {
            // 生成并设置TraceID
            String traceId = getOrCreateTraceId(request);
            TraceContextHolder.setTraceId(traceId);
            MDC.put(TraceConstants.TRACE_ID, traceId);
            filterChain.doFilter(request, response);
        }
        finally {
            // 必须清理上下文
            TraceContextHolder.clear();
            MDC.remove(TraceConstants.TRACE_ID);
        }
    }


    /**
     * 获取或创建追踪ID
     *
     * @param request HTTP请求对象，用于从中获取请求头信息
     * @return 返回从请求头中获取的追踪ID，如果请求头中没有则创建一个新的追踪ID
     */
    public String getOrCreateTraceId(HttpServletRequest request) {
        var header = request.getHeader(TraceConstants.X_TRACE_ID);
        if (StringUtils.isBlank(header)) {
            return TraceIdGenerator.getTraceId();
        }
        else {
            return new String(header.getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8);
        }
    }

}