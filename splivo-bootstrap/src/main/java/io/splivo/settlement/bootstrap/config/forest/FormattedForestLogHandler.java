package io.splivo.settlement.bootstrap.config.forest;

import com.dtflys.forest.logging.DefaultLogHandler;
import com.dtflys.forest.logging.RequestLogMessage;
import com.dtflys.forest.logging.ResponseLogMessage;
import org.apache.commons.lang3.StringUtils;

/**
 * 格式化Forest日志处理器
 * <p>
 * 简化日志输出格式：
 * <ul>
 *     <li>请求日志：请求地址 + 请求参数（body）在同一行</li>
 *     <li>响应日志：请求地址 + 响应内容（content）在同一行</li>
 * </ul>
 * </p>
 *
 * @author Cyborg
 * @since 2025/11/18 14:19
 */
public class FormattedForestLogHandler extends DefaultLogHandler {

    /**
     * 打印请求日志
     * <p>
     * 输出格式：请求地址 + 请求参数（body）在同一行
     * </p>
     *
     * @param requestLogMessage 请求日志消息
     */
    @Override
    public void logRequest(RequestLogMessage requestLogMessage) {
        var request = requestLogMessage.getRequest();
        var url = request.getUrl();
        var body = requestLoggingBody(requestLogMessage);

        var content = new StringBuilder();
        content.append("Request: ").append(url);
        if (StringUtils.isNotEmpty(body)) {
            content.append(" | Body: ").append(body);
        }

        logContent(content.toString());
    }

    /**
     * 打印响应内容日志
     * <p>
     * 输出格式：请求地址 + 响应内容（content）在同一行
     * </p>
     *
     * @param responseLogMessage 响应日志消息
     */
    @Override
    public void logResponseContent(ResponseLogMessage responseLogMessage) {
        var response = responseLogMessage.getResponse();
        if (response == null) {
            return;
        }

        var request = response.getRequest();
        var url = request != null ? request.getUrl() : "Unknown";
        var content = response.getContent();

        var logMessage = new StringBuilder();
        logMessage.append("Response: ").append(url);
        if (StringUtils.isNotEmpty(content)) {
            logMessage.append(" | Content: ").append(content);
        }

        logContent(logMessage.toString());
    }
}
