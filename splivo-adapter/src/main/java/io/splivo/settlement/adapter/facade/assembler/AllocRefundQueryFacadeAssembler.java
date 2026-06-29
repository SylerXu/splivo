package io.splivo.settlement.adapter.facade.assembler;

import java.util.List;

import io.splivo.settlement.adapter.request.PageQueryAllocRefundRequest;
import io.splivo.settlement.adapter.vo.PageQueryAllocRefundVo;
import io.splivo.settlement.adapter.vo.QuerySourceOrderAllocRefundVo;
import io.splivo.settlement.app.alloc.dto.PageQueryAllocRefundDto;
import io.splivo.settlement.app.alloc.dto.PageQueryAllocRefundQueryDto;
import io.splivo.settlement.app.alloc.dto.QuerySourceOrderAllocRefundDto;
import io.splivo.settlement.common.core.PageParam;
import io.splivo.settlement.common.core.PageResult;

/**
 * 分账退款查询组装器（Facade层）
 * <p>
 * 职责：负责Request→Query参数、DTO→VO的转换（防腐层职责）
 * </p>
 *
 * @author Cyborg
 * @since 2025/10/28
 */
public final class AllocRefundQueryFacadeAssembler {

    private AllocRefundQueryFacadeAssembler() {
        // 工具类，禁止实例化
    }

    /**
     * 将Request转换为应用层查询参数DTO
     *
     * @param request API层请求对象
     * @return 应用层查询参数DTO
     */
    public static PageQueryAllocRefundQueryDto toQueryDto(PageQueryAllocRefundRequest request) {
        // 构建分页参数
        PageParam pageParam = new PageParam();
        pageParam.setPageNo(request.getPageNo());
        pageParam.setPageSize(request.getPageSize());

        return PageQueryAllocRefundQueryDto.builder()
                .partnerCode(request.getPartnerCode())
                .allocPartnerCode(request.getAllocPartnerCode())
                .allocRefundCode(request.getAllocRefundCode())
                .allocRefundTimeStart(request.getAllocRefundTimeStart())
                .allocRefundTimeEnd(request.getAllocRefundTimeEnd())
                .pageParam(pageParam)
                .build();
    }

    /**
     * 将DTO列表转换为VO列表
     *
     * @param dtos DTO列表
     * @return VO列表
     */
    public static List<PageQueryAllocRefundVo> toVoList(List<PageQueryAllocRefundDto> dtos) {
        return PageQueryAllocRefundVo.fromList(dtos);
    }

    /**
     * 将分页结果DTO转换为分页结果VO
     *
     * @param dtoPageResult 分页查询分账退款DTO分页结果
     * @return 分页查询分账退款VO分页结果
     */
    public static PageResult<PageQueryAllocRefundVo> toPageResult(
            PageResult<PageQueryAllocRefundDto> dtoPageResult) {
        List<PageQueryAllocRefundVo> vos = toVoList(dtoPageResult.getRecords());
        return PageResult.of(
                vos,
                dtoPageResult.getTotal(),
                dtoPageResult.getPageNo(),
                dtoPageResult.getPageSize()
        );
    }

    /**
     * 将源订单分账退款DTO列表转换为VO列表
     *
     * @param dtos DTO列表
     * @return VO列表
     */
    public static List<QuerySourceOrderAllocRefundVo> toSourceOrderVoList(
            List<QuerySourceOrderAllocRefundDto> dtos) {
        return QuerySourceOrderAllocRefundVo.fromList(dtos);
    }
}
