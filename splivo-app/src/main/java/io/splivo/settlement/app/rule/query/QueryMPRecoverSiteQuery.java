package io.splivo.settlement.app.rule.query;

import lombok.Getter;

/**
 * 查询MP追缴站点查询对象（Application层输入）
 * <p>
 * 从Request转换而来，不包含框架注解，用于Application层业务处理
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/28
 */
@Getter
public final class QueryMPRecoverSiteQuery {

    /**
     * 用户触达入口编码
     */
    private final String entryCode;

    /**
     * 规则归属方/平台方编码
     */
    private final String createPartnerCode;

    /**
     * 业务类型
     */
    private final Integer bizType;

    /**
     * 业务子编码
     */
    private final String bizCode;

    public QueryMPRecoverSiteQuery(String entryCode, String createPartnerCode, Integer bizType, String bizCode) {
        this.entryCode = entryCode;
        this.createPartnerCode = createPartnerCode;
        this.bizType = bizType;
        this.bizCode = bizCode;
    }
}
