package io.splivo.settlement.adapter.facade.assembler;

import java.util.List;

import io.splivo.settlement.adapter.request.PageQueryAllocOrderItemBySourceOrderCodeRequestV2;
import io.splivo.settlement.adapter.request.PageQueryAllocOrderItemRequestV2;
import io.splivo.settlement.adapter.request.QueryAllocOrderItemByAllocOrderCodeRequest;
import io.splivo.settlement.adapter.vo.AllocOrderItemQueryVo;
import io.splivo.settlement.adapter.vo.PageQueryAllocOrderItemBySourceOrderCodeVo;
import io.splivo.settlement.adapter.vo.PageQueryAllocOrderItemVo;
import io.splivo.settlement.app.alloc.dto.AllocOrderItemQueryDto;
import io.splivo.settlement.app.alloc.dto.AllocPartnerMerchantDto;
import io.splivo.settlement.app.alloc.dto.AllocRuleConfigDto;
import io.splivo.settlement.app.alloc.dto.PageQueryAllocOrderItemDto;
import io.splivo.settlement.app.alloc.dto.PageQueryAllocOrderItemQueryDto;
import io.splivo.settlement.app.alloc.dto.QueryAllocOrderItemByAllocOrderCodeQueryDto;
import io.splivo.settlement.app.alloc.dto.QueryBySourceOrderCodesV2QueryDto;
import io.splivo.settlement.app.alloc.dto.QueryBySourceOrderCodesV2WithRuleDto;
import io.splivo.settlement.common.core.PageParam;
import io.splivo.settlement.common.core.PageResult;

