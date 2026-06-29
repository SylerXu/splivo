package io.splivo.settlement.adapter.facade.assembler;

import java.util.List;

import io.splivo.settlement.adapter.request.PageQueryAllocOrderRequestV2;
import io.splivo.settlement.adapter.vo.PageQueryAllocOrderVo;
import io.splivo.settlement.app.alloc.dto.PageQueryAllocOrderDto;
import io.splivo.settlement.app.alloc.dto.PageQueryAllocOrderQueryDto;
import io.splivo.settlement.common.core.PageParam;
import io.splivo.settlement.common.core.PageResult;

/**
 * 分账订单查询组装器（Facade层）
 * <p>
 * 职责：负责Request→Query参数、DTO→VO的转换（防腐层职责）
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
public final class AllocOrderQueryFacadeAssembler {

    private AllocOrderQueryFacadeAssembler() {
        // 工具类，禁止实例化
    }

    /**
     * 将Request转换为应用层查询参数DTO
     *
     * @param request API层请求对象
     * @return 应用层查询参数DTO
     */
    public static PageQueryAllocOrderQueryDto toQueryDto(PageQueryAllocOrderRequestV2 request) {
        // 构建分页参数
        PageParam pageParam = new PageParam();
        pageParam.setPageNo(request.getPageNo());
        pageParam.setPageSize(request.getPageSize());

        return PageQueryAllocOrderQueryDto.builder()
                .partnerCode(request.getPartnerCode())
                .allocPartnerCode(request.getAllocPartnerCode())
                .allocOrderCode(request.getAllocOrderCode())
                .status(request.getStatus())
                .allocTimeStart(request.getAllocTimeStart())
                .allocTimeEnd(request.getAllocTimeEnd())
                .isSum(request.getIsSum())
                .pageParam(pageParam)
                .build();
    }

    /**
     * 将DTO转换为VO
     *
     * @param dto 分页查询分账订单DTO
     * @return 分页查询分账订单VO
     */
    public static PageQueryAllocOrderVo toVo(PageQueryAllocOrderDto dto) {
        return PageQueryAllocOrderVo.from(dto);
    }

    /**
     * 将DTO列表转换为VO列表
     *
     * @param dtos 分页查询分账订单DTO列表
     * @return 分页查询分账订单VO列表
     */
    public static List<PageQueryAllocOrderVo> toVoList(List<PageQueryAllocOrderDto> dtos) {
        return PageQueryAllocOrderVo.fromList(dtos);
    }

    /**
     * 将分页结果DTO转换为分页结果VO
     *
     * @param dtoPageResult 分页查询分账订单DTO分页结果
     * @return 分页查询分账订单VO分页结果
     */
    public static PageResult<PageQueryAllocOrderVo> toPageResult(
            PageResult<PageQueryAllocOrderDto> dtoPageResult) {
        List<PageQueryAllocOrderVo> vos = toVoList(dtoPageResult.getRecords());
        PageResult<PageQueryAllocOrderVo> pageResult = PageResult.of(
                vos,
                dtoPageResult.getTotal(),
                dtoPageResult.getPageNo(),
                dtoPageResult.getPageSize()
        );
        // 设置聚合信息
        pageResult.setCount(dtoPageResult.getCount());
        pageResult.setTotalAmount(dtoPageResult.getTotalAmount());
        return pageResult;
    }
}
