package io.splivo.settlement.infrastructure.dto.request;

import java.math.BigDecimal;
import java.util.List;

import lombok.Data;

/**
 * <pre>{@code
 * {
 *   "userCode": "用户编号",
 *   "accountCode": "账户编号",
 *   "openId": "用户OpenID",
 *   "payMethod": "支付方式",
 *   "subPayMethod": "子支付方式",
 *   "channelName": "渠道名称",
 *   "channelOrgName": "渠道机构名称",
 *   "appName": "应用名称",
 *   "orderItemList": [
 *     {
 *       "orderCode": "订单编号",
 *       "orderAmount": "订单金额",
 *       "partnerCode": "合作方编号"
 *     }
 *   ]
 * }
 * }
 * </pre>
 *
 * @author Cyborg
 * @since 2025/11/10 16:14
 */
@Data
public class DoMultiRechargeApiRequestV2 {

    /**
     * 用户编号
     */
    private String userCode;

    /**
     * 账户编号
     */
    private String accountCode;

    /**
     * 用户OpenID
     */
    private String openId;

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
     * 应用名称
     */
    private String appName;

    /**
     * 订单项列表
     */
    private List<OrderItem> orderItemList;


    @Data
    public static class OrderItem {

        /**
         * 订单编号
         */
        private String orderCode;

        /**
         * 订单金额
         */
        private BigDecimal orderAmount;

        /**
         * 合作方编号
         */
        private String partnerCode;
    }
}