package io.splivo.settlement.app.rule.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import cn.hutool.core.collection.CollUtil;
import io.splivo.settlement.app.alloc.dto.PageQueryAllocRuleListDto;
import io.splivo.settlement.app.rule.assembler.AllocRuleQueryAppAssembler;
import io.splivo.settlement.app.rule.dto.QueryAllocPartnerDto;
import io.splivo.settlement.app.rule.dto.QueryAllocPartnerQueryDto;
import io.splivo.settlement.app.rule.dto.QueryAllocRuleGroupDto;
import io.splivo.settlement.app.rule.dto.QueryAllocRuleGroupQueryDto;
import io.splivo.settlement.app.rule.dto.QueryInitiatorAllocRuleDetailDto;
import io.splivo.settlement.app.rule.dto.QueryInitiatorAllocRuleDetailQueryDto;
import io.splivo.settlement.common.core.PageParam;
import io.splivo.settlement.common.core.PageResult;
import io.splivo.settlement.common.enums.DeleteFlagEnum;
import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.error.AllocRuleErrorCodeEnum;
import io.splivo.settlement.domain.rule.repository.AllocRuleQueryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

/**
 * 分账规则查询应用服务
 * <p>
 * 职责：处理分账规则的查询操作，协调领域层完成数据查询
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/24
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AllocRuleQueryApplicationService {

    private final AllocRuleQueryRepository allocRuleQueryRepository;

    /**
     * 分页查询分账规则列表
     *
     * @param bizType 业务类型（可选）
     * @param bizCode 业务编码（可选）
     * @param createPartnerCode 创建方编码（可选）
     * @param initiatorPartnerCode 支付发起方编码（可选）
     * @param pageNo 页码
     * @param pageSize 每页数量
     * @return 分页查询结果
     */
    public PageResult<PageQueryAllocRuleListDto> pageQueryAllocRuleList(
            Integer bizType,
            String bizCode,
            String createPartnerCode,
            String initiatorPartnerCode,
            Long pageNo,
            Long pageSize) {

        // 构建分页参数
        PageParam pageParam = new PageParam();
        pageParam.setPageNo(pageNo);
        pageParam.setPageSize(pageSize);

        // 调用领域Repository查询（返回领域层分页结果）
        var domainPageResult = allocRuleQueryRepository.pageQueryAllocRuleList(
                bizType,
                bizCode,
                createPartnerCode,
                initiatorPartnerCode,
                DeleteFlagEnum.NOT_DELETED.getCode(),
                pageParam
        );

        // 构建DTO
        var dtos = AllocRuleQueryAppAssembler.buildPageQueryAllocRuleListDto(domainPageResult.getRecords());

        // 构建应用层分页结果
        return PageResult.of(dtos, domainPageResult.getTotal(), pageParam);
    }

    /**
     * 查询分账方
     * <p>
     * 核心逻辑：
     * 1. 根据partnerCode查询所有分账规则
     * 2. 使用Assembler转换为DTO
     * 3. 按分账方编码去重
     * </p>
     *
     * @param queryDto 查询参数DTO
     * @return 分账方DTO列表
     */
    public List<QueryAllocPartnerDto> queryAllocPartner(QueryAllocPartnerQueryDto queryDto) {
        // 1. 调用领域Repository查询（返回领域层查询结果）
        var domainResults = allocRuleQueryRepository.findByPartnerCode(queryDto.getPartnerCode());

        // 2. 使用Assembler构建DTO
        var dtoList = AllocRuleQueryAppAssembler.buildQueryAllocPartnerDto(domainResults);

        // 3. 按分账方编码去重
        return distinctByAllocPartnerCode(dtoList);
    }

    /**
     * 查询支付发起方分账规则详情
     * <p>
     * 核心逻辑：
     * 1. 根据groupCode和initiatorPartnerCode查询所有分账规则
     * 2. 使用Assembler构建DTO
     * </p>
     *
     * @param queryDto 查询参数DTO
     * @return 分账规则详情DTO列表
     */
    public List<QueryInitiatorAllocRuleDetailDto> queryInitiatorAllocRuleDetail(
            QueryInitiatorAllocRuleDetailQueryDto queryDto) {
        // 1. 调用领域Repository查询（返回领域层查询结果）
        var domainResults = allocRuleQueryRepository.findByGroupCodeAndInitiatorPartnerCode(
                queryDto.getGroupCode(),
                queryDto.getInitiatorPartnerCode()
        );

        // 2. 使用Assembler构建DTO
        return AllocRuleQueryAppAssembler.buildQueryInitiatorAllocRuleDetailDto(domainResults);
    }

    /**
     * 查询分账规则组详情
     * <p>
     * 核心逻辑：
     * 1. 根据groupCode查询所有分账规则（扁平列表）
     * 2. 校验数据是否存在
     * 3. 使用Assembler构建四层嵌套结构
     * </p>
     *
     * @param queryDto 查询参数DTO
     * @return 分账规则组DTO（四层嵌套结构）
     */
    public QueryAllocRuleGroupDto queryAllocRuleGroup(QueryAllocRuleGroupQueryDto queryDto) {
        // 1. 调用Repository查询扁平列表
        var queryResults = allocRuleQueryRepository.findByGroupCode(queryDto.getGroupCode());

        // 2. 校验数据
        if (CollUtil.isEmpty(queryResults)) {
            throw new BizException(AllocRuleErrorCodeEnum.GROUP_CODE_RULE_NOT_FOUND);
        }

        // 3. 调用Assembler构建四层嵌套结构
        return AllocRuleQueryAppAssembler.buildQueryAllocRuleGroupDto(queryResults);
    }

    /**
     * 按分账方编码去重
     * <p>
     * 根据分账主体方编码进行去重，保留第一个出现的记录
     * </p>
     *
     * @param dtoList 分账方DTO列表
     * @return 去重后的分账方DTO列表
     */
    private List<QueryAllocPartnerDto> distinctByAllocPartnerCode(List<QueryAllocPartnerDto> dtoList) {
        Set<String> allocPartnerCodeSet = new HashSet<>();
        return dtoList.stream()
                .filter(dto -> allocPartnerCodeSet.add(dto.getAllocPartnerCode()))
                .toList();
    }
}
