package io.splivo.settlement.adapter.facade.assembler;

import java.util.List;

import io.splivo.settlement.adapter.request.GroupCodeQueryRequest;
import io.splivo.settlement.adapter.request.QueryAllocPartnerRequest;
import io.splivo.settlement.adapter.request.QueryInitiatorAllocRuleDetailRequest;
import io.splivo.settlement.adapter.vo.PageQueryAllocRuleListVo;
import io.splivo.settlement.adapter.vo.QueryAllocPartnerVo;
import io.splivo.settlement.adapter.vo.QueryAllocRuleGroupVo;
import io.splivo.settlement.adapter.vo.QueryInitiatorAllocRuleDetailVo;
import io.splivo.settlement.app.alloc.dto.PageQueryAllocRuleListDto;
import io.splivo.settlement.app.rule.dto.QueryAllocPartnerDto;
import io.splivo.settlement.app.rule.dto.QueryAllocPartnerQueryDto;
import io.splivo.settlement.app.rule.dto.QueryAllocRuleGroupDto;
import io.splivo.settlement.app.rule.dto.QueryAllocRuleGroupQueryDto;
import io.splivo.settlement.app.rule.dto.QueryInitiatorAllocRuleDetailDto;
import io.splivo.settlement.app.rule.dto.QueryInitiatorAllocRuleDetailQueryDto;
import io.splivo.settlement.common.core.PageResult;

/**
 * 分账规则查询组装器（Facade层）
 * <p>
 * 职责：负责Request→Query参数、DTO→VO的转换（防腐层职责）
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/24
 */
public final class AllocRuleQueryFacadeAssembler {

    private AllocRuleQueryFacadeAssembler() {
        // 工具类，禁止实例化
    }

    /**
     * 构建分页查询分账规则列表VO
     *
     * @param dto 分页查询分账规则列表DTO
     * @return 分页查询分账规则列表VO
     */
    public static PageQueryAllocRuleListVo buildPageQueryAllocRuleListVo(PageQueryAllocRuleListDto dto) {
        return new PageQueryAllocRuleListVo(
                dto.getBizTypeName(),
                dto.getInitiatorPartnerName(),
                dto.getSourcePartnerCount(),
                dto.getInputDate(),
                dto.getUpdateDate(),
                dto.getGroupCode(),
                dto.getInitiatorPartnerCode(),
                dto.getEnableFlag()
        );
    }

    /**
     * 构建分页查询分账规则列表VO列表
     *
     * @param dtos 分页查询分账规则列表DTO列表
     * @return 分页查询分账规则列表VO列表
     */
    public static List<PageQueryAllocRuleListVo> buildPageQueryAllocRuleListVo(List<PageQueryAllocRuleListDto> dtos) {
        return dtos.stream()
                .map(AllocRuleQueryFacadeAssembler::buildPageQueryAllocRuleListVo)
                .toList();
    }

    /**
     * 构建分页查询分账规则列表分页结果VO
     *
     * @param dtoPageResult 分页查询分账规则列表DTO分页结果
     * @return 分页查询分账规则列表VO分页结果
     */
    public static PageResult<PageQueryAllocRuleListVo> buildPageQueryAllocRuleListPageResult(
            PageResult<PageQueryAllocRuleListDto> dtoPageResult) {
        List<PageQueryAllocRuleListVo> vos = buildPageQueryAllocRuleListVo(dtoPageResult.getRecords());
        return PageResult.of(
                vos,
                dtoPageResult.getTotal(),
                dtoPageResult.getPageNo(),
                dtoPageResult.getPageSize()
        );
    }

    /**
     * 构建查询分账方查询参数DTO
     *
     * @param request 查询分账方请求
     * @return 应用层查询参数DTO
     */
    public static QueryAllocPartnerQueryDto buildQueryAllocPartnerQueryDto(QueryAllocPartnerRequest request) {
        return QueryAllocPartnerQueryDto.builder()
                .partnerCode(request.getPartnerCode())
                .build();
    }

