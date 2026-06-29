package io.splivo.settlement.bootstrap.config.exception;


import io.splivo.settlement.common.core.Res;
import io.splivo.settlement.common.core.Result;
import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.CommonCode;
import io.splivo.settlement.common.exception.ErrorCode;
import io.splivo.settlement.common.util.BizExceptionUtils;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.ValidationException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.context.properties.bind.BindException;
import org.springframework.http.converter.HttpMessageConversionException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@Slf4j
@RestControllerAdvice
@EnableConfigurationProperties(ExceptionHandlerProperties.class)
@RequiredArgsConstructor
public class RestExceptionHandler {

    private final ExceptionHandlerProperties properties;

    /**
     * 业务异常
     */
    @ExceptionHandler(BizException.class)
    public Result<Void> handleBusinessException(BizException ex) {
        log.info("{}：{}", ex.getClass().getSimpleName(), BizExceptionUtils.formatException(ex));
        return Res.response(ex.getCode(), ex.getMessage(), MDC.get(CommonCode.TRACE_ID));
    }

    /**
     * 请求参数校验未通过
     */
    @ExceptionHandler({ConstraintViolationException.class})
    public Result<Void> handleBusinessException(ConstraintViolationException ex) {
        log.info("{}：{}", ex.getClass().getSimpleName(), BizExceptionUtils.formatException(ex));
        StringBuilder message = new StringBuilder();
        for (ConstraintViolation<?> violation : ex.getConstraintViolations()) {
            message.append(violation.getMessage()).append(System.lineSeparator());
        }
        return Res.response(ErrorCode.VALIDATE_PARAMETERS_ERROR, message.toString(), MDC.get(CommonCode.TRACE_ID));
    }

    /**
     * 不支持 HTTP 请求方法异常
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public Result<?> HttpRequestMethodNotSupportedException(HttpRequestMethodNotSupportedException e) {
        StringBuilder sb = new StringBuilder();
        sb.append("不支持");
        sb.append(e.getMethod());
        sb.append("请求方法，");
        sb.append("支持以下");
        String[] methods = e.getSupportedMethods();
        if (methods != null) {
            sb.append(String.join("、", methods));
        }
        log.info("{}：{}", e.getClass().getSimpleName(), BizExceptionUtils.formatException(e));
        return Res.error(sb.toString());
    }

    /**
     * 请求参数校验未通过
     */
    @ExceptionHandler({ValidationException.class})
    public Result<Void> handleBusinessException(ValidationException ex) {
        log.info("{}：{}", ex.getClass().getSimpleName(), BizExceptionUtils.formatException(ex));
        return Res.response(ErrorCode.VALIDATE_PARAMETERS_ERROR, "参数校验失败，请查看输入参数", MDC.get(CommonCode.TRACE_ID));
    }

    /**
     * 请求参数校验未通过
     */
    @ExceptionHandler({NoResourceFoundException.class})
    public Result<Void> handleBusinessException(NoResourceFoundException ex) {
        log.info("{}：{}", ex.getClass().getSimpleName(), BizExceptionUtils.formatException(ex));
        return Res.response(ErrorCode.SOURCES_NOT_EXIST, "页面或资源不存在，请检查请求路径", MDC.get(CommonCode.TRACE_ID));
    }

    /**
     * 处理 MissingServletRequestParameterException ( 缺少 必填的request param )
     */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public Result<Void> handleMissingServletRequestParameterException(MissingServletRequestParameterException ex) {
        log.info("{}：{}", ex.getClass().getSimpleName(), BizExceptionUtils.formatException(ex));
        return Res.response(ErrorCode.VALIDATE_PARAMETERS_ERROR, "必填 query 参数缺失啊，请检查输入参数", MDC.get(CommonCode.TRACE_ID));
    }


    /**
     * 处理 HttpMessageConversionException
     */
    @ExceptionHandler(HttpMessageConversionException.class)
    public Result<Void> handleHttpMessageConversionException(HttpMessageConversionException ex) {
        log.info("{}：{}", ex.getClass().getSimpleName(), BizExceptionUtils.formatException(ex));
        return Res.response(ErrorCode.PARSE_PARAMETERS_ERROR, "http类型转换错误，请检查输入参数", MDC.get(CommonCode.TRACE_ID));
    }

    /**
     * 处理 HttpMessageConversionException
     */
    @ExceptionHandler(BindException.class)
    public Result<Void> handleBindException(BindException ex) {
        log.info("{}：{}", ex.getClass().getSimpleName(), BizExceptionUtils.formatException(ex));
        return Res.response(ErrorCode.PARSE_PARAMETERS_ERROR, "数据绑定错误，请检查输入参数", MDC.get(CommonCode.TRACE_ID));
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<Void> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        log.info("{}：{}", ex.getClass().getSimpleName(), BizExceptionUtils.formatException(ex));
        return Res.response(ErrorCode.PARSE_PARAMETERS_ERROR, "参数校验失败，请查看输入参数", MDC.get(CommonCode.TRACE_ID));
    }

    /**
     * 空指针异常
     */
    @ExceptionHandler(NullPointerException.class)
    public Result<Void> handleNullPointerException(NullPointerException ex) {
        log.warn("{}：{}", ex.getClass().getSimpleName(), BizExceptionUtils.formatException(ex));
        return Res.response(ErrorCode.SYSTEM_ERROR, "数据错误", MDC.get(CommonCode.TRACE_ID));
    }

    /**
     * 处理运行时异常
     */
    @ExceptionHandler(RuntimeException.class)
    public Result<Void> handleRuntimeException(RuntimeException ex) {
        log.error("{}：{}", ex.getClass().getSimpleName(), BizExceptionUtils.formatException(ex));
        if (properties.isShowFullMessage()) {
            return Res.response(ErrorCode.SYSTEM_ERROR, ex.getMessage(), MDC.get(CommonCode.TRACE_ID));
        }
        else {
            return Res.response(ErrorCode.SYSTEM_ERROR, "系统错误", MDC.get(CommonCode.TRACE_ID));
        }
    }

    /**
     * 处理 OutOfMemoryError
     */
    @ExceptionHandler(OutOfMemoryError.class)
    public Result<Void> handleOomException(OutOfMemoryError ex) {
        log.error("{}：{}", ex.getClass().getSimpleName(), BizExceptionUtils.formatException(ex));
        return Res.response(ErrorCode.SYSTEM_ERROR, "系统错误", MDC.get(CommonCode.TRACE_ID));
    }

    /**
     * 处理 Throwable 异常
     */
    @ExceptionHandler(Throwable.class)
    public Result<Void> handleThrowable(Throwable ex) {
        log.error("{}：{}", ex.getClass().getSimpleName(), BizExceptionUtils.formatException(ex));
        return Res.response(ErrorCode.SYSTEM_ERROR, "系统错误", MDC.get(CommonCode.TRACE_ID));
    }

}