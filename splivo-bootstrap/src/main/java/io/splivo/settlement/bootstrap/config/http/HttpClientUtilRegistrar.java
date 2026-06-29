package io.splivo.settlement.bootstrap.config.http;

import io.splivo.settlement.common.util.HttpClientUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;

import org.springframework.stereotype.Component;

/**
 * @author Cyborg
 * @since 2025/7/21 13:11
 */
@Slf4j
@Component
public class HttpClientUtilRegistrar {

    public HttpClientUtilRegistrar(CloseableHttpClient httpClient) {
        HttpClientUtils.setHttpClient(httpClient);
        log.debug("HttpClient工具类注册完成");
    }
}