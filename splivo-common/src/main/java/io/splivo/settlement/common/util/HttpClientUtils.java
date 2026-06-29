package io.splivo.settlement.common.util;


import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

import com.google.common.base.Stopwatch;
import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.CommonCode;
import io.splivo.settlement.common.exception.error.CommonErrorCodeEnum;
import io.splivo.settlement.common.http.HttpResponse;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.apache.hc.client5.http.classic.methods.HttpDelete;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.classic.methods.HttpPut;
import org.apache.hc.client5.http.entity.UrlEncodedFormEntity;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.core5.http.ClassicHttpRequest;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.Header;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.NameValuePair;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.apache.hc.core5.http.io.entity.StringEntity;
import org.apache.hc.core5.http.message.BasicNameValuePair;
import org.slf4j.MDC;

/**
 * HTTP客户端工具类
 * <p>
 * 基于Apache HttpClient5的静态工具类，支持企业级微服务通信。
 * </p>
 *
 * <p>主要功能：</p>
 * <ul>
 *   <li>支持GET、POST、PUT、DELETE等HTTP方法</li>
 *   <li>支持JSON和表单数据格式</li>
 *   <li>支持微服务标准响应格式解析</li>
 *   <li>自动链路追踪ID传递</li>
 *   <li>完善的日志记录</li>
 * </ul>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Slf4j
public class HttpClientUtils {

    /**
     * 默认请求头缓存
     */
    private static final Map<String, String> DEFAULT_HEADERS = new ConcurrentHashMap<>();

    private static CloseableHttpClient httpClient;

    // ======================== 标准响应格式处理 ========================

    /**
     * 微服务标准响应格式
     */
    @Setter
    @Getter
    private static class StandardResponse {
        private String msg;

        private Integer code;

        private Object data;
    }

    private HttpClientUtils() {
        throw new BizException(CommonErrorCodeEnum.UTILITY_CLASS_CANNOT_BE_INSTANTIATED);
    }

    /**
     * 设置HTTP客户端实例
     *
     * @param httpClient HTTP客户端实例
     */
    public static void setHttpClient(CloseableHttpClient httpClient) {
        HttpClientUtils.httpClient = httpClient;
    }

    /**
     * 解析标准响应格式，提取data字段的JSON字符串
     */
    private static String extractDataFromStandardResponse(HttpResponse response) {
        if (!response.isSuccess() || response.getBody() == null) {
            log.warn("HTTP请求失败或响应体为空: {}", response.getStatusCode());
            return null;
        }

        try {
            // 解析响应为标准格式
            StandardResponse standardResponse = JacksonUtils.toBean(response.getBody(), StandardResponse.class);
            if (standardResponse == null) {
                log.warn("响应数据解析失败，无法转换为标准格式");
                return null;
            }

            // 检查业务状态码
            if (standardResponse.getCode() == null || standardResponse.getCode() != 200) {
                log.warn("业务处理失败: code={}, msg={}", standardResponse.getCode(), standardResponse.getMsg());
                return null;
            }

            // 提取data字段并转换为JSON字符串
            if (standardResponse.getData() == null) {
                return null;
            }

            // 如果data本身就是字符串，直接返回；否则序列化为JSON
            if (standardResponse.getData() instanceof String) {
                return (String) standardResponse.getData();
            }
            else {
                return JacksonUtils.toJson(standardResponse.getData());
            }

        }
        catch (Exception e) {
            log.error("解析标准响应格式失败", e);
            return null;
        }
    }

    // ======================== 微服务标准格式POST请求 ========================

    /**
     * 发送POST请求（JSON数据）并返回data字段的JSON字符串
     * 适用于微服务标准响应格式: {"msg": "success", "code": 200, "data": {}}
     *
     * @param url     请求URL
     * @param jsonData JSON数据
     * @return data字段的JSON字符串
     */
    public static String postForData(String url, String jsonData) {
        return postForData(url, jsonData, null);
    }

    /**
     * 发送POST请求（JSON数据和请求头）并返回data字段的JSON字符串
     * 适用于微服务标准响应格式: {"msg": "success", "code": 200, "data": {}}
     *
     * @param url     请求URL
     * @param jsonData JSON数据
     * @param headers 请求头
     * @return data字段的JSON字符串
     */
    public static String postForData(String url, String jsonData, Map<String, String> headers) {
        log.debug("发送POST请求获取data: {}", url);
        HttpResponse response = post(url, jsonData, headers);
        return extractDataFromStandardResponse(response);
    }

    /**
     * 发送POST请求（对象数据，自动序列化为JSON）并返回data字段的JSON字符串
     * 适用于微服务标准响应格式: {"msg": "success", "code": 200, "data": {}}
     *
     * @param url  请求URL
     * @param data 对象数据
     * @return data字段的JSON字符串
     */
    public static String postForData(String url, Object data) {
        return postForData(url, data, null);
    }

    /**
     * 发送POST请求（对象数据，自动序列化为JSON，带请求头）并返回data字段的JSON字符串
     * 适用于微服务标准响应格式: {"msg": "success", "code": 200, "data": {}}
     *
     * @param url     请求URL
     * @param data    对象数据
     * @param headers 请求头
     * @return data字段的JSON字符串
     */
    public static String postForData(String url, Object data, Map<String, String> headers) {
        String jsonData = data != null ? JacksonUtils.toJson(data) : null;
        return postForData(url, jsonData, headers);
    }

    /**
     * 发送POST请求（表单数据）并返回data字段的JSON字符串
     * 适用于微服务标准响应格式: {"msg": "success", "code": 200, "data": {}}
     *
     * @param url      请求URL
     * @param formData 表单数据
     * @return data字段的JSON字符串
     */
    public static String postFormForData(String url, Map<String, Object> formData) {
        return postFormForData(url, formData, null);
    }

    /**
     * 发送POST请求（表单数据和请求头）并返回data字段的JSON字符串
     * 适用于微服务标准响应格式: {"msg": "success", "code": 200, "data": {}}
     *
     * @param url      请求URL
     * @param formData 表单数据
     * @param headers  请求头
     * @return data字段的JSON字符串
     */
    public static String postFormForData(String url, Map<String, Object> formData, Map<String, String> headers) {
        log.debug("发送POST表单请求获取data: {}", url);
        HttpResponse response = postForm(url, formData, headers);
        return extractDataFromStandardResponse(response);
    }

    /**
     * 发送POST请求并解析data为指定类型
     * 适用于微服务标准响应格式: {"msg": "success", "code": 200, "data": {}}
     *
     * @param url         请求URL
     * @param requestData 请求数据
     * @param responseType 响应类型
     * @return 解析后的对象
     */
    public static <T> T postForDataObject(String url, Object requestData, Class<T> responseType) {
        return postForDataObject(url, requestData, null, responseType);
    }

    /**
     * 发送POST请求并解析data为指定类型（带请求头）
     * 适用于微服务标准响应格式: {"msg": "success", "code": 200, "data": {}}
     *
     * @param url         请求URL
     * @param requestData 请求数据
     * @param headers     请求头
     * @param responseType 响应类型
     * @return 解析后的对象
     */
    public static <T> T postForDataObject(String url, Object requestData, Map<String, String> headers, Class<T> responseType) {
        String dataJson = postForData(url, requestData, headers);
        if (dataJson == null) {
            return null;
        }

        try {
            return JacksonUtils.toBean(dataJson, responseType);
        }
        catch (Exception e) {
            log.error("解析data字段为指定类型失败", e);
            return null;
        }
    }

    /**
     * 发送POST表单请求并解析data为指定类型
     * 适用于微服务标准响应格式: {"msg": "success", "code": 200, "data": {}}
     *
     * @param url        请求URL
     * @param formData   表单数据
     * @param responseType 响应类型
     * @return 解析后的对象
     */
    public static <T> T postFormForDataObject(String url, Map<String, Object> formData, Class<T> responseType) {
        return postFormForDataObject(url, formData, null, responseType);
    }

    /**
     * 发送POST表单请求并解析data为指定类型（带请求头）
     * 适用于微服务标准响应格式: {"msg": "success", "code": 200, "data": {}}
     *
     * @param url        请求URL
     * @param formData   表单数据
     * @param headers    请求头
     * @param responseType 响应类型
     * @return 解析后的对象
     */
    public static <T> T postFormForDataObject(String url, Map<String, Object> formData, Map<String, String> headers, Class<T> responseType) {
        String dataJson = postFormForData(url, formData, headers);
        if (dataJson == null) {
            return null;
        }

        try {
            return JacksonUtils.toBean(dataJson, responseType);
        }
        catch (Exception e) {
            log.error("解析data字段为指定类型失败", e);
            return null;
        }
    }

    /**
     * 发送POST表单请求并解析data为列表类型
     * 适用于微服务标准响应格式: {"msg": "success", "code": 200, "data": [...]}
     *
     * @param url        请求URL
     * @param formData   表单数据
     * @param elementType 列表元素类型
     * @return 解析后的列表
     */
    public static <T> List<T> postFormForDataList(String url, Map<String, Object> formData, Class<T> elementType) {
        return postFormForDataList(url, formData, null, elementType);
    }

    /**
     * 发送POST表单请求并解析data为列表类型（带请求头）
     * 适用于微服务标准响应格式: {"msg": "success", "code": 200, "data": [...]}
     *
     * @param url        请求URL
     * @param formData   表单数据
     * @param headers    请求头
     * @param elementType 列表元素类型
     * @return 解析后的列表
     */
    public static <T> List<T> postFormForDataList(String url, Map<String, Object> formData, Map<String, String> headers, Class<T> elementType) {
        String dataJson = postFormForData(url, formData, headers);
        if (dataJson == null) {
            return null;
        }

        try {
            return JacksonUtils.toList(dataJson, elementType);
        }
        catch (Exception e) {
            log.error("解析data字段为列表类型失败", e);
            return null;
        }
    }

    /**
     * 发送GET请求
     *
     * @param url 请求URL
     * @return HTTP响应
     */
    public static HttpResponse get(String url) {
        return get(url, null, null);
    }

    // ======================== GET 请求 ========================

    /**
     * 发送GET请求（带查询参数）
     *
     * @param url    请求URL
     * @param params 查询参数
     * @return HTTP响应
     */
    public static HttpResponse get(String url, Map<String, Object> params) {
        return get(url, params, null);
    }

    /**
     * 发送GET请求（带查询参数和请求头）
     *
     * @param url     请求URL
     * @param params  查询参数
     * @param headers 请求头
     * @return HTTP响应
     */
    public static HttpResponse get(String url, Map<String, Object> params, Map<String, String> headers) {
        var stopwatch = Stopwatch.createStarted();

        try {
            // 构建最终URL
            String finalUrl = buildUrlWithParams(url, params);

            // 创建GET请求
            HttpGet httpGet = new HttpGet(finalUrl);

            // 设置请求头
            setHeaders(httpGet, headers);

            // 记录请求日志
            HttpClientLogUtils.logRequest("GET", finalUrl, getRequestHeaders(httpGet), null);

            // 执行请求
            return executeRequest(httpGet, stopwatch);

        }
        catch (Exception e) {
            stopwatch.stop();
            long duration = stopwatch.elapsed(TimeUnit.MILLISECONDS);
            log.error("GET请求失败: {}", url, e);
            return HttpResponse.error(e.getMessage(), url, "GET", duration);
        }
    }

    /**
     * 发送POST请求（JSON数据）
     *
     * @param url      请求URL
     * @param jsonData JSON数据
     * @return HTTP响应
     */
    public static HttpResponse post(String url, String jsonData) {
        return post(url, jsonData, null);
    }

    // ======================== POST 请求 ========================

    /**
     * 发送POST请求（JSON数据和请求头）
     *
     * @param url      请求URL
     * @param jsonData JSON数据
     * @param headers  请求头
     * @return HTTP响应
     */
    public static HttpResponse post(String url, String jsonData, Map<String, String> headers) {
        var stopwatch = Stopwatch.createStarted();

        try {
            // 创建POST请求
            HttpPost httpPost = new HttpPost(url);

            // 设置JSON数据
            if (jsonData != null) {
                StringEntity entity = new StringEntity(jsonData, ContentType.APPLICATION_JSON);
                httpPost.setEntity(entity);
            }

            // 设置请求头
            setHeaders(httpPost, headers);

            // 记录请求日志
            HttpClientLogUtils.logRequest("POST", url, getRequestHeaders(httpPost), jsonData);

            // 执行请求
            return executeRequest(httpPost, stopwatch);

        }
        catch (Exception e) {
            stopwatch.stop();
            long duration = stopwatch.elapsed(TimeUnit.MILLISECONDS);
            log.error("POST请求失败: {}", url, e);
            return HttpResponse.error(e.getMessage(), url, "POST", duration);
        }
    }

    /**
     * 发送POST请求（对象数据，自动序列化为JSON）
     *
     * @param url  请求URL
     * @param data 对象数据
     * @return HTTP响应
     */
    public static HttpResponse post(String url, Object data) {
        return post(url, data, null);
    }

    /**
     * 发送POST请求（对象数据，自动序列化为JSON，带请求头）
     *
     * @param url     请求URL
     * @param data    对象数据
     * @param headers 请求头
     * @return HTTP响应
     */
    public static HttpResponse post(String url, Object data, Map<String, String> headers) {
        String jsonData = data != null ? JacksonUtils.toJson(data) : null;
        return post(url, jsonData, headers);
    }

    /**
     * 发送POST请求（表单数据）
     *
     * @param url      请求URL
     * @param formData 表单数据
     * @return HTTP响应
     */
    public static HttpResponse postForm(String url, Map<String, Object> formData) {
        return postForm(url, formData, null);
    }

    /**
     * 发送POST请求（表单数据和请求头）
     *
     * @param url      请求URL
     * @param formData 表单数据
     * @param headers  请求头
     * @return HTTP响应
     */
    public static HttpResponse postForm(String url, Map<String, Object> formData, Map<String, String> headers) {
        var stopwatch = Stopwatch.createStarted();

        try {
            // 创建POST请求
            HttpPost httpPost = new HttpPost(url);

            // 设置表单数据
            if (formData != null && !formData.isEmpty()) {
                List<NameValuePair> params = new ArrayList<>();
                for (Map.Entry<String, Object> entry : formData.entrySet()) {
                    if (entry.getValue() != null) {
                        params.add(new BasicNameValuePair(entry.getKey(), entry.getValue().toString()));
                    }
                }
                UrlEncodedFormEntity entity = new UrlEncodedFormEntity(params, StandardCharsets.UTF_8);
                httpPost.setEntity(entity);
            }

            // 设置请求头（表单类型）
            Map<String, String> formHeaders = createFormHeaders();
            if (headers != null) {
                formHeaders.putAll(headers);
            }
            setHeaders(httpPost, formHeaders);

            // 记录表单请求日志
            HttpClientLogUtils.logRequestForm("POST", url, getRequestHeaders(httpPost), formData);

            // 执行请求
            return executeRequest(httpPost, stopwatch);

        }
        catch (Exception e) {
            stopwatch.stop();
            long duration = stopwatch.elapsed(TimeUnit.MILLISECONDS);
            log.error("POST表单请求失败: {}", url, e);
            return HttpResponse.error(e.getMessage(), url, "POST", duration);
        }
    }

    /**
     * 发送PUT请求（JSON数据）
     *
     * @param url      请求URL
     * @param jsonData JSON数据
     * @return HTTP响应
     */
    public static HttpResponse put(String url, String jsonData) {
        return put(url, jsonData, null);
    }

    // ======================== PUT 请求 ========================

    /**
     * 发送PUT请求（JSON数据和请求头）
     *
     * @param url      请求URL
     * @param jsonData JSON数据
     * @param headers  请求头
     * @return HTTP响应
     */
    public static HttpResponse put(String url, String jsonData, Map<String, String> headers) {
        var stopwatch = Stopwatch.createStarted();

        try {
            // 创建PUT请求
            HttpPut httpPut = new HttpPut(url);

            // 设置JSON数据
            if (jsonData != null) {
                StringEntity entity = new StringEntity(jsonData, ContentType.APPLICATION_JSON);
                httpPut.setEntity(entity);
            }

            // 设置请求头
            setHeaders(httpPut, headers);

            // 记录请求日志
            HttpClientLogUtils.logRequest("PUT", url, getRequestHeaders(httpPut), jsonData);

            // 执行请求
            return executeRequest(httpPut, stopwatch);

        }
        catch (Exception e) {
            stopwatch.stop();
            long duration = stopwatch.elapsed(TimeUnit.MILLISECONDS);
            log.error("PUT请求失败: {}", url, e);
            return HttpResponse.error(e.getMessage(), url, "PUT", duration);
        }
    }

    /**
     * 发送PUT请求（对象数据，自动序列化为JSON）
     *
     * @param url  请求URL
     * @param data 对象数据
     * @return HTTP响应
     */
    public static HttpResponse put(String url, Object data) {
        return put(url, data, null);
    }

    /**
     * 发送PUT请求（对象数据，自动序列化为JSON，带请求头）
     *
     * @param url     请求URL
     * @param data    对象数据
     * @param headers 请求头
     * @return HTTP响应
     */
    public static HttpResponse put(String url, Object data, Map<String, String> headers) {
        String jsonData = data != null ? JacksonUtils.toJson(data) : null;
        return put(url, jsonData, headers);
    }

    /**
     * 发送DELETE请求
     *
     * @param url 请求URL
     * @return HTTP响应
     */
    public static HttpResponse delete(String url) {
        return delete(url, null);
    }

    // ======================== DELETE 请求 ========================

    /**
     * 发送DELETE请求（带请求头）
     *
     * @param url     请求URL
     * @param headers 请求头
     * @return HTTP响应
     */
    public static HttpResponse delete(String url, Map<String, String> headers) {
        var stopwatch = Stopwatch.createStarted();

        try {
            // 创建DELETE请求
            HttpDelete httpDelete = new HttpDelete(url);

            // 设置请求头
            setHeaders(httpDelete, headers);

            // 记录请求日志
            HttpClientLogUtils.logRequest("DELETE", url, getRequestHeaders(httpDelete), null);

            // 执行请求
            return executeRequest(httpDelete, stopwatch);

        }
        catch (Exception e) {
            stopwatch.stop();
            long duration = stopwatch.elapsed(TimeUnit.MILLISECONDS);
            log.error("DELETE请求失败: {}", url, e);
            return HttpResponse.error(e.getMessage(), url, "DELETE", duration);
        }
    }

    /**
     * 构建带参数的URL
     */
    private static String buildUrlWithParams(String url, Map<String, Object> params) {
        if (params == null || params.isEmpty()) {
            return url;
        }

        String queryString = buildQueryString(params);
        if (!queryString.isEmpty()) {
            return url + (url.contains("?") ? "&" : "?") + queryString;
        }

        return url;
    }

    // ======================== 私有辅助方法 ========================

    /**
     * 设置请求头
     */
    private static void setHeaders(ClassicHttpRequest request, Map<String, String> headers) {
        // 设置默认请求头
        for (Map.Entry<String, String> entry : DEFAULT_HEADERS.entrySet()) {
            request.setHeader(entry.getKey(), entry.getValue());
        }

        // 设置链路追踪ID
        String traceId = MDC.get(CommonCode.TRACE_ID);
        if (traceId != null) {
            request.setHeader("X-Trace-Id", traceId);
        }

        // 设置自定义请求头
        if (headers != null && !headers.isEmpty()) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                request.setHeader(entry.getKey(), entry.getValue());
            }
        }
    }

    /**
     * 执行HTTP请求
     */
    private static HttpResponse executeRequest(ClassicHttpRequest request, Stopwatch stopwatch) {

        try {
            // 安全获取URL和方法
            final String url = safeGetUrl(request);
            final String method = request.getMethod();

            log.debug("发送HTTP请求: {} {}", method, url);

            // 使用ResponseHandler模式执行请求（推荐方式）
            return httpClient.execute(request, response -> {
                stopwatch.stop();
                long duration = stopwatch.elapsed(TimeUnit.MILLISECONDS);

                // 获取响应状态
                int statusCode = response.getCode();
                String statusMessage = response.getReasonPhrase();

                // 获取响应头
                Map<String, String> responseHeaders = new HashMap<>();
                for (Header header : response.getHeaders()) {
                    responseHeaders.put(header.getName(), header.getValue());
                }

                // 获取响应体
                String responseBody = null;
                HttpEntity entity = response.getEntity();
                if (entity != null) {
                    responseBody = EntityUtils.toString(entity, StandardCharsets.UTF_8);
                    EntityUtils.consume(entity);
                }

                log.debug("HTTP请求完成: {} {} -> {} ({}ms)", method, url, statusCode, duration);

                // 构建响应对象
                HttpResponse httpResponse;
                if (statusCode >= 200 && statusCode < 300) {
                    httpResponse = HttpResponse.success(statusCode, statusMessage, responseBody, responseHeaders, duration, url, method);
                }
                else {
                    httpResponse = HttpResponse.failure(statusCode, statusMessage, responseBody, responseHeaders, duration, url, method);
                }

                // 记录响应日志
                HttpClientLogUtils.logResponse(httpResponse, duration);

                return httpResponse;
            });

        }
        catch (Exception e) {
            stopwatch.stop();
            long duration = stopwatch.elapsed(TimeUnit.MILLISECONDS);
            String url = safeGetUrl(request);
            String method = request.getMethod();
            log.error("HTTP请求异常: {} {} ({}ms)", method, url, duration, e);
            return HttpResponse.error(e.getMessage(), url, method, duration);
        }
    }

    /**
     * 安全获取URL
     */
    private static String safeGetUrl(ClassicHttpRequest request) {
        try {
            return request.getUri() != null ? request.getUri().toString() : "unknown";
        }
        catch (Exception e) {
            log.warn("获取请求URL失败", e);
            return "unknown";
        }
    }

    /**
     * 构建查询参数字符串
     *
     * @param params 查询参数
     * @return 查询参数字符串
     */
    public static String buildQueryString(Map<String, Object> params) {
        if (params == null || params.isEmpty()) {
            return "";
        }

        StringBuilder query = new StringBuilder();
        boolean first = true;

        for (Map.Entry<String, Object> entry : params.entrySet()) {
            if (entry.getValue() != null) {
                if (!first) {
                    query.append("&");
                }
                query.append(entry.getKey()).append("=").append(
                        URLEncoder.encode(entry.getValue().toString(), StandardCharsets.UTF_8));
                first = false;
            }
        }

        return query.toString();
    }

    /**
     * 获取请求头Map
     * 用于日志输出
     */
    private static Map<String, String> getRequestHeaders(ClassicHttpRequest request) {
        Map<String, String> headers = new HashMap<>();
        if (request.getHeaders() != null) {
            for (Header header : request.getHeaders()) {
                headers.put(header.getName(), header.getValue());
            }
        }
        return headers;
    }

    // ======================== 公共工具方法 ========================

    /**
     * 构建URL（带路径参数）
     *
     * @param baseUrl    基础URL
     * @param pathParams 路径参数
     * @return 构建后的URL
     */
    public static String buildUrl(String baseUrl, Map<String, Object> pathParams) {
        if (pathParams == null || pathParams.isEmpty()) {
            return baseUrl;
        }

        String url = baseUrl;
        for (Map.Entry<String, Object> entry : pathParams.entrySet()) {
            if (entry.getValue() != null) {
                url = url.replace("{" + entry.getKey() + "}",
                        URLEncoder.encode(entry.getValue().toString(), StandardCharsets.UTF_8));
            }
        }

        return url;
    }

    /**
     * 构建完整URL（带路径参数和查询参数）
     *
     * @param baseUrl     基础URL
     * @param pathParams  路径参数
     * @param queryParams 查询参数
     * @return 构建后的完整URL
     */
    public static String buildFullUrl(String baseUrl, Map<String, Object> pathParams, Map<String, Object> queryParams) {
        String url = buildUrl(baseUrl, pathParams);
        String queryString = buildQueryString(queryParams);

        if (!queryString.isEmpty()) {
            url += (url.contains("?") ? "&" : "?") + queryString;
        }

        return url;
    }

    /**
     * 创建默认请求头
     *
     * @return 请求头Map
     */
    public static Map<String, String> createDefaultHeaders() {
        Map<String, String> headers = new HashMap<>(DEFAULT_HEADERS);

        // 添加链路追踪ID
        String traceId = MDC.get(CommonCode.TRACE_ID);
        if (traceId != null) {
            headers.put("X-Trace-Id", traceId);
        }

        return headers;
    }

    /**
     * 创建表单请求头
     *
     * @return 请求头Map
     */
    public static Map<String, String> createFormHeaders() {
        Map<String, String> headers = new HashMap<>(DEFAULT_HEADERS);
        headers.put("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");

        // 添加链路追踪ID
        String traceId = MDC.get(CommonCode.TRACE_ID);
        if (traceId != null) {
            headers.put("X-Trace-Id", traceId);
        }

        return headers;
    }

    /**
     * 创建JSON请求头
     *
     * @return 请求头Map
     */
    public static Map<String, String> createJsonHeaders() {
        return createDefaultHeaders();
    }

    /**
     * 发送请求并解析为指定类型
     *
     * @param url          请求URL
     * @param responseType 响应类型
     * @return 解析后的对象
     */
    public static <T> T getForObject(String url, Class<T> responseType) {
        return getForObject(url, null, null, responseType);
    }

    // ======================== 高级功能 ========================

    /**
     * 发送请求并解析为指定类型（带参数）
     *
     * @param url          请求URL
     * @param params       查询参数
     * @param responseType 响应类型
     * @return 解析后的对象
     */
    public static <T> T getForObject(String url, Map<String, Object> params, Class<T> responseType) {
        return getForObject(url, params, null, responseType);
    }

    /**
     * 发送请求并解析为指定类型（带参数和请求头）
     *
     * @param url          请求URL
     * @param params       查询参数
     * @param headers      请求头
     * @param responseType 响应类型
     * @return 解析后的对象
     */
    public static <T> T getForObject(String url, Map<String, Object> params, Map<String, String> headers, Class<T> responseType) {
        HttpResponse response = get(url, params, headers);
        if (response.isSuccess()) {
            try {
                return JacksonUtils.toBean(response.getBody(), responseType);
            }
            catch (Exception e) {
                log.error("解析响应数据失败", e);
                return null;
            }
        }
        return null;
    }

    /**
     * 发送POST请求并解析为指定类型
     *
     * @param url          请求URL
     * @param data         请求数据
     * @param responseType 响应类型
     * @return 解析后的对象
     */
    public static <T> T postForObject(String url, Object data, Class<T> responseType) {
        return postForObject(url, data, null, responseType);
    }

    /**
     * 发送POST请求并解析为指定类型（带请求头）
     *
     * @param url          请求URL
     * @param data         请求数据
     * @param headers      请求头
     * @param responseType 响应类型
     * @return 解析后的对象
     */
    public static <T> T postForObject(String url, Object data, Map<String, String> headers, Class<T> responseType) {
        HttpResponse response = post(url, data, headers);
        if (response.isSuccess()) {
            try {
                return JacksonUtils.toBean(response.getBody(), responseType);
            }
            catch (Exception e) {
                log.error("解析响应数据失败", e);
                return null;
            }
        }
        return null;
    }

    /**
     * 批量GET请求
     *
     * @param urls URL列表
     * @return HTTP响应列表
     */
    public static List<HttpResponse> batchGet(List<String> urls) {
        List<HttpResponse> responses = new ArrayList<>();
        for (String url : urls) {
            responses.add(get(url));
        }
        return responses;
    }

    /**
     * 获取连接池状态信息
     *
     * @return 连接池状态信息
     */
    public static Map<String, Object> getConnectionPoolStats() {
        try {
            // 这里可以扩展获取连接池的统计信息
            Map<String, Object> stats = new HashMap<>();
            stats.put("status", "active");
            stats.put("timestamp", System.currentTimeMillis());
            return stats;
        }
        catch (Exception e) {
            Map<String, Object> stats = new HashMap<>();
            stats.put("status", "error");
            stats.put("error", e.getMessage());
            return stats;
        }
    }

    static {
        // 初始化默认请求头
        DEFAULT_HEADERS.put("User-Agent", "FinancesSettle-HttpClient/2.0");
        DEFAULT_HEADERS.put("Accept", "application/json, text/plain, */*");
        DEFAULT_HEADERS.put("Accept-Language", "zh-CN,zh;q=0.9,en;q=0.8");
        DEFAULT_HEADERS.put("Accept-Encoding", "gzip, deflate");
        DEFAULT_HEADERS.put("Connection", "keep-alive");
        DEFAULT_HEADERS.put("Content-Type", "application/json; charset=UTF-8");
    }
}
