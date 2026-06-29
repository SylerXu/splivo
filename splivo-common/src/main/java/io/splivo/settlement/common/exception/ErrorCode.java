package io.splivo.settlement.common.exception;

/**
 * 错误码接口
 * <p>
 * 定义错误码的标准接口，所有错误码枚举都应实现此接口。
 * </p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
public interface ErrorCode {

    /** 系统错误 */
    int SYSTEM_ERROR = 10500;

    /** 认证失败 */
    int AUTHENTICATION_FAIL = 10401;

    /** 参数处理失败 */
    int PARSE_PARAMETERS_ERROR = 10505;

    /** 参数验证失败 */
    int VALIDATE_PARAMETERS_ERROR = 10506;

    /** 重复操作异常 */
    int REPETITIVE_OPERATION_ERROR = 10507;

    /** 资源不存在 */
    int SOURCES_NOT_EXIST = 10404;

    /** 数据不存在 */
    int DATA_NOT_EXIST = 10405;

    /** 不支持的操作 */
    int UN_SUPPORTED_OPERATE = 10415;

    /** 危险SQL异常 */
    int DANGER_SQL = 10512;

    /**
     * 获取错误代码
     *
     * @return 错误代码，用于标识具体的错误类型
     */
    int getErrorCode();

    /**
     * 获取错误消息
     *
     * @return 错误消息，描述错误的详细信息
     */
    String getErrorMsg();
}
