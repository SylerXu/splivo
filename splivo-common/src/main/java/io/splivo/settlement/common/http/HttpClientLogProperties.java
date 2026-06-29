package io.splivo.settlement.common.http;

import lombok.Getter;

/**
 * HTTP客户端日志配置属性
 * <p>
 * 控制HTTP客户端请求和响应的日志记录行为, 包括开关、内容长度限制和敏感信息脱敏。
 * </p>
 *
 * <p>注意：</p>
 * <p>
 * 此类定义在 common 模块中，供工具类使用。
 * Spring Boot 配置绑定由 config 模块的 HttpClientLogConfigurationProperties 处理。
 * </p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Getter
public class HttpClientLogProperties {

    /**
     * 是否启用HTTP日志
     * 总开关，关闭后所有HTTP日志都不输出
     */
    private final boolean enabled;

    /**
     * 是否启用请求参数日志
     * 控制是否输出请求URL、请求头、请求体等信息
     */
    private final boolean requestEnabled;

    /**
     * 是否启用响应数据日志
     * 控制是否输出响应状态码、响应头、响应体等信息
     */
    private final boolean responseEnabled;

    /**
     * 是否启用敏感信息脱敏
     * 开启后会对密码、token等敏感字段进行脱敏处理
     */
    private final boolean maskSensitive;

    /**
     * 请求体最大日志长度
     * 超过此长度的请求体会被截断，防止日志过长
     */
    private final int maxRequestBodyLength;

    /**
     * 响应体最大日志长度
     * 超过此长度的响应体会被截断，防止日志过长
     */
    private final int maxResponseBodyLength;

    /**
     * 是否启用详细日志
     * 开启后会输出更多调试信息，如请求耗时、重试次数等
     */
    private final boolean verboseEnabled;

    /**
     * 敏感字段列表
     * 这些字段的值会被脱敏处理
     */
    private final String[] sensitiveFields;

    /**
     * 脱敏字符
     * 敏感信息替换为此字符
     */
    private final String maskChar;

    /**
     * 保留字符数
     * 敏感信息前后保留的字符数
     */
    private final int keepChars;

    /**
     * 构造函数
     *
     * @param enabled               是否启用HTTP日志
     * @param requestEnabled        是否启用请求参数日志
     * @param responseEnabled       是否启用响应数据日志
     * @param maskSensitive         是否启用敏感信息脱敏
     * @param maxRequestBodyLength  请求体最大日志长度
     * @param maxResponseBodyLength  响应体最大日志长度
     * @param verboseEnabled        是否启用详细日志
     * @param sensitiveFields       敏感字段列表
     * @param maskChar              脱敏字符
     * @param keepChars             保留字符数
     */
    public HttpClientLogProperties(
            boolean enabled,
            boolean requestEnabled,
            boolean responseEnabled,
            boolean maskSensitive,
            int maxRequestBodyLength,
            int maxResponseBodyLength,
            boolean verboseEnabled,
            String[] sensitiveFields,
            String maskChar,
            int keepChars) {
        this.enabled = enabled;
        this.requestEnabled = requestEnabled;
        this.responseEnabled = responseEnabled;
        this.maskSensitive = maskSensitive;
        this.maxRequestBodyLength = maxRequestBodyLength;
        this.maxResponseBodyLength = maxResponseBodyLength;
        this.verboseEnabled = verboseEnabled;
        this.sensitiveFields = sensitiveFields;
        this.maskChar = maskChar;
        this.keepChars = keepChars;
    }
}
