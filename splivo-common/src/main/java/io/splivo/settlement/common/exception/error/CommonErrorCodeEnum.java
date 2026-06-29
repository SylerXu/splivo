package io.splivo.settlement.common.exception.error;

import io.splivo.settlement.common.exception.ErrorCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 通用错误码枚举
 * <p>
 * 定义系统级别的通用错误码，适用于所有业务场景。
 * </p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Getter
@RequiredArgsConstructor
public enum CommonErrorCodeEnum implements ErrorCode {

    SUCCESS(200, "成功"),

    FAIL(500, "失败"),

    NOT_FOUND(404, "未找到"),

    UNAUTHORIZED(401, "未授权"),

    FORBIDDEN(403, "禁止访问"),

    NOT_ACCEPTABLE(406, "不支持的媒体类型"),

    NOT_SUPPORTED(415, "不支持的请求"),

    METHOD_NOT_ALLOWED(405, "不允许的方法"),

    INTERNAL_SERVER_ERROR(500, "服务器内部错误"),

    RepetitiveOperation(1001, "请勿重复操作"),

    PARAM_ERROR(1002, "参数错误"),

    SIGNATURE_FAILED(1003, "签名失败"),

    UTILITY_CLASS_CANNOT_BE_INSTANTIATED(10416, "Utility class cannot be instantiated"),

    VALIDATOR_NOT_INITIALIZED(10417, "验证器未初始化");

    private final int code;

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
