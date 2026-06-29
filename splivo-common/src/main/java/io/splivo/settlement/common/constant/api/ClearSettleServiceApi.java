package io.splivo.settlement.common.constant.api;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * ClearSettle服务API接口路径常量
 *
 * @author Cyborg
 * @since 2025-01-20
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ClearSettleServiceApi {

    /**
     * 新增报表规则接口
     * <p>请求方式：POST</p>
     * <p>Content-Type：application/json</p>
     */
    public static final String ADD_REPORT_RULE = "/clearSettle/dataReportC/addReportRule";
} 