package io.splivo.settlement.adapter.log;


import io.splivo.settlement.common.util.UUIDUtils;

/**
 * @author Cyborg
 * @since 2025/11/18 10:02
 */
public class TraceIdGenerator {

    /**
     * 生成并返回一个全局唯一的追踪ID
     *
     * @return String类型的UUID格式追踪ID
     */
    public static String getTraceId() {
        return UUIDUtils.createJdkUuid();
    }
}
