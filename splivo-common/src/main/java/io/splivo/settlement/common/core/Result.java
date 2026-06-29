package io.splivo.settlement.common.core;

import io.splivo.settlement.common.exception.CommonCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 统一响应结果类
 * <p>
 * 封装API接口的统一响应格式，包含响应码、响应消息和响应数据
 * </p>
 *
 * @param <T> 响应数据类型
 * @author Splivo Team
 * @since 2.2.0
 */
@Getter
@Setter
@ToString
public class Result<T> {

    private String message = "success";

    private int code = CommonCode.SUCCESS_CODE;

    private T data;

    public Result() {
        super();
    }

    public Result(int code) {
        this.code = code;
    }

    public Result(int code, T data) {
        this(code);
        this.data = data;
    }

    public Result(int code, String message) {
        this(code);
        this.message = message;
    }

    public Result(int code, T data, String message) {
        this(code, message);
        this.data = data;
    }
}
