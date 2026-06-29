package io.splivo.settlement.app.payment.dto;

import java.time.LocalDateTime;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 支付渠道查询响应
 *
 * @author Gemini
 * @since 2025/07/23
 */
@Data
@Accessors(chain = true)
public class QueryPaymentChannelResponseDto {

    private Long channelConfigId;

    private LocalDateTime inputDate;

    private LocalDateTime updateDate;

    private String payMethod;

    private String subPayMethod;

    private String channelName;

    private String partnerCode;

    private String mchId;

    private String status;

    private String posId;

    private String parentMchId;

    private Integer weight;

    private String channelConfigCode;

    private Integer version;

    private Integer type;

    private String config;

    private String account;

    private String channelOrgName;

    private Long channelConfigAppId;

    private String appName;
}
