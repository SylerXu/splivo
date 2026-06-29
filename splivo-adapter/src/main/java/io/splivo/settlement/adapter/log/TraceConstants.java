package io.splivo.settlement.adapter.log;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * 追踪标识符常量类
 * <p>
 * 提供系统追踪相关的常量定义
 * </p>
 *
 * @author Cyborg
 * @since 2025/11/18 14:08
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class TraceConstants {

    /**
     * 系统内部使用的追踪标识符常量名
     * 用于在系统内部上下文中存储和传递追踪ID的键值
     */
    public static final String TRACE_ID = "traceId";

    /**
     * HTTP请求头中使用的追踪标识符名
     * 遵循标准HTTP头部命名规范，用于在服务间传递追踪ID
     */
    public static final String X_TRACE_ID = "X-Trace-Id";
}