package io.splivo.settlement.common.constant;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * 字符串常量类
 * <p>
 * 提供公共业务字符串常量
 * </p>
 * @author Cyborg
 * @since 2025/7/21 14:08
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class StringConstants {

    /** 分账订单类型 */
    public static final String ALLOC_ORDER_TYPE = "分账";

    /** 分账付场景类型 */
    public static final String ALLOC_ORDER_SCENES_TYPE = "分账付";

    /** RocketMQ Tag 表达式分隔符 */
    public static final String TAG_EXPR_DELIMITER = "||";

    /** 时间戳参数名 */
    public static final String TIMESTAMP = "timeStamp";

    /** 签名参数名 */
    public static final String SIGN = "sign";

    /** URL参数分隔符 */
    public static final String PARAM_SEPARATOR = "&";

    /** URL键值对分隔符 */
    public static final String KEY_VALUE_SEPARATOR = "=";

    /** 美式时间格式 */
    public static final String US_TIME_FORMAT = "MMM d, yyyy h:mm:ss a";

    /** 空字符串 */
    public static final String BLANK = "";

    /** URL路径分隔符 */
    public static final String URL_PATH_SEPARATOR = "/";

    /** 开发环境标识 */
    public static final String DEV = "dev";
}
