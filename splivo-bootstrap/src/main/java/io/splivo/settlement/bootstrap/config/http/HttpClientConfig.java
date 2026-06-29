package io.splivo.settlement.bootstrap.config.http;

import javax.net.ssl.SSLContext;

import lombok.Data;
import org.apache.hc.client5.http.config.RequestConfig;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManager;
import org.apache.hc.client5.http.socket.ConnectionSocketFactory;
import org.apache.hc.client5.http.socket.PlainConnectionSocketFactory;
import org.apache.hc.client5.http.ssl.SSLConnectionSocketFactory;
import org.apache.hc.client5.http.ssl.TrustAllStrategy;
import org.apache.hc.core5.http.config.Registry;
import org.apache.hc.core5.http.config.RegistryBuilder;
import org.apache.hc.core5.ssl.SSLContextBuilder;
import org.apache.hc.core5.util.TimeValue;
import org.apache.hc.core5.util.Timeout;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

/**
 * <p>
 * HTTP客户端配置 (HTTP Client Configuration)
 * </p>
 * <p>
 * 基于 Apache HttpClient 5, 提供连接池、超时和SSL等企业级配置。
 * Based on Apache HttpClient 5, providing enterprise-level configurations for connection pooling, timeouts, and SSL.
 * </p>
 * <p>
 * <b>YML配置示例 (YML Configuration Example):</b>
 * <pre>
 * settlement:
 *   httpclient:
 *     pool:
 *       # 连接池最大连接数 (Max total connections in the pool)
 *       max-total: 200
 *       # 每个路由(目标主机)的最大并发连接数 (Max connections per route/host)
 *       max-per-route: 50
 *       # 连接池中连接的空闲超时时间(毫秒), 超时后会被清理 (Idle connection timeout in ms)
 *       idle-timeout: 60000
 *       # 连接的存活时间(毫秒), 到达此时间后会被标记为过期 (Time to live for a connection in ms)
 *       time-to-live: 60000
 *     timeout:
 *       # 与服务器建立连接的超时时间(毫秒) (Connection timeout to the server in ms)
 *       connect-timeout: 10000
 *       # 读取服务器响应数据的超时时间(毫秒), 即Socket超时 (Socket timeout/response data reading timeout in ms)
 *       socket-timeout: 10000
 *       # 从连接池获取连接的超时时间(毫秒) (Connection request timeout from the connection pool in ms)
 *       connection-request-timeout: 5000
 *       # 等待服务器完整响应的超时时间(毫秒) (Full response timeout from the server in ms)
 *       response-timeout: 30000
 *     ssl:
 *       # 是否信任所有SSL证书, 生产环境强烈建议设为 false (Trust all SSL certificates, 'false' is strongly recommended for production)
 *       trust-all: true
 * </pre>
 *
 * @author Cyborg
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "settlement.httpclient")
public class HttpClientConfig {

    /**
     * 连接池配置
     */
    private Pool pool = new Pool();

    /**
     * 超时配置
     */
    private TimeoutConfig timeout = new TimeoutConfig();

    /**
     * SSL配置
     */
    private Ssl ssl = new Ssl();

    /**
     * 创建主要的HTTP客户端
     */
    @Bean
    @Primary
    public CloseableHttpClient httpClient() {
        return HttpClients.custom()
                .setConnectionManager(connectionManager())
                .setDefaultRequestConfig(requestConfig())
                .evictExpiredConnections()
                .evictIdleConnections(TimeValue.ofMilliseconds(pool.getIdleTimeout()))
                .build();
    }

    /**
     * 创建连接管理器
     */
    @Bean
    public PoolingHttpClientConnectionManager connectionManager() {
        // 创建SSL上下文
        SSLContext sslContext = createSSLContext();

        // 创建连接socket工厂注册表
        Registry<ConnectionSocketFactory> socketFactoryRegistry = RegistryBuilder.<ConnectionSocketFactory>create()
                .register("http", PlainConnectionSocketFactory.getSocketFactory())
                .register("https", new SSLConnectionSocketFactory(sslContext))
                .build();

        // 创建连接管理器
        PoolingHttpClientConnectionManager connectionManager = new PoolingHttpClientConnectionManager(socketFactoryRegistry);

        // 设置连接池参数
        connectionManager.setMaxTotal(pool.getMaxTotal());
        connectionManager.setDefaultMaxPerRoute(pool.getMaxPerRoute());

        return connectionManager;
    }

    /**
     * 创建请求配置
     */
    @Bean
    public RequestConfig requestConfig() {
        return RequestConfig.custom()
                .setConnectionRequestTimeout(Timeout.ofMilliseconds(timeout.getConnectionRequestTimeout()))
                .setResponseTimeout(Timeout.ofMilliseconds(timeout.getResponseTimeout()))
                .build();
    }

    /**
     * 创建SSL上下文
     */
    private SSLContext createSSLContext() {
        try {
            SSLContextBuilder builder = SSLContextBuilder.create();

            if (ssl.isTrustAll()) {
                builder.loadTrustMaterial(TrustAllStrategy.INSTANCE);
            }

            return builder.build();
        }
        catch (Exception e) {
            throw new RuntimeException("创建SSL上下文失败", e);
        }
    }

    /**
     * 连接池配置
     */
    @Data
    public static class Pool {
        /**
         * 最大连接数
         */
        private int maxTotal = 200;

        /**
         * 每个路由的最大连接数
         */
        private int maxPerRoute = 50;

        /**
         * 连接空闲超时时间（毫秒）
         */
        private long idleTimeout = 60000L;

        /**
         * 连接存活时间（毫秒）
         */
        private long timeToLive = 60000L;
    }

    /**
     * 超时配置
     */
    @Data
    public static class TimeoutConfig {
        /**
         * 连接超时时间（毫秒）
         */
        private long connectTimeout = 10000L;

        /**
         * Socket超时时间（毫秒）
         */
        private long socketTimeout = 10000L;

        /**
         * 从连接池获取连接超时时间（毫秒）
         */
        private long connectionRequestTimeout = 5000L;

        /**
         * 响应超时时间（毫秒）
         */
        private long responseTimeout = 30000L;
    }

    /**
     * SSL配置
     */
    @Data
    public static class Ssl {
        /**
         * 是否信任所有证书
         */
        private boolean trustAll = true;
    }
} 