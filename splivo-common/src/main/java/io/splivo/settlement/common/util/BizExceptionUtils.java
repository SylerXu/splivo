package io.splivo.settlement.common.util;

import java.util.stream.Stream;

import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.ErrorCode;
import io.splivo.settlement.common.exception.error.CommonErrorCodeEnum;
import org.apache.commons.lang3.exception.ExceptionUtils;

/**
 * 业务异常工具类
 * <p>
 * 提供异常抛出和异常日志格式化功能，简化错误码异常抛出，规范异常日志输出格式。
 * </p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
public final class BizExceptionUtils {

    /**
     * 默认堆栈跟踪最大深度
     */
    private static final int DEFAULT_MAX_STACK_DEPTH = 10;

    /**
     * 工具类不允许实例化
     */
    private BizExceptionUtils() {
        throw new BizException(CommonErrorCodeEnum.UTILITY_CLASS_CANNOT_BE_INSTANTIATED);
    }

    /**
     * 抛出分账规则相关异常
     * <p>
     * todo: 未来打算放弃：从 JVM 视角看，BizExceptionUtils.throwErrorCode(errorCode) 是一个"编译器不知道必定抛异常的普通方法调用"
     * </p>
     *
     * @param errorCode 错误码枚举
     * @throws BizException 业务异常
     */
    @Deprecated(since = "2.1.0", forRemoval = true)
    public static void throwErrorCode(ErrorCode errorCode) {
        throw new BizException(errorCode);
    }

    /**
     * 抛出带动态参数的异常
     *
     * @param message 动态错误消息
     * @throws BizException 业务异常
     */
    @Deprecated(since = "2.1.0", forRemoval = true)
    public static void throwExceptionMsg(String message) {
        throw new BizException(message);
    }

    /**
     * 格式化异常消息，包含异常类型、消息和根原因信息。
     * <p>
     * 该方法不会输出堆栈跟踪信息，仅返回格式化的异常消息字符串。
     * 适用于不需要详细堆栈信息的日志场景，可有效减少日志开销。
     * </p>
     * <p>
     * 输出格式示例：
     * <pre>
     * java.lang.NullPointerException: 空指针异常
     * Caused by: java.lang.IllegalArgumentException: 参数错误
     * </pre>
     * </p>
     *
     * @param throwable 要格式化的异常，不能为 {@code null}
     * @return 格式化后的异常消息字符串，如果异常为 {@code null} 则返回空字符串
     */
    public static String formatExceptionMessage(Throwable throwable) {
        if (throwable == null) {
            return "";
        }

        var sb = new StringBuilder();
        sb.append(throwable.getClass().getName());

        var message = throwable.getMessage();
        if (message != null && !message.isBlank()) {
            sb.append(": ").append(message);
        }

        var rootCause = ExceptionUtils.getRootCause(throwable);
        if (rootCause != null && rootCause != throwable) {
            sb.append(System.lineSeparator()).append("Caused by: ")
                    .append(rootCause.getClass().getName());
            var rootCauseMessage = rootCause.getMessage();
            if (rootCauseMessage != null && !rootCauseMessage.isBlank()) {
                sb.append(": ").append(rootCauseMessage);
            }
        }

        return sb.toString();
    }

    /**
     * 格式化异常堆栈跟踪信息，限制输出深度以避免日志开销过大。
     * <p>
     * 该方法仅返回堆栈跟踪信息，不包含异常消息。通过限制堆栈深度，
     * 可以有效控制日志输出量，同时保留关键的调试信息。
     * </p>
     *
     * @param throwable 要格式化的异常，不能为 {@code null}
     * @param maxDepth  最大堆栈深度，必须大于0
     * @return 格式化后的堆栈跟踪字符串，如果异常为 {@code null} 或 maxDepth 小于等于0则返回空字符串
     */
    public static String formatExceptionStackTrace(Throwable throwable, int maxDepth) {
        if (throwable == null || maxDepth <= 0) {
            return "";
        }

        var stackTrace = throwable.getStackTrace();
        if (stackTrace.length == 0) {
            return "";
        }

        return Stream.of(stackTrace)
                .limit(maxDepth)
                .map(element -> String.format("\tat %s.%s(%s:%d)",
                        element.getClassName(),
                        element.getMethodName(),
                        element.getFileName(),
                        element.getLineNumber()))
                .reduce((first, second) -> first + System.lineSeparator() + second)
                .orElse("");
    }

    /**
     * 格式化异常堆栈跟踪信息，使用默认的最大深度。
     * <p>
     * 默认最大深度为 {@value #DEFAULT_MAX_STACK_DEPTH}。
     * </p>
     *
     * @param throwable 要格式化的异常，不能为 {@code null}
     * @return 格式化后的堆栈跟踪字符串
     * @see #formatExceptionStackTrace(Throwable, int)
     */
    public static String formatExceptionStackTrace(Throwable throwable) {
        return formatExceptionStackTrace(throwable, DEFAULT_MAX_STACK_DEPTH);
    }

    /**
     * 格式化完整的异常信息，包含异常消息和堆栈跟踪。
     * <p>
     * 该方法结合了异常消息和堆栈跟踪信息，提供完整的异常上下文。
     * 通过限制堆栈深度，在保证信息完整性的同时控制日志输出量。
     * </p>
     * <p>
     * 输出格式示例：
     * <pre>
     * java.lang.NullPointerException: 空指针异常
     * Caused by: java.lang.IllegalArgumentException: 参数错误
     * 	at com.example.Service.method(Service.java:123)
     * 	at com.example.Controller.handle(Controller.java:456)
     * </pre>
     * </p>
     *
     * @param throwable 要格式化的异常，不能为 {@code null}
     * @param maxDepth  最大堆栈深度，必须大于0
     * @return 格式化后的完整异常信息字符串，如果异常为 {@code null} 则返回空字符串
     */
    public static String formatException(Throwable throwable, int maxDepth) {
        if (throwable == null) {
            return "";
        }

        var message = formatExceptionMessage(throwable);
        var stackTrace = formatExceptionStackTrace(throwable, maxDepth);

        if (stackTrace.isBlank()) {
            return message;
        }

        return message + System.lineSeparator() + stackTrace;
    }

    /**
     * 格式化完整的异常信息，使用默认的最大堆栈深度。
     * <p>
     * 默认最大深度为 {@value #DEFAULT_MAX_STACK_DEPTH}。
     * </p>
     *
     * @param throwable 要格式化的异常，不能为 {@code null}
     * @return 格式化后的完整异常信息字符串
     * @see #formatException(Throwable, int)
     */
    public static String formatException(Throwable throwable) {
        return formatException(throwable, DEFAULT_MAX_STACK_DEPTH);
    }

    /**
     * 获取异常的根原因消息。
     * <p>
     * 如果异常存在原因链，则返回根原因的异常消息；否则返回异常本身的消息。
     * 该方法使用 Apache Commons Lang3 的 {@link ExceptionUtils#getRootCause(Throwable)} 方法。
     * </p>
     *
     * @param throwable 要处理的异常，不能为 {@code null}
     * @return 根原因的异常消息，如果消息为 {@code null} 则返回空字符串
     */
    public static String getRootCauseMessage(Throwable throwable) {
        if (throwable == null) {
            return "";
        }

        var rootCause = ExceptionUtils.getRootCause(throwable);
        if (rootCause == null) {
            rootCause = throwable;
        }

        var message = rootCause.getMessage();
        return message != null ? message : "";
    }
}