/**
 * 分账订单明细查询组装器（Facade层）
 * <p>
 * 职责：负责Request→Query参数、DTO→VO的转换（防腐层职责）
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
public final class AllocOrderItemQueryFacadeAssembler {

    private AllocOrderItemQueryFacadeAssembler() {
        // 工具类，禁止实例化
    }

    /**
     * 将Request转换为应用层查询参数DTO（分页查询）
     *
     * @param request API层请求对象
     * @return 应用层查询参数DTO
     */
    public static PageQueryAllocOrderItemQueryDto buildPageQueryAllocOrderItemQueryDtoFromRequest(PageQueryAllocOrderItemRequestV2 request) {
        // 构建分页参数
        PageParam pageParam = new PageParam();
        pageParam.setPageNo(request.getPageNo());
        pageParam.setPageSize(request.getPageSize());

        return PageQueryAllocOrderItemQueryDto.builder()
                .partnerCode(request.getPartnerCode())
                .allocPartnerCode(request.getAllocPartnerCode())
                .allocOrderItemCode(request.getAllocOrderItemCode())
                .status(request.getStatus())
                .sourcePartnerCode(request.getSourcePartnerCode())
                .allocTimeStart(request.getAllocTimeStart())
                .allocTimeEnd(request.getAllocTimeEnd())
                .isSum(request.getIsSum())
                .pageParam(pageParam)
                .build();
    }

    /**
     * 将Request转换为应用层查询参数DTO（按订单号查询）
     *
     * @param request API层请求对象
     * @return 应用层查询参数DTO
     */
    public static QueryAllocOrderItemByAllocOrderCodeQueryDto buildQueryAllocOrderItemByAllocOrderCodeQueryDtoFromRequest(QueryAllocOrderItemByAllocOrderCodeRequest request) {
        return QueryAllocOrderItemByAllocOrderCodeQueryDto.builder()
                .allocOrderCode(request.getAllocOrderCode())
                .build();
    }

    /**
     * 将DTO转换为VO（分页查询）
     *
     * @param dto 分页查询分账订单明细DTO
     * @return 分页查询分账订单明细VO
     */
    public static PageQueryAllocOrderItemVo toVo(PageQueryAllocOrderItemDto dto) {
        return PageQueryAllocOrderItemVo.from(dto);
    }

    /**
     * 构建分页查询分账订单明细VO列表
     *
     * @param dtos 分页查询分账订单明细DTO列表
     * @return 分页查询分账订单明细VO列表
     */
    public static List<PageQueryAllocOrderItemVo> buildPageQueryAllocOrderItemVoList(List<PageQueryAllocOrderItemDto> dtos) {
        return PageQueryAllocOrderItemVo.fromList(dtos);
    }

    /**
     * 构建分账订单明细查询VO（按订单号查询）
     *
     * @param dto 分账订单明细查询DTO
     * @return 分账订单明细查询VO
     */
    public static AllocOrderItemQueryVo buildAllocOrderItemQueryVo(AllocOrderItemQueryDto dto) {
        return AllocOrderItemQueryVo.from(dto);
    }

    /**
     * 构建分账订单明细查询VO列表（按订单号查询）
     *
     * @param dtos 分账订单明细查询DTO列表
     * @return 分账订单明细查询VO列表
     */
    public static List<AllocOrderItemQueryVo> buildAllocOrderItemQueryVoList(List<AllocOrderItemQueryDto> dtos) {
        return AllocOrderItemQueryVo.fromList(dtos);
    }

    /**
     * 将分页结果DTO转换为分页结果VO
     *
     * @param dtoPageResult 分页查询分账订单明细DTO分页结果
     * @return 分页查询分账订单明细VO分页结果
     */
    public static PageResult<PageQueryAllocOrderItemVo> toPageResult(
            PageResult<PageQueryAllocOrderItemDto> dtoPageResult) {
        List<PageQueryAllocOrderItemVo> vos = buildPageQueryAllocOrderItemVoList(dtoPageResult.getRecords());
        PageResult<PageQueryAllocOrderItemVo> pageResult = PageResult.of(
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

    /**
     * 构建根据源订单编码列表查询分账明细查询参数DTO
     *
     * @param request API层请求对象
     * @return 应用层查询参数DTO
     */
    public static QueryBySourceOrderCodesV2QueryDto buildQueryBySourceOrderCodesV2QueryDto(
            PageQueryAllocOrderItemBySourceOrderCodeRequestV2 request) {
        // 构建分页参数
        PageParam pageParam = new PageParam();
        pageParam.setPageNo(request.getPageNo());
        pageParam.setPageSize(request.getPageSize());

        return QueryBySourceOrderCodesV2QueryDto.builder()
                .partnerCode(request.getPartnerCode())
                .sourceOrderCodeList(request.getSourceOrderCodeList())
                .status(request.getStatus())
                .pageParam(pageParam)
                .build();
    }

    /**
     * 构建根据源订单编码列表查询分账明细及规则VO
     *
     * @param dto 应用层DTO
     * @return API层VO
     */
    public static PageQueryAllocOrderItemBySourceOrderCodeVo buildPageQueryAllocOrderItemBySourceOrderCodeVo(
            QueryBySourceOrderCodesV2WithRuleDto dto) {
        return PageQueryAllocOrderItemBySourceOrderCodeVo.builder()
                .allocDateTime(dto.getAllocDateTime())
                .sourceOrderCode(dto.getSourceOrderCode())
                .allocPartnerCode(dto.getAllocPartnerCode())
                .allocPartnerName(dto.getAllocPartnerName())
                .allocAmount(dto.getAllocAmount())
                .allocRuleConfig(buildAllocRuleConfigVo(dto.getAllocRuleConfig()))
                .build();
    }

    /**
     * 构建根据源订单编码列表查询分账明细及规则VO列表
     *
     * @param dtos 应用层DTO列表
     * @return API层VO列表
     */
    public static List<PageQueryAllocOrderItemBySourceOrderCodeVo> buildPageQueryAllocOrderItemBySourceOrderCodeVo(
            List<QueryBySourceOrderCodesV2WithRuleDto> dtos) {
        return dtos.stream()
                .map(AllocOrderItemQueryFacadeAssembler::buildPageQueryAllocOrderItemBySourceOrderCodeVo)
                .toList();
    }

    /**
     * 构建分页结果VO（根据源订单编码列表查询）
     *
     * @param dtoPageResult 应用层分页结果DTO
     * @return API层分页结果VO
     */
    public static PageResult<PageQueryAllocOrderItemBySourceOrderCodeVo> buildPageQueryAllocOrderItemBySourceOrderCodePageResult(
            PageResult<QueryBySourceOrderCodesV2WithRuleDto> dtoPageResult) {
        List<PageQueryAllocOrderItemBySourceOrderCodeVo> vos = buildPageQueryAllocOrderItemBySourceOrderCodeVo(dtoPageResult.getRecords());
        return PageResult.of(
                vos,
                dtoPageResult.getTotal(),
                dtoPageResult.getPageNo(),
                dtoPageResult.getPageSize()
        );
    }

    /**
     * 构建分账规则配置VO
     *
     * @param dto 应用层规则配置DTO
     * @return API层规则配置VO
     */
    private static PageQueryAllocOrderItemBySourceOrderCodeVo.AllocRuleConfigVo buildAllocRuleConfigVo(
            AllocRuleConfigDto dto) {
        if (dto == null) {
            return null;
        }
        return PageQueryAllocOrderItemBySourceOrderCodeVo.AllocRuleConfigVo.builder()
                .sourcePartnerCode(dto.getSourcePartnerCode())
                .allocPartnerMerchantList(buildAllocPartnerMerchantVo(dto.getAllocPartnerMerchantList()))
                .build();
    }

    /**
     * 构建分账商户信息VO列表
     *
     * @param dtos 应用层分账商户信息DTO列表
     * @return API层分账商户信息VO列表
     */
    private static List<PageQueryAllocOrderItemBySourceOrderCodeVo.AllocPartnerMerchantVo> buildAllocPartnerMerchantVo(
            List<AllocPartnerMerchantDto> dtos) {
        if (dtos == null) {
            return List.of();
        }
        return dtos.stream()
                .map(dto -> PageQueryAllocOrderItemBySourceOrderCodeVo.AllocPartnerMerchantVo.builder()
                        .allocRatio(dto.getAllocRatio())
                        .allocPartnerCode(dto.getAllocPartnerCode())
                        .allocPartnerName(dto.getAllocPartnerName())
                        .build())
                .toList();
    }
}
