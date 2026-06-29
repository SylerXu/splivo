package io.splivo.settlement.adapter.log;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 控制器日志记录注解
 * <p>
 * 用于标记需要记录请求和响应日志的控制器方法。
 * 通过AOP切面自动记录方法的调用信息，便于调试和监控。
 * </p>
 *
 * <p>使用示例：</p>
 * <pre>{@code
 * @ControllerLoggable(request = true, response = true)
 * @PostMapping("/query")
 * public Result<PageResult<DataVo>> query(@RequestBody QueryRequest request) {
 *     // 方法实现
 * }
 * }</pre>
 *
 * <p>功能特点：</p>
 * <ul>
 *   <li>支持选择性记录请求参数和响应结果</li>
 *   <li>通过AOP实现，无需手动编写日志代码</li>
 *   <li>可配置日志级别和输出格式</li>
 *   <li>支持敏感信息脱敏处理</li>
 * </ul>
 *
 * @author Cyborg
 * @since 2025/10/26
 */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface ControllerLoggable {

    /**
     * 是否记录请求参数
     * <p>
     * 当设置为 true 时，会记录方法的入参信息，包括参数名称、类型和值。
     * 对于复杂对象，会进行JSON序列化输出。
     * </p>
     *
     * @return 是否记录请求参数，默认为 true
     */
    boolean request() default true;

    /**
     * 是否记录响应结果
     * <p>
     * 当设置为 true 时，会记录方法的返回值信息。
     * 对于复杂对象，会进行JSON序列化输出。
     * 注意：响应结果可能包含敏感信息，请谨慎开启。
     * </p>
     *
     * @return 是否记录响应结果，默认为 false
     */
    boolean response() default false;
}
