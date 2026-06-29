package io.splivo.settlement.common.exception.error;

import io.splivo.settlement.common.exception.ErrorCode;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * ParkingBill服务错误码枚举
 * <p>
 * 专门管理ParkingBill微服务集成中的业务异常
 * </p>
 *
 * <p>错误码范围：8000-8999</p>
 * <p>只定义当前实际使用的错误码，未来需要时再扩展</p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Getter
@AllArgsConstructor
public enum BillServiceErrorCodeEnum implements ErrorCode {

    /**
     * 批量充值接口调用失败
     */
    MULTI_RECHARGE_CALL_FAILED(8100, "批量充值接口调用失败"),

    /**
     * 批量充值接口返回数据为空
     */
    MULTI_RECHARGE_EMPTY_RESPONSE(8200, "批量充值接口返回数据为空"),

    /**
     * 批量创建ParkingBill订单失败
     */
    BATCH_CREATE_PARKING_BILL_ORDER_FAILED(8300, "批量创建ParkingBill订单失败"),

    /**
     * 创建单个ParkingBill订单失败
     */
    CREATE_SINGLE_PARKING_BILL_ORDER_FAILED(8310, "创建单个ParkingBill订单失败"),

    /**
     * 解析ParkingBill响应失败
     */
    PARSE_PARKING_BILL_RESPONSE_FAILED(8320, "解析ParkingBill响应失败"),

    /**
     * ParkingBill响应中orderCode为空
     */
    PARKING_BILL_RESPONSE_ORDER_CODE_EMPTY(8330, "ParkingBill响应中orderCode为空");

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
