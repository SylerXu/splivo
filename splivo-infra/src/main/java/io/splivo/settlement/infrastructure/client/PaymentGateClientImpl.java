package io.splivo.settlement.infrastructure.client;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import io.splivo.settlement.app.payment.client.PaymentGateClient;
import io.splivo.settlement.app.payment.dto.QueryPaymentChannelResponseDto;
import io.splivo.settlement.common.constant.StringConstants;
import io.splivo.settlement.common.constant.api.GateServiceApi;
import io.splivo.settlement.common.enums.PayMethodEnum;
import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.error.AllocFlowErrorCodeEnum;
import io.splivo.settlement.common.exception.error.GateServiceErrorCodeEnum;
import io.splivo.settlement.common.util.BizExceptionUtils;
import io.splivo.settlement.common.util.HttpClientUtils;
import io.splivo.settlement.infrastructure.api.MicroServiceAccessKeyProperties;
import io.splivo.settlement.infrastructure.api.MicroServiceUrlBuilder;
import io.splivo.settlement.infrastructure.util.AccessServiceUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;

import org.springframework.stereotype.Component;

/**
 * @author Cyborg
 * @since 2026/1/24 15:37
 */
@Slf4j
@Component
public class PaymentGateClientImpl implements PaymentGateClient {

    @Override
    public List<QueryPaymentChannelResponseDto> queryPaymentChannelList(List<String> partnerCodeList, String loginType, String userAgent, boolean isMerge) {
        try {
            var params = new HashMap<String, String>();
            // 1. 根据业务参数查找匹配的支付方式枚举
            PayMethodEnum payMethodEnum = PayMethodEnum.findBy(loginType, userAgent, isMerge);
            if (payMethodEnum == null) {
                throw new BizException(AllocFlowErrorCodeEnum.PAYMENT_CHANNEL_QUERY_FAILED);
            }

            // 处理 partnerCodeList，转为 JSON 数组字符串
            if (partnerCodeList != null && !partnerCodeList.isEmpty()) {
                params.put("partnerCodeList", String.join(",", partnerCodeList));
            }

            params.put("payMethod", payMethodEnum.getPayMethod());
            params.put("subPayMethod", payMethodEnum.getSubPayMethod());
            params.put("appName", StringConstants.ALLOC_ORDER_TYPE);
            AccessServiceUtils.encryptParam(params, MicroServiceAccessKeyProperties.GATE);

            // 3. 获取服务URL
            var serviceUrl = MicroServiceUrlBuilder.getGateServiceUrl(GateServiceApi.QUERY_PAYMENT_CHANNEL_LIST);

            // 4. 发起POST表单请求
            var response = HttpClientUtils.postFormForDataList(
                    serviceUrl,
                    Map.copyOf(params),
                    QueryPaymentChannelResponseDto.class
            );

            // 5. 验证响应
            if (CollectionUtils.isEmpty(response)) {
                throw new BizException(GateServiceErrorCodeEnum.GATE_SERVICE_EMPTY_RESPONSE);
            }
            return response;

        }
        catch (Exception e) {
            if (!(e instanceof BizException)) {
                log.error("调用Gate服务批量查询渠道失败：{}", BizExceptionUtils.formatException(e));
                throw new BizException(GateServiceErrorCodeEnum.GATE_SERVICE_CALL_FAILED);
            }
            throw e;
        }
    }

    @Override
    public QueryPaymentChannelResponseDto queryPaymentChannel(String partnerCode, String loginType, String userAgent, boolean isMerge) {
        try {
            // 1. 构建请求参数
            // 1. 根据业务参数查找匹配的支付方式枚举
            PayMethodEnum payMethodEnum = PayMethodEnum.findBy(loginType, userAgent, isMerge);
            if (payMethodEnum == null || partnerCode == null || partnerCode.isEmpty()) {
                throw new BizException(AllocFlowErrorCodeEnum.PAYMENT_CHANNEL_QUERY_FAILED);
            }
            var params = new HashMap<String, String>();

            params.put("partnerCode", partnerCode);
            params.put("payMethod", payMethodEnum.getPayMethod());
            params.put("subPayMethod", payMethodEnum.getSubPayMethod());
            params.put("channelName", StringConstants.ALLOC_ORDER_TYPE);
            params.put("channelOrgName", StringConstants.ALLOC_ORDER_TYPE);
            params.put("appName", StringConstants.ALLOC_ORDER_TYPE);

            // 2. 参数加密
            var encryptedParams = new HashMap<>(params);
            AccessServiceUtils.encryptParam(encryptedParams, MicroServiceAccessKeyProperties.GATE);

            // 3. 获取服务URL
            var serviceUrl = MicroServiceUrlBuilder.getGateServiceUrl(GateServiceApi.QUERY_CHANNEL_NAME);

            log.info("调用Gate服务 url={}, params={}", serviceUrl, encryptedParams);

            // 4. 发起POST表单请求
            var response = HttpClientUtils.postFormForDataObject(
                    serviceUrl,
                    Map.copyOf(encryptedParams),
                    QueryPaymentChannelResponseDto.class
            );

            // 5. 验证响应
            if (response == null) {
                log.error("Gate服务调用失败：返回数据为空");
                throw new BizException(GateServiceErrorCodeEnum.GATE_SERVICE_EMPTY_RESPONSE);
            }
            return response;

        }
        catch (Exception e) {
            // 如果不是已知的BizException，则包装为通用外部服务调用失败
            if (!(e instanceof BizException)) {
                throw new BizException(GateServiceErrorCodeEnum.GATE_SERVICE_CALL_FAILED);
            }
            throw e;
        }
    }
}
