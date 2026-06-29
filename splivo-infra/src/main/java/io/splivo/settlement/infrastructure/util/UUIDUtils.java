package io.splivo.settlement.infrastructure.util;

import java.util.UUID;

import com.github.yitter.idgen.YitIdHelper;
import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.error.CommonErrorCodeEnum;
import io.splivo.settlement.common.util.HttpClientUtils;
import io.splivo.settlement.common.util.JacksonUtils;
import io.splivo.settlement.infrastructure.api.MicroServiceDomainProperties;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class UUIDUtils {

    private UUIDUtils() {
        throw new BizException(CommonErrorCodeEnum.UTILITY_CLASS_CANNOT_BE_INSTANTIATED);
    }

    /**
     * 生成一个随机的UUID，并去除其中的连字符。
     *
     * @return 去除连字符的随机UUID字符串。
     */
    public static String createSnowFlakeId() {
        try {
            return String.valueOf(YitIdHelper.nextId());
        }
        catch (Exception e) {
            return UUID.randomUUID().toString().replace("-", "");
        }
    }

    /**
     * 生成JDK UUID（去除连字符）
     * <p>
     * 使用 Java 标准库的 UUID.randomUUID() 生成随机UUID，
     * 并去除其中的连字符，返回32位十六进制字符串。
     * </p>
     *
     * @return 去除连字符的JDK UUID字符串（32位十六进制）
     */
    public static String createJdkUuid() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    /**
     * 基于外部时间戳服务生成UUID。
     * 如果服务调用失败，则使用本地生成的UUID作为备用方案。
     *
     * @return UUID字符串，来自外部服务或本地生成。
     */
    public static String createByTimestamp() {
        try {
            // 调用外部UUID服务
            String response = HttpClientUtils.get(MicroServiceDomainProperties.UUID).getBody();
            // 解析服务响应，转换为TimeUUID对象
            TimeUUID timeUUID = JacksonUtils.toBean(response, TimeUUID.class);

            // 如果服务返回成功，则使用服务提供的UUID
            if (timeUUID.isSuccess()) {
                return timeUUID.getValue();
            }
            else {
                // 如果服务失败，则返回本地生成的UUID，防止业务中断
                return createSnowFlakeId();
            }
        }
        catch (Exception e) {
            // 如果发生异常，使用本地生成的UUID作为备用
            return createSnowFlakeId();
        }
    }

    /**
     * 内部类，用于表示外部UUID服务的响应结构。
     * 包含成功标识和UUID值。
     */
    private static class TimeUUID {

        private boolean suc;

        private String val;

        /**
         * 检查服务调用是否成功。
         *
         * @return 如果成功返回true，否则返回false。
         */
        public boolean isSuccess() {
            return suc;
        }

        /**
         * 获取服务返回的UUID值。
         *
         * @return UUID字符串。
         */
        public String getValue() {
            return val;
        }
    }
}