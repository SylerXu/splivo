package io.splivo.settlement.infrastructure.restapi;

import lombok.Data;

/**
 * REST API统一响应封装类
 * <p>
 * 用于封装外部服务调用的统一响应格式
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/24
 */
@Data
public class RestResponse<T> {

    /**
     * 响应编码
     */
    private String code;

    /**
     * 响应消息
     */
    private String message;

    /**
     * 链路追踪ID
     */
    private String traceId;

    /**
     * 响应数据
     */
    private T data;

    /**
     * 成功状态码
     */
    public static final String SUCCESS_CODE = "200";

    /**
     * 判断响应是否成功
     *
     * @return 如果响应码等于成功状态码则返回true，否则返回false
     */
    public boolean isSuccess() {
        return SUCCESS_CODE.equals(code);
    }

    /**
     * 判断响应是否成功且数据不为空
     * <p>
     * 检查RestResponse对象是否满足以下条件：
     * 1. 对象不为null；
     * 2. 响应状态为成功（通过isSuccess方法判断）；
     * 3. 响应数据不为null。
     * </p>
     *
     * @param response 待检查的RestResponse对象
     * @return 如果满足所有条件则返回true，否则返回false
     */
    public static boolean isSuccessful(RestResponse<?> response) {
        return response != null && response.isSuccess() && response.getData() != null;
    }

    /**
     * 判断响应是否失败
     *
     * @param response 待检查的RestResponse对象
     * @return 如果响应失败则返回true，否则返回false
     */
    public static boolean isUnsuccessful(RestResponse<?> response) {
        return response == null || !response.isSuccess() || response.getData() == null;
    }
}
