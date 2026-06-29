package io.splivo.settlement.common.exception.error;

import io.splivo.settlement.common.exception.ErrorCode;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 分账订单错误码枚举
 * <p>
 * 专门管理分账订单查询和处理中的业务异常
 * </p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Getter
@AllArgsConstructor
public enum AllocOrderErrorCodeEnum implements ErrorCode {

    /**
     * 源订单编码参数无效
     */
    SOURCE_ORDER_CODE_INVALID(7001, "源订单编码和源订单编码列表必须至少传入一个"),

    /**
     * 源订单编码列表超出限制
     */
    SOURCE_ORDER_CODE_LIST_EXCEED_LIMIT(7002, "源订单编码列表最多支持10000个"),

    /**
     * 分账订单未找到
     */
    ALLOC_ORDER_NOT_FOUND(7003, "未找到对应的分账订单"),

    /**
     * 分账明细未找到
     */
    ALLOC_ORDER_ITEM_NOT_FOUND(7004, "未找到对应的分账明细"),

    /**
     * 分账状态无效
     */
    INVALID_ALLOC_STATUS(7005, "无效的分账状态"),

    /**
     * 查询参数无效
     */
    INVALID_QUERY_PARAMS(7006, "查询参数无效"),

    /**
     * 合作方编码不能为空
     */
    PARTNER_CODE_REQUIRED(7007, "合作方编码不能为空"),

    /**
     * 分账状态必填
     */
    ALLOC_STATUS_REQUIRED(7008, "分账状态或状态列表至少提供一个"),

    /**
     * 分账时间范围必填
     */
    ALLOC_DATE_RANGE_REQUIRED(7009, "分账时间范围（开始时间和结束时间）不能为空"),

    /**
     * 分账时间范围无效
     */
    INVALID_ALLOC_DATE_RANGE(7010, "分账开始时间不能晚于结束时间");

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
