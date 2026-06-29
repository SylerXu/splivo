package io.splivo.settlement.app.alloc.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import io.splivo.settlement.app.alloc.assembler.AllocOrderItemQueryAppAssembler;
import io.splivo.settlement.app.alloc.dto.AllocOrderItemQueryDto;
import io.splivo.settlement.app.alloc.dto.PageQueryAllocOrderItemDto;
import io.splivo.settlement.app.alloc.dto.PageQueryAllocOrderItemQueryDto;
import io.splivo.settlement.app.alloc.dto.QueryAllocOrderItemByAllocOrderCodeQueryDto;
import io.splivo.settlement.app.alloc.dto.QueryBySourceOrderCodesV2Dto;
import io.splivo.settlement.app.alloc.dto.QueryBySourceOrderCodesV2QueryDto;
import io.splivo.settlement.app.alloc.dto.QueryBySourceOrderCodesV2WithRuleDto;
import io.splivo.settlement.common.core.PageResult;
import io.splivo.settlement.domain.alloc.repository.AllocOrderItemQueryRepository;
import io.splivo.settlement.domain.alloc.value.AllocRule;
import io.splivo.settlement.domain.rule.repository.AllocRuleQueryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import org.springframework.stereotype.Service;

/**
 * 分账订单明细查询应用服务
 * <p>
 * 职责：处理分账订单明细的查询操作，协调领域层完成数据查询
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AllocOrderItemQueryApplicationService {

    private final AllocOrderItemQueryRepository allocOrderItemQueryRepository;

    private final AllocRuleQueryRepository allocRuleQueryRepository;

    /**
     * 分页查询分账订单明细V2
     * <p>
     * 双维度查询策略：partner_code = ? OR alloc_partner_code = ?
     * </p>
     *
     * @param queryDto 查询参数DTO
     * @return 分页查询结果
     */
    public PageResult<PageQueryAllocOrderItemDto> pageQueryAllocOrderItemV2(PageQueryAllocOrderItemQueryDto queryDto) {
        // 调用领域Repository查询（返回领域层分页结果）
        var domainPageResult = allocOrderItemQueryRepository.pageQueryAllocOrderItemV2(
                queryDto.getPartnerCode(),
                queryDto.getAllocPartnerCode(),
                queryDto.getAllocOrderItemCode(),
                queryDto.getStatus(),
                queryDto.getSourcePartnerCode(),
                queryDto.getAllocTimeStart(),
                queryDto.getAllocTimeEnd(),
                queryDto.getPageParam()
        );

        // 转换为DTO（PageQueryAllocOrderItemQueryResult -> PageQueryAllocOrderItemDto）
        var dtos = AllocOrderItemQueryAppAssembler.toPageDtoList(domainPageResult.getRecords());

        // 构建应用层分页结果
        PageResult<PageQueryAllocOrderItemDto> pageResult = PageResult.of(
                dtos,
                domainPageResult.getTotal(),
                queryDto.getPageParam()
        );

        // 如果需要聚合查询，查询聚合信息
        if (Boolean.TRUE.equals(queryDto.getIsSum())) {
            var aggregateResult = allocOrderItemQueryRepository.selectAggregateAllocOrderItemV2(
                    queryDto.getPartnerCode(),
                    queryDto.getAllocPartnerCode(),
                    queryDto.getAllocOrderItemCode(),
                    queryDto.getStatus(),
                    queryDto.getSourcePartnerCode(),
                    queryDto.getAllocTimeStart(),
                    queryDto.getAllocTimeEnd()
            );
            pageResult.setCount(aggregateResult.getCount());
            pageResult.setTotalAmount(aggregateResult.getTotalAmount());
        }

        return pageResult;
    }

    /**
     * 按分账订单号查询明细
     * <p>
     * 根据分账订单编码查询该订单下的所有分账明细信息
     * </p>
     *
     * @param queryDto 查询参数DTO
     * @return 分账明细列表
     */
    public List<AllocOrderItemQueryDto> queryByAllocOrderCode(QueryAllocOrderItemByAllocOrderCodeQueryDto queryDto) {
        // 调用领域Repository查询
        var domainItems = allocOrderItemQueryRepository.queryByAllocOrderCode(queryDto.getAllocOrderCode());

        // 转换为DTO（AllocOrderItem -> AllocOrderItemQueryDto）
        return AllocOrderItemQueryAppAssembler.toItemDtoList(domainItems);
    }

    /**
     * 根据源订单编码列表分页查询分账明细及规则V2
     * <p>
     * 核心逻辑：
     * 1. 根据partnerCode和sourceOrderCodeList查询分账订单明细
     * 2. 如果没有数据，直接返回空结果
     * 3. 收集所有的ruleCode（去重）
     * 4. 批量查询AllocRule
     * 5. 解析ruleConfig JSON，构建AllocRuleConfig
     * 6. 组装成DTO返回
     * </p>
     *
     * @param queryDto 查询参数DTO
     * @return 分页查询结果（包含分账规则配置）
     */
    public PageResult<QueryBySourceOrderCodesV2WithRuleDto> queryBySourceOrderCodesV2(
            QueryBySourceOrderCodesV2QueryDto queryDto) {
        // 1. 调用领域Repository查询分账订单明细
        var domainPageResult = allocOrderItemQueryRepository.pageQueryBySourceOrderCodesV2(
                queryDto.getPartnerCode(),
                queryDto.getSourceOrderCodeList(),
                queryDto.getStatus(),
                queryDto.getPageParam()
        );

        // 2. 如果没有数据，直接返回空结果
        if (CollectionUtils.isEmpty(domainPageResult.getRecords())) {
            return PageResult.empty(queryDto.getPageParam());
        }

        // 3. 转换为DTO
        var dtos = AllocOrderItemQueryAppAssembler.buildQueryBySourceOrderCodesV2Dto(domainPageResult.getRecords());

        // 4. 收集所有的ruleCode（去重）
        List<String> ruleCodes = dtos.stream()
                .map(QueryBySourceOrderCodesV2Dto::getAllocRuleCode)
                .filter(StringUtils::isNotBlank)
                .distinct()
                .toList();

        // 5. 批量查询AllocRule
        Map<String, AllocRule> ruleMap = allocRuleQueryRepository.findByRuleCodes(ruleCodes).stream()
                .collect(Collectors.toMap(AllocRule::getRuleCode, rule -> rule, (k1, k2) -> k1));

        // 6. 使用Assembler组装规则配置到DTO
        List<QueryBySourceOrderCodesV2WithRuleDto> dtosWithRule = AllocOrderItemQueryAppAssembler.buildQueryBySourceOrderCodesV2WithRuleDto(dtos, ruleMap);

        // 8. 构建分页结果
        return PageResult.of(dtosWithRule, domainPageResult.getTotal(), queryDto.getPageParam());
    }

}
