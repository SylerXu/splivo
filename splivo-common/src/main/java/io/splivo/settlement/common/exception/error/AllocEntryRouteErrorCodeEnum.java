package io.splivo.settlement.common.exception.error;

import io.splivo.settlement.common.exception.ErrorCode;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 分账入口路由错误码枚举
 * <p>
 * 专门管理分账入口路由查询和处理中的业务异常
 * </p>
 *
 * <p>错误码范围：7100-7199</p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Getter
@AllArgsConstructor
public enum AllocEntryRouteErrorCodeEnum implements ErrorCode {

    /**
     * 分账入口路由不存在
     */
    ALLOC_ENTRY_ROUTE_NOT_FOUND(7101, "分账入口路由不存在"),

    /**
     * 分账入口路由已存在
     */
    ALLOC_ENTRY_ROUTE_ALREADY_EXISTS(7102, "分账入口路由已存在"),

    /**
     * entry_code无效
     */
    ENTRY_CODE_INVALID(7103, "entry_code无效"),

    /**
     * 删除分账入口路由失败
     */
    DELETE_ALLOC_ENTRY_ROUTE_FAILED(7104, "删除分账入口路由失败"),

    /**
     * 保存分账入口路由失败
     */
    SAVE_ALLOC_ENTRY_ROUTE_FAILED(7105, "保存分账入口路由失败");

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
