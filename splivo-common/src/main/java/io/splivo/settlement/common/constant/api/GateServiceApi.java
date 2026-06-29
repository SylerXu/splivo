package io.splivo.settlement.common.constant.api;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * 网关服务API接口路径常量
 *
 * @author Cyborg
 * @since 1.0.0
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class GateServiceApi {

    /**
     * 查询通道名称接口
     * <p>请求方式：POST</p>
     */
    public static final String QUERY_CHANNEL_NAME = "/parkingGate/channel/queryChannelName";

    /**
     * 查询支付渠道列表接口
     * <p>请求方式：POST</p>
     * <p>Content-Type：application/x-www-form-urlencoded</p>
     */
    public static final String QUERY_PAYMENT_CHANNEL_LIST = "/parkingGate/channel/queryPaymentChannelList";


    /**
     * 插入通道配置接口
     * <p>请求方式：POST</p>
     * <p>Content-Type：application/x-www-form-urlencoded</p>
     */
    public static final String INSERT_CHANNEL_CONFIG = "/parkingGate/channel/insertChannelConfig";
}
