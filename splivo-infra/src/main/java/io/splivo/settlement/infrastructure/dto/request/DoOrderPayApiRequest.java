package io.splivo.settlement.infrastructure.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * 单笔支付请求（分账订单V2）
 *
 * @author Cyborg
 * @since 2025/10/22
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class DoOrderPayApiRequest {

    /**
     * 订单编码
     */
    private String orderCode;

    /**
     * 用户编码
     */
    private String userCode;

    /**
     * 账户编码
     */
    private String accountCode;

    /**
     * 支付方式
     */
    private String payMethod;

    /**
     * 子支付方式
     */
    private String subPayMethod;

    /**
     * 渠道名称
     */
    private String channelName;

    /**
     * 渠道机构名称
     */
    private String channelOrgName;

    /**
     * 用户开放ID
     */
    private String openId;

    /**
     * 合作方编码
     */
    private String partnerCode;

    private String appName;

}

