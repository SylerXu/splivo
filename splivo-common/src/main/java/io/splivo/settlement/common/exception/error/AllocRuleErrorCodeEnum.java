package io.splivo.settlement.common.exception.error;

import io.splivo.settlement.common.exception.ErrorCode;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 分账规则错误码枚举
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Getter
@AllArgsConstructor
public enum AllocRuleErrorCodeEnum implements ErrorCode {

    /**
     * 业务场景类型无效
     */
    INVALID_BIZ_TYPE(4001, "无效的业务场景类型"),

    /**
     * 分账类型无效
     */
    INVALID_ALLOC_TYPE(4002, "无效的分账类型"),

    /**
     * 支付发起方列表为空
     */
    EMPTY_INITIATOR_PARTNER_LIST(4003, "支付发起方列表不能为空"),

    /**
     * 分账规则已存在
     */
    RULE_ALREADY_EXISTS(4004, "创建方已存在相同类型的分账规则"),

    /**
     * 业务编码规则已存在
     */
    BIZ_CODE_RULE_EXISTS(4005, "业务编码的分账规则已存在"),

    /**
     * 分账比例精度超限
     */
    RATIO_PRECISION_EXCEEDED(4006, "分账比例精度不能超过小数点后4位"),

    /**
     * 分账比例范围无效
     */
    INVALID_RATIO_RANGE(4007, "分账比例必须在0到1之间"),

    /**
     * 分账比例总和不等于100%
     */
    RATIO_SUM_NOT_HUNDRED(4008, "订单来源方的分账比例总和必须为100%"),

    /**
     * 分账规则保存失败
     */
    SAVE_RULE_FAILED(4009, "分账规则保存失败"),

    /**
     * 发现多个启用的分账规则
     */
    MULTIPLE_ENABLED_RULES(4010, "发现多个启用的分账规则"),

    /**
     * 来源方分账配置未找到
     */
    SOURCE_PARTNER_CONFIG_NOT_FOUND(4011, "来源方分账配置未找到"),

    /**
     * 分账规则保存失败
     */
    EDIT_SAVE_RULE_FAILED(4012, "编辑分账规则保存失败"),

    /**
     * 分组编码对应的规则不存在
     */
    GROUP_CODE_RULE_NOT_FOUND(4013, "分组编码对应的分账规则不存在"),

    /**
     * 不支持的业务类型
     */
    UNSUPPORTED_BIZ_TYPE(4014, "不支持的业务类型"),

    /**
     * 业务编码格式错误
     */
    INVALID_BIZ_CODE_FORMAT(4015, "bizCode业务编码格式错误"),

    /**
     * 外部服务调用失败
     */
    EXTERNAL_SERVICE_CALL_FAILED(4016, "外部服务调用失败"),

    /**
     * 外部服务返回数据为空
     */
    EXTERNAL_SERVICE_EMPTY_RESPONSE(4017, "外部服务返回数据为空"),

    /**
     * 归档旧规则失败
     */
    ARCHIVE_OLD_RULES_FAILED(4018, "归档旧规则失败"),

    /**
     * 批量新增规则失败
     */
    BATCH_SAVE_RULES_FAILED(4019, "批量新增规则失败"),

    /**
     * 分账比例校验失败
     */
    ALLOC_RATIO_VALIDATION_FAILED(4020, "分账比例校验失败"),

    /**
     * 微信和支付宝必须同时配置
     */
    WECHAT_ALIPAY_MUST_COEXIST(4021, "收款商户的微信和支付宝必须同时配置"),

    /**
     * 支付发起方分账规则不存在
     */
    INITIATOR_ALLOC_RULE_NOT_FOUND(4022, "支付发起方分账规则不存在"),

    /**
     * 支付发起方分账规则已存在
     */
    INITIATOR_ALLOC_RULE_ALREADY_EXISTS(4023, "该支付发起方分账规则已存在，不允许重复添加");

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
