package io.splivo.settlement.common.util;

import java.util.Map;
import java.util.Set;

import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.error.CommonErrorCodeEnum;
import io.splivo.settlement.common.http.HttpClientLogProperties;
import io.splivo.settlement.common.http.HttpResponse;
import lombok.extern.slf4j.Slf4j;

/**
 * HTTP客户端日志工具类
 * <p>
 * 提供HTTP请求和响应的日志输出和敏感信息脱敏功能。
 * </p>
 *
 * <p>主要功能：</p>
 * <ul>
 *   <li>HTTP请求日志输出</li>
 *   <li>HTTP响应日志输出</li>
 *   <li>敏感信息脱敏处理</li>
 *   <li>日志长度控制</li>
 * </ul>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Slf4j
public final class HttpClientLogUtils {

    private static HttpClientLogProperties logProperties;

    private HttpClientLogUtils() {
        throw new BizException(CommonErrorCodeEnum.UTILITY_CLASS_CANNOT_BE_INSTANTIATED);
    }

    /**
     * 设置日志配置属性
     * 由Spring在初始化时调用
     *
     * @param properties 日志配置属性
     */
    public static void setLogProperties(HttpClientLogProperties properties) {
        HttpClientLogUtils.logProperties = properties;
    }

    /**
     * 记录HTTP请求日志
     *
     * @param method HTTP方法
     * @param url    请求URL
     * @param headers 请求头
     * @param body   请求体
     */
    public static void logRequest(String method, String url, Map<String, String> headers, String body) {
        if (!isRequestLogEnabled()) {
            return;
        }

        try {
            var logBuilder = new StringBuilder();
            logBuilder.append("\n=== HTTP请求日志 ===\n");
            logBuilder.append("Method: ").append(method).append("\n");
            logBuilder.append("URL: ").append(url).append("\n");

            // 输出请求头
            if (headers != null && !headers.isEmpty()) {
                logBuilder.append("Headers:\n");
                headers.forEach((key, value) -> {
                    var maskedValue = isSensitiveField(key) ? maskSensitiveValue(value) : value;
                    logBuilder.append("  ").append(key).append(": ").append(maskedValue).append("\n");
                });
            }

            // 输出请求体
            if (body != null && !body.trim().isEmpty()) {
                var maskedBody = maskSensitiveContent(body);
                var truncatedBody = truncateString(maskedBody, logProperties.getMaxRequestBodyLength());
                logBuilder.append("Body: ").append(truncatedBody).append("\n");
            }

            logBuilder.append("==================");

            if (logProperties.isVerboseEnabled()) {
                log.info(logBuilder.toString());
            }
            else {
                log.debug(logBuilder.toString());
            }

        }
        catch (Exception e) {
            log.warn("记录HTTP请求日志失败", e);
        }
    }

    /**
     * 记录HTTP请求日志（表单数据）
     *
     * @param method   HTTP方法
     * @param url      请求URL
     * @param headers  请求头
     * @param formData 表单数据
     */
    public static void logRequestForm(String method, String url, Map<String, String> headers, Map<String, Object> formData) {
        if (!isRequestLogEnabled()) {
            return;
        }

        try {
            var logBuilder = new StringBuilder();
            logBuilder.append("\n=== HTTP表单请求日志 ===\n");
            logBuilder.append("Method: ").append(method).append("\n");
            logBuilder.append("URL: ").append(url).append("\n");

            // 输出请求头
            if (headers != null && !headers.isEmpty()) {
                logBuilder.append("Headers:\n");
                headers.forEach((key, value) -> {
                    var maskedValue = isSensitiveField(key) ? maskSensitiveValue(value) : value;
                    logBuilder.append("  ").append(key).append(": ").append(maskedValue).append("\n");
                });
            }

            // 输出表单数据
            if (formData != null && !formData.isEmpty()) {
                logBuilder.append("Form Data:\n");
                formData.forEach((key, value) -> {
                    var valueStr = value != null ? value.toString() : "null";
                    var maskedValue = isSensitiveField(key) ? maskSensitiveValue(valueStr) : valueStr;
                    logBuilder.append("  ").append(key).append(": ").append(maskedValue).append("\n");
                });
            }

            logBuilder.append("========================");

            if (logProperties.isVerboseEnabled()) {
                log.info(logBuilder.toString());
            }
            else {
                log.debug(logBuilder.toString());
            }

        }
        catch (Exception e) {
            log.warn("记录HTTP表单请求日志失败", e);
        }
    }

    /**
     * 记录HTTP响应日志
     *
     * @param response HTTP响应
     * @param duration 请求耗时（毫秒）
     */
    public static void logResponse(HttpResponse response, long duration) {
        if (!isResponseLogEnabled()) {
            return;
        }

        try {
            var logBuilder = new StringBuilder();
            logBuilder.append("\n=== HTTP响应日志 ===\n");
            logBuilder.append("Status: ").append(response.getStatusCode());

            if (response.getStatusMessage() != null) {
                logBuilder.append(" ").append(response.getStatusMessage());
            }
            logBuilder.append("\n");

            logBuilder.append("Duration: ").append(duration).append("ms\n");

            // 输出响应头
            if (response.getHeaders() != null && !response.getHeaders().isEmpty()) {
                logBuilder.append("Headers:\n");
                response.getHeaders().forEach((key, value) -> {
                    var maskedValue = isSensitiveField(key) ? maskSensitiveValue(value) : value;
                    logBuilder.append("  ").append(key).append(": ").append(maskedValue).append("\n");
                });
            }

            // 输出响应体
            if (response.getBody() != null && !response.getBody().trim().isEmpty()) {
                var maskedBody = maskSensitiveContent(response.getBody());
                var truncatedBody = truncateString(maskedBody, logProperties.getMaxResponseBodyLength());
                logBuilder.append("Body: ").append(truncatedBody).append("\n");
            }

            logBuilder.append("==================");

            if (logProperties.isVerboseEnabled()) {
                log.info(logBuilder.toString());
            }
            else {
                log.debug(logBuilder.toString());
            }

        }
        catch (Exception e) {
            log.warn("记录HTTP响应日志失败", e);
        }
    }

    /**
     * 是否启用请求日志
     */
    private static boolean isRequestLogEnabled() {
        return logProperties != null && logProperties.isEnabled() && logProperties.isRequestEnabled();
    }

    /**
     * 是否启用响应日志
     */
    private static boolean isResponseLogEnabled() {
        return logProperties != null && logProperties.isEnabled() && logProperties.isResponseEnabled();
    }

    /**
     * 判断是否为敏感字段
     */
    private static boolean isSensitiveField(String fieldName) {
        if (logProperties == null || !logProperties.isMaskSensitive() || fieldName == null) {
            return false;
        }

        var sensitiveFields = Set.of(logProperties.getSensitiveFields());
        return sensitiveFields.stream()
                .anyMatch(sensitiveField -> fieldName.toLowerCase().contains(sensitiveField.toLowerCase()));
    }

    /**
     * 脱敏敏感值
     */
    private static String maskSensitiveValue(String value) {
        if (value == null || value.isEmpty()) {
            return value;
        }

        var keepChars = logProperties.getKeepChars();
        var maskChar = logProperties.getMaskChar();

        if (value.length() <= keepChars * 2) {
            return maskChar.repeat(value.length());
        }

        var prefix = value.substring(0, keepChars);
        var suffix = value.substring(value.length() - keepChars);
        var maskLength = value.length() - keepChars * 2;

        return prefix + maskChar.repeat(maskLength) + suffix;
    }

    /**
     * 脱敏敏感内容
     * 针对JSON字符串等复杂内容进行脱敏处理
     */
    private static String maskSensitiveContent(String content) {
        if (!logProperties.isMaskSensitive() || content == null) {
            return content;
        }

        var maskedContent = content;

        // 简单的JSON字段脱敏（可以根据需要扩展）
        for (String sensitiveField : logProperties.getSensitiveFields()) {
            // 匹配 "fieldName":"value" 或 "fieldName": "value" 格式
            var pattern1 = "\"" + sensitiveField + "\"\\s*:\\s*\"([^\"]+)\"";
            var pattern2 = "\"" + sensitiveField + "\"\\s*:\\s*([^,}\\s]+)";

            maskedContent = maskedContent.replaceAll(pattern1,
                    "\"" + sensitiveField + "\":\"" + maskSensitiveValue("$1") + "\"");
            maskedContent = maskedContent.replaceAll(pattern2,
                    "\"" + sensitiveField + "\":" + maskSensitiveValue("$1"));
        }

        return maskedContent;
    }

    /**
     * 截断字符串
     */
    private static String truncateString(String str, int maxLength) {
        if (str == null || str.length() <= maxLength) {
            return str;
        }

        return str.substring(0, maxLength) + "...[截断]";
    }
}
