package io.splivo.settlement.app.rule.assembler;

import io.splivo.settlement.app.rule.dto.QueryMPRecoverSiteDto;
import io.splivo.settlement.domain.alloc.value.AllocEntryRouteResult;

/**
 * 查询MP追缴站点应用层组装器
 * <p>
 * 职责：负责Result→DTO的转换
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/28
 */
public final class QueryMPRecoverSiteAppAssembler {

    private QueryMPRecoverSiteAppAssembler() {
        // 工具类，禁止实例化
    }

    /**
     * 将AllocEntryRouteResult转换为DTO（领域层到应用层）
     *
     * @param result 分账入口路由结果
     * @return DTO对象，如果输入为null则返回null
     */
    public static QueryMPRecoverSiteDto toDto(AllocEntryRouteResult result) {
        if (result == null) {
            return null;
        }

        return QueryMPRecoverSiteDto.builder()
                .id(result.getId())
                .entryCode(result.getEntryCode())
                .createPartnerCode(result.getCreatePartnerCode())
                .bizType(result.getBizType())
                .bizCode(result.getBizCode())
                .initiatorPartnerCode(result.getInitiatorPartnerCode())
                .initiatorPartnerName(result.getInitiatorPartnerName())
                .routeExt(result.getRouteExt())
                .inputDate(result.getInputDate())
                .updateDate(result.getUpdateDate())
                .build();
    }
}
