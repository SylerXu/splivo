package io.splivo.settlement.common.constant.api;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * 账单服务API接口路径常量
 *
 * @author Cyborg
 * @since 1.0.0
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class BillServiceApi {

    /**
     * 通用下单接口
     * <p>请求方式：POST</p>
     * <p>Content-Type：application/x-www-form-urlencoded</p>
     */
    public static final String PARKING_BILL_DO_COMMON_ORDER = "/parkingBill/order/doCommonOrder";

    /**
     * 批量充值接口
     * <p>请求方式：POST</p>
     * <p>Content-Type：application/json</p>
     */
    public static final String PARKING_BILL_DO_MULTI_RECHARGE = "/parkingBill/recharge/doMultiRecharge";

    /**
     * 单笔支付接口
     * <p>请求方式：POST</p>
     * <p>Content-Type：application/x-www-form-urlencoded</p>
     */
    public static final String PARKING_BILL_DO_ORDER_PAY = "/parkingBill/order/doOrderPay";

    /**
     * 分账退款申请接口
     * <p>请求方式：POST</p>
     * <p>Content-Type：application/json</p>
     */
    public static final String PARKING_BILL_ALLOC_REFUND_APPLY = "/parkingBill/refund/allocRefundAppy";
} 