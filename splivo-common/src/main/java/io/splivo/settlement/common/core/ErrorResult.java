package io.splivo.settlement.common.core;

import lombok.Getter;
import lombok.Setter;

/**
 * 错误响应结果类
 * <p>
 * 继承自Result，额外携带链路追踪标识traceId，用于问题排查
 * </p>
 *
 * @param <T> 响应数据类型
 * @author Splivo Team
 * @since 2.2.0
 */
@Getter
@Setter
public class ErrorResult<T> extends Result<T> {

    /** 链路追踪标识 */
    private String traceId;

    /**
     * 构造错误响应
     *
     * @param code    响应码
     * @param msg     响应消息
     * @param traceId 链路追踪ID
     */
    public ErrorResult(int code, String msg, String traceId) {
        super(code, msg);
        this.traceId = traceId;
    }
}
