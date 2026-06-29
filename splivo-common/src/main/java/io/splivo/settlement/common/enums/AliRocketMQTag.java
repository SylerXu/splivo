package io.splivo.settlement.common.enums;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;

import com.google.common.collect.ImmutableMap;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * RocketMQ消息标签枚举
 *
 * <p>只负责Tag的定义，不再包含Topic信息</p>
 * <p>Topic通过Spring配置动态注入</p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Getter
@RequiredArgsConstructor
public enum AliRocketMQTag {

    /**
     * 多笔支付成功Tag
     */
    MULTI_RECHARGE_PAY_SUCCESS(1, "多笔支付成功Tag", "multi_recharge_pay_success"),

    /**
     * 订单恢复成功Tag
     */
    RECOVER_RECOVER_ORDER_SUCCESS(2, "订单恢复成功Tag", "recover_recover_order_success"),

    /**
     * 单笔支付成功Tag
     */
    SINGLE_RECHARGE_PAY_SUCCESS(3, "单笔支付成功Tag", "single_recharge_pay_success"),

    /**
     * 单次退款成功Tag
     */
    SINGLE_REFUND_SUCCESS(4, "单次退款成功Tag", "single_refund_success"),

    /**
     * 订单退款Tag
     */
    RECOVER_ORDER_REFUND(5, "欠费订单退款Tag", "recover_order_refund");

    /**
     * 标签编码
     */
    private final int code;

    /**
     * 标签名称
     */
    private final String name;

    /**
     * 标签值
     */
    private final String value;

    /**
     * 标签值到枚举的映射缓存
     * <p>
     * 使用静态Map缓存，将getTagByValue方法的时间复杂度从O(n)优化到O(1)。
     * 在枚举类加载时初始化，之后不可修改。
     * </p>
     */
    private static final Map<String, AliRocketMQTag> TAG_MAP =
            Arrays.stream(values()).collect(ImmutableMap.toImmutableMap(AliRocketMQTag::getValue, Function.identity()));

    /**
     * 根据标签值获取对应的枚举实例
     * <p>
     * 使用缓存Map进行查询，时间复杂度为O(1)。
     * </p>
     *
     * @param tag 标签值
     * @return 对应的AliRocketMQTag枚举实例，如果未找到则返回null
     */
    public static AliRocketMQTag getTagByValue(String tag) {
        return TAG_MAP.get(tag);
    }
}
