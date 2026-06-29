package io.splivo.settlement.common.exception.error;

import io.splivo.settlement.common.exception.ErrorCode;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * RocketMQ 错误码枚举
 * <p>
 * 专门管理 RocketMQ 消息发送和消费中的业务异常
 * </p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Getter
@AllArgsConstructor
public enum RocketMQErrorCodeEnum implements ErrorCode {

    /**
     * 消息发送失败
     */
    MESSAGE_SEND_FAILED(6001, "消息发送失败"),

    /**
     * 延时消息发送失败
     */
    DELAY_MESSAGE_SEND_FAILED(6002, "延时消息发送失败"),

    /**
     * 异步消息发送失败
     */
    ASYNC_MESSAGE_SEND_FAILED(6003, "异步消息发送失败"),

    /**
     * 延时等级无效
     */
    INVALID_DELAY_LEVEL(6004, "延时等级必须在1-18之间"),

    /**
     * 消息内容为空
     */
    MESSAGE_CONTENT_EMPTY(6005, "消息内容不能为空"),

    /**
     * 消息标签无效
     */
    INVALID_MESSAGE_TAG(6006, "消息标签无效"),

    /**
     * JSON序列化失败
     */
    JSON_SERIALIZATION_FAILED(6007, "JSON序列化失败"),

    /**
     * 消息生产者未初始化
     */
    PRODUCER_NOT_INITIALIZED(6008, "消息生产者未初始化"),

    /**
     * Topic配置缺失
     */
    TOPIC_CONFIG_MISSING(6009, "未配置RocketMQ Topic对应关系");

    /**
     * 错误码
     */
    private final int code;

    /**
     * 错误信息
     */
    private final String message;

    @Override
    public int getErrorCode() {
        return code;
    }

    @Override
    public String getErrorMsg() {
        return message;
    }
}
