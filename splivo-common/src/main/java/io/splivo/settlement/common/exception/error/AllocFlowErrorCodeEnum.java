package io.splivo.settlement.common.exception.error;

import io.splivo.settlement.common.exception.ErrorCode;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 分账流程错误码枚举
 * <p>
 * 专门管理分账流程中的业务异常
 * </p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Getter
@AllArgsConstructor
public enum AllocFlowErrorCodeEnum implements ErrorCode {

    /**
     * 分账规则配置格式错误
     */
    RULE_CONFIG_PARSE_ERROR(5001, "分账规则配置格式错误，无法解析"),

    /**
     * 分账金额计算错误
     */
    AMOUNT_CALCULATION_ERROR(5002, "分账金额计算错误，总额不匹配"),

    /**
     * 分账订单保存失败
     */
    ALLOC_ORDER_SAVE_FAILED(5003, "分账订单保存失败"),

    /**
     * 分账明细保存失败
     */
    ALLOC_ORDER_ITEM_SAVE_FAILED(5004, "分账明细保存失败"),

    /**
     * 分账订单编码生成失败
     */
    ALLOC_ORDER_CODE_GENERATE_FAILED(5005, "分账订单编码生成失败"),

    /**
     * 商户分账配置未找到
     */
    MERCHANT_ALLOC_CONFIG_NOT_FOUND(5006, "商户分账配置未找到"),

    /**
     * 未找到匹配的分账规则
     */
    RULE_NOT_FOUND(5007, "未找到匹配的分账规则"),

    /**
     * 未知的支付类型
     */
    UNKNOWN_PAY_TYPE(5008, "未知的支付类型"),

    /**
     * Bill服务创建订单失败
     */
    BILL_ORDER_CREATE_FAILED(5009, "Bill服务创建订单失败"),

    /**
     * 更新outOrderCode失败
     */
    UPDATE_OUT_ORDER_CODE_FAILED(5010, "更新outOrderCode失败"),

    /**
     * 支付渠道查询失败
     */
    PAYMENT_CHANNEL_QUERY_FAILED(5011, "支付渠道查询失败"),

    /**
     * 未找到可用的支付渠道
     */
    PAYMENT_CHANNEL_NOT_FOUND(5012, "未找到可用的支付渠道"),

    /**
     * Bill服务支付请求失败
     */
    BILL_PAYMENT_FAILED(5013, "Bill服务支付请求失败"),

    /**
     * 批量支付暂不支持
     */
    MULTI_PAY_NOT_SUPPORTED(5014, "批量支付流程暂不支持"),

    /**
     * 更新分账订单失败
     */
    ALLOC_ORDER_UPDATE_FAILED(5015, "更新分账订单失败"),

    /**
     * 更新分账明细失败
     */
    ALLOC_ORDER_ITEM_UPDATE_FAILED(5016, "更新分账明细失败"),

    /**
     * 单笔支付请求订单数量不合法
     */
    SINGLE_PAY_REQUEST_ORDER_COUNT_INVALID(5017, "单笔支付请求只能用于订单数量为1的场景"),

    /**
     * 订单或支付渠道信息不完整
     */
    PAYMENT_REQUEST_DATA_INCOMPLETE(5018, "订单或支付渠道信息不完整"),

    /**
     * 未找到匹配的构建策略
     */
    BUILD_STRATEGY_NOT_FOUND(5019, "未找到匹配的分账订单明细构建策略");

    /**
     * 错误码
     */
    private final int code;

    /**
     * 错误信息
     */
    private final String message;

    @Override
    public int getErrorCode() {
        return code;
    }

    @Override
    public String getErrorMsg() {
        return message;
    }
}
