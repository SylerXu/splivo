package io.splivo.settlement.adapter.facade;

import io.splivo.settlement.adapter.request.QueryMPRecoverSiteRequest;
import io.splivo.settlement.adapter.vo.QueryMPRecoverSiteVo;

/**
 * 分账入口路由查询门面接口
 * <p>
 * 协调Service完成分账入口路由相关的查询业务流程
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/28
 */
public interface AllocEntryRouteQueryFacade {

    /**
     * 查询MP追缴站点
     * <p>
     * 根据用户触达入口编码、规则归属方编码、业务类型和业务编码查询MP追缴站点信息
     * </p>
     *
     * @param request 查询MP追缴站点请求
     * @return MP追缴站点信息
     */
    QueryMPRecoverSiteVo queryMPRecoverSite(QueryMPRecoverSiteRequest request);
}
