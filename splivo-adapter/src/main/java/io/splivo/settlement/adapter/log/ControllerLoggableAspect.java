package io.splivo.settlement.adapter.log;


import java.lang.reflect.Method;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import io.splivo.settlement.common.util.JacksonUtils;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.BooleanUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;

import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class ControllerLoggableAspect {

    /**
     * 定义不需要记录日志的参数类型集合
     * <p>这些类型通常包含敏感信息或无法序列化的对象，在日志记录时会被排除</p>
     */
    private static final Set<Class<?>> EXCLUDED_PARAM_TYPES = Set.of(
            // ===== Java 基础类型 =====
            java.io.InputStream.class,
            java.io.Reader.class,
            Void.class,

            // ===== Jakarta Servlet =====
            HttpServletRequest.class,
            jakarta.servlet.http.HttpServletResponse.class,
            jakarta.servlet.http.HttpSession.class,
            jakarta.servlet.ServletRequest.class,
            jakarta.servlet.ServletResponse.class,
            jakarta.servlet.http.Part.class,

            // ===== Spring Web =====
            org.springframework.web.multipart.MultipartFile.class,
            org.springframework.web.context.request.WebRequest.class,
            org.springframework.web.context.request.NativeWebRequest.class,

            // ===== Spring Validation =====
            org.springframework.validation.BindingResult.class,
            org.springframework.validation.Errors.class
    );


    @Pointcut("@annotation(io.splivo.settlement.adapter.log.ControllerLoggable)")
    public void controllerLoggableMethods() {
    }

    @Around("controllerLoggableMethods()")
    public Object logRequestAndResponse(ProceedingJoinPoint joinPoint) throws Throwable {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        ControllerLoggable annotation = method.getAnnotation(ControllerLoggable.class);

        // 记录请求参数
        if (annotation.request() && log.isInfoEnabled()) {
            logRequestParams(joinPoint, signature);
        }

        // 执行目标方法
        Object result = joinPoint.proceed();

        // 记录响应结果
        if (annotation.response() && log.isInfoEnabled()) {
            logResponseResult(result);
        }

        return result;
    }

    /**
     * 记录请求参数
     */
    private void logRequestParams(ProceedingJoinPoint joinPoint, MethodSignature signature) {
        try {
            Map<String, Object> params = buildRequestParams(joinPoint, signature);
            HttpServletRequest currentHttpRequest = getCurrentHttpRequest();
            if (currentHttpRequest == null) {
                log.info("logRequestParams: {}", JacksonUtils.toJson(params));
            }
            else {
                log.info("logRequestParams url:{}, params: {}", currentHttpRequest.getRequestURL(), JacksonUtils.toJson(params));
            }
        }
        catch (Exception e) {
            log.warn("logRequestParams error: {}", e.getMessage());
        }
    }

    /**
     * 记录响应结果
     */
    private void logResponseResult(Object result) {
        try {
            if (BooleanUtils.isFalse(isExcludedParam(result))) {
                log.info("logResponseResult: {}", JacksonUtils.toJson(result));
            }
        }
        catch (Exception e) {
            log.warn("logResponseResult error: {}", e.getMessage());
        }
    }

    /**
     * 构建方法入参映射
     */
    private Map<String, Object> buildRequestParams(ProceedingJoinPoint joinPoint, MethodSignature signature) {
        String[] paramNames = signature.getParameterNames();
        Object[] paramValues = joinPoint.getArgs();

        if (ArrayUtils.isEmpty(paramNames)) {
            return Collections.emptyMap();
        }

        // 可序列化的保留值 不可序列化的类型，只记录全类名,比如：org.springframework.web.multipart.MultipartFile
        return IntStream.range(0, paramNames.length)
                .boxed()
                .collect(Collectors.toMap(
                        i -> paramNames[i],
                        i -> isExcludedParam(paramValues[i]) ? paramValues[i].getClass().getName() : paramValues[i],
                        (a, b) -> b,
                        LinkedHashMap::new
                ));
    }

    /**
     * 获取当前HTTP请求
     */
    private HttpServletRequest getCurrentHttpRequest() {
        try {
            var attrs = RequestContextHolder.getRequestAttributes();
            return attrs instanceof ServletRequestAttributes ? ((ServletRequestAttributes) attrs).getRequest() : null;
        }
        catch (Exception e) {
            log.debug("getCurrentHttpRequest error: {}", e.getMessage());
            return null;
        }
    }


    /**
     * 判断对象是否为排除类型
     */
    private boolean isExcludedParam(Object value) {
        if (value == null) return false;
        return EXCLUDED_PARAM_TYPES.stream().anyMatch(type -> type.isInstance(value));
    }
}