    /**
     * 构建查询分账方VO
     *
     * @param dto 查询分账方DTO
     * @return 查询分账方VO
     */
    public static QueryAllocPartnerVo buildQueryAllocPartnerVo(QueryAllocPartnerDto dto) {
        return QueryAllocPartnerVo.builder()
                .id(dto.getId())
                .inputDate(dto.getInputDate())
                .updateDate(dto.getUpdateDate())
                .ruleCode(dto.getRuleCode())
                .bizType(dto.getBizType())
                .bizName(dto.getBizName())
                .allocType(dto.getAllocType())
                .groupCode(dto.getGroupCode())
                .initiatorPartnerCode(dto.getInitiatorPartnerCode())
                .initiatorPartnerName(dto.getInitiatorPartnerName())
                .createPartnerCode(dto.getCreatePartnerCode())
                .createPartnerName(dto.getCreatePartnerName())
                .sourcePartnerCode(dto.getSourcePartnerCode())
                .sourcePartnerName(dto.getSourcePartnerName())
                .allocPartnerCode(dto.getAllocPartnerCode())
                .allocPartnerName(dto.getAllocPartnerName())
                .bizCode(dto.getBizCode())
                .enableFlag(dto.getEnableFlag())
                .deleteFlag(dto.getDeleteFlag())
                .build();
    }

    /**
     * 构建查询分账方VO列表
     *
     * @param dtos 查询分账方DTO列表
     * @return 查询分账方VO列表
     */
    public static List<QueryAllocPartnerVo> buildQueryAllocPartnerVo(List<QueryAllocPartnerDto> dtos) {
        return dtos.stream()
                .map(AllocRuleQueryFacadeAssembler::buildQueryAllocPartnerVo)
                .toList();
    }

    /**
     * 构建查询支付发起方分账规则详情查询参数DTO
     *
     * @param request 查询支付发起方分账规则详情请求
     * @return 应用层查询参数DTO
     */
    public static QueryInitiatorAllocRuleDetailQueryDto buildQueryInitiatorAllocRuleDetailQueryDto(
            QueryInitiatorAllocRuleDetailRequest request) {
        return QueryInitiatorAllocRuleDetailQueryDto.builder()
                .groupCode(request.getGroupCode())
                .initiatorPartnerCode(request.getInitiatorPartnerCode())
                .build();
    }

    /**
     * 构建查询支付发起方分账规则详情VO
     *
     * @param dto 查询支付发起方分账规则详情DTO
     * @return 查询支付发起方分账规则详情VO
     */
    public static QueryInitiatorAllocRuleDetailVo buildQueryInitiatorAllocRuleDetailVo(
            QueryInitiatorAllocRuleDetailDto dto) {
        return QueryInitiatorAllocRuleDetailVo.builder()
                .id(dto.getId())
                .inputDate(dto.getInputDate())
                .updateDate(dto.getUpdateDate())
                .ruleCode(dto.getRuleCode())
                .bizType(dto.getBizType())
                .bizName(dto.getBizName())
                .allocType(dto.getAllocType())
                .groupCode(dto.getGroupCode())
                .initiatorPartnerCode(dto.getInitiatorPartnerCode())
                .initiatorPartnerName(dto.getInitiatorPartnerName())
                .createPartnerCode(dto.getCreatePartnerCode())
                .createPartnerName(dto.getCreatePartnerName())
                .sourcePartnerCode(dto.getSourcePartnerCode())
                .sourcePartnerName(dto.getSourcePartnerName())
                .allocPartnerCode(dto.getAllocPartnerCode())
                .allocPartnerName(dto.getAllocPartnerName())
                .bizCode(dto.getBizCode())
                .ruleConfig(dto.getRuleConfig())
                .enableFlag(dto.getEnableFlag())
                .deleteFlag(dto.getDeleteFlag())
                .build();
    }

