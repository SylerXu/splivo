package io.splivo.settlement.app.payment.client;

import java.util.List;

import io.splivo.settlement.app.payment.dto.QueryPaymentChannelResponseDto;

/**
 * @author Cyborg
 * @since 2026/1/24 15:23
 */
public interface PaymentGateClient {


    /**
     * 批量查询支付渠道
     *
     * @param request 查询支付渠道列表请求
     * @return 支付渠道响应列表
     */
    List<QueryPaymentChannelResponseDto> queryPaymentChannelList(
            List<String> partnerCodeList,
            String loginType,
            String userAgent,
            boolean isMerge
    );


    /**
     * 批量查询支付渠道
     *
     * @param request 查询支付渠道列表请求
     * @return 支付渠道响应列表
     */
    QueryPaymentChannelResponseDto queryPaymentChannel(
            String partnerCodeList,
            String loginType,
            String userAgent,
            boolean isMerge
    );
}
