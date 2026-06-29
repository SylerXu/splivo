package io.splivo.settlement.adapter.facade.assembler;

import io.splivo.settlement.adapter.request.QueryMPRecoverSiteRequest;
import io.splivo.settlement.adapter.vo.QueryMPRecoverSiteVo;
import io.splivo.settlement.app.rule.dto.QueryMPRecoverSiteDto;
import io.splivo.settlement.app.rule.query.QueryMPRecoverSiteQuery;

/**
 * 查询MP追缴站点门面组装器
 * <p>
 * 职责：负责Request→Query、DTO→VO的转换
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/28
 */
public final class QueryMPRecoverSiteFacadeAssembler {

    private QueryMPRecoverSiteFacadeAssembler() {
        // 工具类，禁止实例化
    }

    /**
     * 将Request转换为Query对象
     *
     * @param request 查询MP追缴站点请求
     * @return 查询MP追缴站点查询对象
     */
    public static QueryMPRecoverSiteQuery toQuery(QueryMPRecoverSiteRequest request) {
        return new QueryMPRecoverSiteQuery(
                request.entryCode(),
                request.createPartnerCode(),
                request.bizType(),
                request.bizCode()
        );
    }

    /**
     * 将DTO转换为VO
     *
     * @param dto DTO对象
     * @return VO对象，如果输入为null则返回null
     */
    public static QueryMPRecoverSiteVo toVo(QueryMPRecoverSiteDto dto) {
        if (dto == null) {
            return null;
        }

        return new QueryMPRecoverSiteVo(
                dto.getId(),
                dto.getEntryCode(),
                dto.getCreatePartnerCode(),
                dto.getBizType(),
                dto.getBizCode(),
                dto.getInitiatorPartnerCode(),
                dto.getInitiatorPartnerName(),
                dto.getRouteExt(),
                dto.getInputDate(),
                dto.getUpdateDate()
        );
    }
}