    /**
     * 构建查询支付发起方分账规则详情VO列表
     *
     * @param dtos 查询支付发起方分账规则详情DTO列表
     * @return 查询支付发起方分账规则详情VO列表
     */
    public static List<QueryInitiatorAllocRuleDetailVo> buildQueryInitiatorAllocRuleDetailVo(
            List<QueryInitiatorAllocRuleDetailDto> dtos) {
        return dtos.stream()
                .map(AllocRuleQueryFacadeAssembler::buildQueryInitiatorAllocRuleDetailVo)
                .toList();
    }

    /**
     * 构建查询分账规则组查询参数DTO
     *
     * @param request 根据分组编码查询请求
     * @return 应用层查询参数DTO
     */
    public static QueryAllocRuleGroupQueryDto buildQueryAllocRuleGroupQueryDto(GroupCodeQueryRequest request) {
        return QueryAllocRuleGroupQueryDto.builder()
                .groupCode(request.getGroupCode())
                .build();
    }

    /**
     * 构建查询分账规则组VO（递归转换四层嵌套结构）
     *
     * @param dto 查询分账规则组DTO
     * @return 查询分账规则组VO
     */
    public static QueryAllocRuleGroupVo buildQueryAllocRuleGroupVo(QueryAllocRuleGroupDto dto) {
        return new QueryAllocRuleGroupVo(
                dto.getBizType(),
                dto.getBizTypeName(),
                dto.getBizName(),
                dto.getBizCode(),
                dto.getGroupCode(),
                dto.getCreatePartnerCode(),
                dto.getCreatePartnerName(),
                buildInitiatorPartnerList(dto.getInitiatorPartnerList())
        );
    }

    /**
     * 构建支付发起方VO列表（第1层）
     */
    private static List<QueryAllocRuleGroupVo.InitiatorPartner> buildInitiatorPartnerList(
            List<QueryAllocRuleGroupDto.InitiatorPartnerDto> dtoList) {
        return dtoList.stream()
                .map(dto -> new QueryAllocRuleGroupVo.InitiatorPartner(
                        dto.getInitiatorPartnerCode(),
                        dto.getInitiatorPartnerName(),
                        buildSourcePartnerList(dto.getSourcePartnerList())
                ))
                .toList();
    }

    /**
     * 构建订单来源方VO列表（第2层）
     */
    private static List<QueryAllocRuleGroupVo.SourcePartner> buildSourcePartnerList(
            List<QueryAllocRuleGroupDto.SourcePartnerDto> dtoList) {
        return dtoList.stream()
                .map(dto -> new QueryAllocRuleGroupVo.SourcePartner(
                        dto.getSourcePartnerCode(),
                        dto.getSourcePartnerName(),
                        buildAllocPartnerList(dto.getAllocPartnerList())
                ))
                .toList();
    }

    /**
     * 构建分账方VO列表（第3层）
     */
    private static List<QueryAllocRuleGroupVo.AllocPartner> buildAllocPartnerList(
            List<QueryAllocRuleGroupDto.AllocPartnerDto> dtoList) {
        return dtoList.stream()
                .map(dto -> new QueryAllocRuleGroupVo.AllocPartner(
                        dto.getAllocPartnerCode(),
                        dto.getAllocPartnerName(),
                        dto.getAllocType(),
                        dto.getAllocTypeName(),
                        buildAllocRuleItemList(dto.getAllocRuleItemList())
                ))
                .toList();
    }

    /**
     * 构建分账规则项VO列表（第4层）
     */
    private static List<QueryAllocRuleGroupVo.AllocRuleItem> buildAllocRuleItemList(
            List<QueryAllocRuleGroupDto.AllocRuleItemDto> dtoList) {
        return dtoList.stream()
                .map(dto -> new QueryAllocRuleGroupVo.AllocRuleItem(
                        dto.getRuleCode(),
                        dto.getAcquiredPartnerCode(),
                        dto.getAcquiredPartnerName(),
                        dto.getAcquiredMerchantCode(),
                        dto.getAcquiredMerchantName(),
                        dto.getAcquiredChannelOrg(),
                        dto.getAllocRatio()
                ))
                .toList();
    }
}
