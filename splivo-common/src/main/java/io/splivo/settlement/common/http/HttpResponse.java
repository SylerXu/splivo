package io.splivo.settlement.common.http;

import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * HTTP响应封装类
 * <p>
 * 统一封装HTTP请求的响应结果，包含状态码、响应体、响应头等信息。
 * </p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HttpResponse {

    /**
     * HTTP状态码
     */
    private int statusCode;

    /**
     * 响应状态信息
     */
    private String statusMessage;

    /**
     * 响应体内容
     */
    private String body;

    /**
     * 响应头信息
     */
    private Map<String, String> headers;

    /**
     * 请求是否成功（状态码2xx）
     */
    private boolean success;

    /**
     * 请求耗时（毫秒）
     */
    private long duration;

    /**
     * 请求的URL
     */
    private String url;

    /**
     * 请求方法
     */
    private String method;

    /**
     * 异常信息（如果有）
     */
    private String errorMessage;

    /**
     * 创建成功响应
     *
     * @param statusCode    HTTP状态码
     * @param statusMessage 状态信息
     * @param body          响应体
     * @param headers       响应头
     * @param duration      请求耗时
     * @param url           请求URL
     * @param method        请求方法
     * @return 成功响应对象
     */
    public static HttpResponse success(int statusCode, String statusMessage, String body,
            Map<String, String> headers, long duration, String url, String method) {
        HttpResponse response = new HttpResponse();
        response.setStatusCode(statusCode);
        response.setStatusMessage(statusMessage);
        response.setBody(body);
        response.setHeaders(headers);
        response.setSuccess(true);
        response.setDuration(duration);
        response.setUrl(url);
        response.setMethod(method);
        return response;
    }

    /**
     * 创建失败响应
     *
     * @param statusCode    HTTP状态码
     * @param statusMessage 状态信息
     * @param body          响应体
     * @param headers       响应头
     * @param duration      请求耗时
     * @param url           请求URL
     * @param method        请求方法
     * @return 失败响应对象
     */
    public static HttpResponse failure(int statusCode, String statusMessage, String body,
            Map<String, String> headers, long duration, String url, String method) {
        HttpResponse response = new HttpResponse();
        response.setStatusCode(statusCode);
        response.setStatusMessage(statusMessage);
        response.setBody(body);
        response.setHeaders(headers);
        response.setSuccess(false);
        response.setDuration(duration);
        response.setUrl(url);
        response.setMethod(method);
        return response;
    }

    /**
     * 创建异常响应
     *
     * @param errorMessage 错误信息
     * @param url          请求URL
     * @param method       请求方法
     * @return 异常响应对象
     */
    public static HttpResponse error(String errorMessage, String url, String method) {
        HttpResponse response = new HttpResponse();
        response.setStatusCode(-1);
        response.setStatusMessage("ERROR");
        response.setSuccess(false);
        response.setErrorMessage(errorMessage);
        response.setUrl(url);
        response.setMethod(method);
        return response;
    }

    /**
     * 创建异常响应（带耗时）
     *
     * @param errorMessage 错误信息
     * @param url          请求URL
     * @param method       请求方法
     * @param duration     请求耗时
     * @return 异常响应对象
     */
    public static HttpResponse error(String errorMessage, String url, String method, long duration) {
        HttpResponse response = error(errorMessage, url, method);
        response.setDuration(duration);
        return response;
    }

    /**
     * 判断是否为成功响应
     *
     * @return 是否成功
     */
    public boolean isSuccess() {
        return success && statusCode >= 200 && statusCode < 300;
    }

    /**
     * 判断是否为客户端错误
     *
     * @return 是否为客户端错误（4xx）
     */
    public boolean isClientError() {
        return statusCode >= 400 && statusCode < 500;
    }

    /**
     * 判断是否为服务器错误
     *
     * @return 是否为服务器错误（5xx）
     */
    public boolean isServerError() {
        return statusCode >= 500 && statusCode < 600;
    }

    /**
     * 获取响应体长度
     *
     * @return 响应体长度
     */
    public int getBodyLength() {
        return body != null ? body.length() : 0;
    }

    /**
     * 获取指定响应头
     *
     * @param name 响应头名称
     * @return 响应头值
     */
    public String getHeader(String name) {
        return headers != null ? headers.get(name) : null;
    }

    /**
     * 获取Content-Type
     *
     * @return Content-Type值
     */
    public String getContentType() {
        return getHeader("Content-Type");
    }

    /**
     * 获取Content-Length
     *
     * @return Content-Length值
     */
    public String getContentLength() {
        return getHeader("Content-Length");
    }

    /**
     * 检查响应是否包含指定内容
     *
     * @param content 要检查的内容
     * @return 是否包含
     */
    public boolean containsBody(String content) {
        return body != null && body.contains(content);
    }

    /**
     * 获取响应状态描述
     *
     * @return 状态描述
     */
    public String getStatusDescription() {
        if (isSuccess()) {
            return "成功";
        }
        else if (isClientError()) {
            return "客户端错误";
        }
        else if (isServerError()) {
            return "服务器错误";
        }
        else {
            return "未知状态";
        }
    }

    @Override
    public String toString() {
        return String.format("HttpResponse{statusCode=%d, success=%s, url='%s', method='%s', duration=%dms, bodyLength=%d}",
                statusCode, success, url, method, duration, getBodyLength());
    }
}
