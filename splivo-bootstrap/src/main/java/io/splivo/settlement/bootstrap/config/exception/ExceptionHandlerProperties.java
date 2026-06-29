package io.splivo.settlement.bootstrap.config.exception;

import lombok.Getter;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.ConstructorBinding;
import org.springframework.boot.context.properties.bind.DefaultValue;

/**
 * <p>
 * 全局异常处理配置 (Global Exception Handler Configuration)
 * </p>
 * <p>
 * 该类用于映射 application.yml 文件中关于异常处理的自定义配置。
 * This class maps custom configuration properties for exception handling from the application.yml file.
 * </p>
 * <p>
 * <b>YML配置示例 (YML Configuration Example):</b>
 * <pre>
 * settlement:
 *   common:
 *     exception:
 *       # 是否在API响应中显示完整的、详细的异常堆栈信息。
 *       # true: 显示详细异常，便于调试，仅建议在开发或测试环境中使用。
 *       # false: (默认值) 仅显示通用的、对用户友好的错误提示，用于生产环境，避免泄露系统内部细节。
 *       # Whether to display the full, detailed exception stack trace in the API response.
 *       # true: Displays detailed exceptions, useful for debugging. Recommended for development or testing environments only.
 *       # false: (Default) Displays only a generic, user-friendly error message. Use for production to avoid leaking internal system details.
 *       show-full-message: true
 * </pre>
 *
 * @author Gemini
 */
@Getter
@ConfigurationProperties("settlement.common.exception")
public class ExceptionHandlerProperties {

    /**
     * 是否显示详细异常信息 (Show Full Exception Message)。
     * <p>
     * 控制全局异常处理器返回给调用方的错误信息的详细程度。
     * Controls the level toAllocEntryRouteContext detail in the error message returned to the caller by the global exception handler.
     * <p>
     * 如果为 {@code true}，当发生未捕获的异常时，API响应体中的 'message' 字段将包含异常的完整堆栈跟踪信息。
     * 这在开发和调试阶段非常有用，可以快速定位问题。
     * If {@code true}, the 'message' field in the API response body will contain the full stack trace toAllocEntryRouteContext the exception when an uncaught exception occurs.
     * This is very useful during development and debugging to quickly identify the problem.
     * <p>
     * 如果为 {@code false} (默认)，响应体将只包含一个预定义的、通用的错误消息（例如 "系统繁忙,请稍后再试"），
     * 不会暴露任何实现细节。
     * If {@code false} (default), the response body will only contain a predefined, generic error message (e.g., "System is busy, please try again later"),
     * without exposing any implementation details.
     * <p>
     * <b>安全警告 (Security Warning):</b> 在生产环境中，必须将此值设置为 {@code false}，以防止潜在的敏感信息泄露，
     * 例如文件路径、数据库查询语句或框架内部信息。
     * In a production environment, this value MUST be set to {@code false} to prevent potential leakage toAllocEntryRouteContext sensitive information,
     * such as file paths, database queries, or internal framework information.
     */
    private final boolean showFullMessage;

    /**
     * 构造器注入配置属性
     * 使用 @ConstructorBinding 注解和 @DefaultValue 注解
     * Spring Boot 会自动绑定配置文件中的值，未配置时使用默认值
     */
    @ConstructorBinding
    public ExceptionHandlerProperties(@DefaultValue("false") boolean showFullMessage) {
        this.showFullMessage = showFullMessage;
    }
}