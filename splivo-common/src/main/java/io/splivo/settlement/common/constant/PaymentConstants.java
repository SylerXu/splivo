package io.splivo.settlement.common.constant;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * 支付相关常量类
 * <p>
 * 提供支付业务相关的常量定义
 * </p>
 *
 * @author Cyborg
 * @since 2025/11/24
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class PaymentConstants {

    /**
     * 业务类型：单笔订单
     */
    public static final String BIZ_TYPE_SINGLE_ORDER = "single_order";

    /**
     * 业务类型：合并订单
     */
    public static final String BIZ_TYPE_MERGE_ORDER = "merge_order";
}

