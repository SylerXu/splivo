package io.splivo.settlement.app.rule.assembler;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import cn.hutool.core.collection.CollUtil;
import com.fasterxml.jackson.core.type.TypeReference;
import io.splivo.settlement.app.alloc.dto.PageQueryAllocRuleListDto;
import io.splivo.settlement.app.rule.assembler.convert.AllocRuleQueryAppConverter;
import io.splivo.settlement.app.rule.dto.QueryAllocPartnerDto;
import io.splivo.settlement.app.rule.dto.QueryAllocRuleGroupDto;
import io.splivo.settlement.app.rule.dto.QueryInitiatorAllocRuleDetailDto;
import io.splivo.settlement.common.enums.BizTypeEnum;
import io.splivo.settlement.common.util.JacksonUtils;
import io.splivo.settlement.domain.alloc.bo.AllocRuleItemV2Bo;
import io.splivo.settlement.domain.rule.value.PageQueryAllocRuleListQueryResult;
import io.splivo.settlement.domain.rule.value.QueryAllocPartnerQueryResult;
import io.splivo.settlement.domain.rule.value.QueryAllocRuleGroupQueryResult;
import io.splivo.settlement.domain.rule.value.QueryInitiatorAllocRuleDetailQueryResult;
import lombok.extern.slf4j.Slf4j;

/**
 * 分账规则查询应用层组装器
 * <p>
 * 职责：负责领域层值对象到应用层DTO的转换
 * 使用MapStruct处理相同字段，Assembler只处理差异化字段（如BizTypeEnum转换）
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/24
 */
@Slf4j
public final class AllocRuleQueryAppAssembler {

    private AllocRuleQueryAppAssembler() {
        // 工具类，禁止实例化
    }

    /**
     * 构建分页查询分账规则列表DTO
     * <p>
     * 使用MapStruct自动映射所有字段，Assembler处理业务逻辑（BizTypeEnum转换）
     * </p>
     *
     * @param queryResult 领域层查询结果值对象
     * @return 应用层DTO
     */
    public static PageQueryAllocRuleListDto buildPageQueryAllocRuleListDto(PageQueryAllocRuleListQueryResult queryResult) {
        var dto = AllocRuleQueryAppConverter.INSTANCE.toDto(queryResult);
        // 处理业务逻辑：BizTypeEnum转换
        dto.setBizTypeName(BizTypeEnum.getNameByCode(queryResult.getBizType()));
        return dto;
    }

    /**
     * 构建分页查询分账规则列表DTO列表
     *
     * @param queryResults 领域层查询结果值对象列表
     * @return 应用层DTO列表
     */
    public static List<PageQueryAllocRuleListDto> buildPageQueryAllocRuleListDto(List<PageQueryAllocRuleListQueryResult> queryResults) {
        return queryResults.stream()
                .map(AllocRuleQueryAppAssembler::buildPageQueryAllocRuleListDto)
                .toList();
    }

    /**
     * 构建查询分账方DTO
     * <p>
     * 使用MapStruct自动映射所有字段
     * </p>
     *
     * @param queryResult 领域层查询结果值对象
     * @return 应用层DTO
     */
    public static QueryAllocPartnerDto buildQueryAllocPartnerDto(QueryAllocPartnerQueryResult queryResult) {
        return AllocRuleQueryAppConverter.INSTANCE.toQueryAllocPartnerDto(queryResult);
    }

    /**
     * 构建查询分账方DTO列表
     *
     * @param queryResults 领域层查询结果值对象列表
     * @return 应用层DTO列表
     */
    public static List<QueryAllocPartnerDto> buildQueryAllocPartnerDto(List<QueryAllocPartnerQueryResult> queryResults) {
        return AllocRuleQueryAppConverter.INSTANCE.toQueryAllocPartnerDto(queryResults);
    }

    /**
     * 构建查询支付发起方分账规则详情DTO
     * <p>
     * 使用MapStruct自动映射所有字段
     * </p>
     *
     * @param queryResult 领域层查询结果值对象
     * @return 应用层DTO
     */
    public static QueryInitiatorAllocRuleDetailDto buildQueryInitiatorAllocRuleDetailDto(
            QueryInitiatorAllocRuleDetailQueryResult queryResult) {
        return AllocRuleQueryAppConverter.INSTANCE.toQueryInitiatorAllocRuleDetailDto(queryResult);
    }

    /**
     * 构建查询支付发起方分账规则详情DTO列表
     *
     * @param queryResults 领域层查询结果值对象列表
     * @return 应用层DTO列表
     */
    public static List<QueryInitiatorAllocRuleDetailDto> buildQueryInitiatorAllocRuleDetailDto(
            List<QueryInitiatorAllocRuleDetailQueryResult> queryResults) {
        return AllocRuleQueryAppConverter.INSTANCE.toQueryInitiatorAllocRuleDetailDto(queryResults);
    }

    /**
     * 构建查询分账规则组DTO（四层嵌套结构）
     * <p>
     * 四层结构：支付发起方 → 订单来源方 → 分账方 → 分账规则项
     * 使用 LinkedHashMap 保持插入顺序
     * </p>
     *
     * @param queryResults 领域层查询结果值对象列表（扁平结构）
     * @return 应用层DTO（四层嵌套结构）
     */
    public static QueryAllocRuleGroupDto buildQueryAllocRuleGroupDto(List<QueryAllocRuleGroupQueryResult> queryResults) {
        if (CollUtil.isEmpty(queryResults)) {
            return null;
        }

        // 取第一条记录获取公共字段
        var firstRule = queryResults.get(0);

        // 构建四层嵌套结构
        var initiatorPartnerList = buildInitiatorPartnerList(queryResults);

        return QueryAllocRuleGroupDto.builder()
                .bizType(firstRule.getBizType())
                .bizTypeName(BizTypeEnum.getNameByCode(firstRule.getBizType()))
                .bizName(firstRule.getBizName())
                .bizCode(firstRule.getBizCode())
                .groupCode(firstRule.getGroupCode())
                .createPartnerCode(firstRule.getCreatePartnerCode())
                .createPartnerName(firstRule.getCreatePartnerName())
                .initiatorPartnerList(initiatorPartnerList)
                .build();
    }

    /**
     * 第1层：构建支付发起方列表
     *
     * @param rules 所有规则
     * @return 支付发起方列表
     */
    private static List<QueryAllocRuleGroupDto.InitiatorPartnerDto> buildInitiatorPartnerList(
            List<QueryAllocRuleGroupQueryResult> rules) {

        Map<String, List<QueryAllocRuleGroupQueryResult>> initiatorMap = new LinkedHashMap<>();

        for (var rule : rules) {
            initiatorMap.computeIfAbsent(rule.getInitiatorPartnerCode(), k -> new ArrayList<>()).add(rule);
        }

        List<QueryAllocRuleGroupDto.InitiatorPartnerDto> result = new ArrayList<>();
        for (var entry : initiatorMap.entrySet()) {
            var rulesForInitiator = entry.getValue();
            var firstRule = rulesForInitiator.get(0);

            var sourcePartnerList = buildSourcePartnerList(rulesForInitiator);

            result.add(QueryAllocRuleGroupDto.InitiatorPartnerDto.builder()
                    .initiatorPartnerCode(firstRule.getInitiatorPartnerCode())
                    .initiatorPartnerName(firstRule.getInitiatorPartnerName())
                    .sourcePartnerList(sourcePartnerList)
                    .build());
        }

        return result;
    }

    /**
     * 第2层：构建订单来源方列表
     *
     * @param rulesForInitiator 当前支付发起方下的所有规则
     * @return 订单来源方列表
     */
    private static List<QueryAllocRuleGroupDto.SourcePartnerDto> buildSourcePartnerList(
            List<QueryAllocRuleGroupQueryResult> rulesForInitiator) {

        Map<String, List<QueryAllocRuleGroupQueryResult>> sourceMap = new LinkedHashMap<>();

        for (var rule : rulesForInitiator) {
            sourceMap.computeIfAbsent(rule.getSourcePartnerCode(), k -> new ArrayList<>()).add(rule);
        }

        List<QueryAllocRuleGroupDto.SourcePartnerDto> result = new ArrayList<>();
        for (var entry : sourceMap.entrySet()) {
            var rulesForSource = entry.getValue();
            var firstRule = rulesForSource.get(0);

            var allocPartnerList = buildAllocPartnerList(rulesForSource);

            result.add(QueryAllocRuleGroupDto.SourcePartnerDto.builder()
                    .sourcePartnerCode(firstRule.getSourcePartnerCode())
                    .sourcePartnerName(firstRule.getSourcePartnerName())
                    .allocPartnerList(allocPartnerList)
                    .build());
        }

        return result;
    }

    /**
     * 第3层：构建分账方列表
     *
     * @param rulesForSource 当前订单来源方下的所有规则
     * @return 分账方列表
     */
    private static List<QueryAllocRuleGroupDto.AllocPartnerDto> buildAllocPartnerList(
            List<QueryAllocRuleGroupQueryResult> rulesForSource) {

        Map<String, List<QueryAllocRuleGroupQueryResult>> allocMap = new LinkedHashMap<>();

        for (var rule : rulesForSource) {
            allocMap.computeIfAbsent(rule.getAllocPartnerCode(), k -> new ArrayList<>()).add(rule);
        }

        List<QueryAllocRuleGroupDto.AllocPartnerDto> result = new ArrayList<>();
        for (var entry : allocMap.entrySet()) {
            var rulesForAlloc = entry.getValue();
            var firstRule = rulesForAlloc.get(0);

            var allocRuleItemList = buildAllocRuleItemList(rulesForAlloc);

            result.add(QueryAllocRuleGroupDto.AllocPartnerDto.builder()
                    .allocPartnerCode(firstRule.getAllocPartnerCode())
                    .allocPartnerName(firstRule.getAllocPartnerName())
                    .allocType(firstRule.getAllocType())
                    .allocTypeName(getAllocTypeName(firstRule.getAllocType()))
                    .allocRuleItemList(allocRuleItemList)
                    .build());
        }

        return result;
    }

    /**
     * 第4层：解析ruleConfig JSON，构建分账规则项列表
     *
     * @param rulesForAlloc 当前分账方下的所有规则
     * @return 分账规则项列表
     */
    private static List<QueryAllocRuleGroupDto.AllocRuleItemDto> buildAllocRuleItemList(
            List<QueryAllocRuleGroupQueryResult> rulesForAlloc) {

        List<QueryAllocRuleGroupDto.AllocRuleItemDto> result = new ArrayList<>();

        for (var rule : rulesForAlloc) {
            try {
                // 解析 ruleConfig JSON
                var itemList = JacksonUtils.toBean(
                        rule.getRuleConfig(),
                        new TypeReference<List<AllocRuleItemV2Bo>>() {
                        }
                );

                if (CollUtil.isNotEmpty(itemList)) {
                    for (var item : itemList) {
                        result.add(QueryAllocRuleGroupDto.AllocRuleItemDto.builder()
                                .ruleCode(rule.getRuleCode())
                                .acquiredPartnerCode(item.getAcquiredPartnerCode())
                                .acquiredPartnerName(item.getAcquiredPartnerName())
                                .acquiredMerchantCode(item.getAcquiredMerchantCode())
                                .acquiredMerchantName(item.getAcquiredMerchantName())
                                .acquiredChannelOrg(item.getAcquiredChannelOrg())
                                .allocRatio(item.getAllocRatio() != null ? item.getAllocRatio().toString() : null)
                                .build());
                    }
                }
            }
            catch (Exception e) {
                log.error("解析规则配置JSON失败 | ruleCode={}", rule.getRuleCode(), e);
                // 不中断流程，跳过该规则
            }
        }

        return result;
    }

    /**
     * 工具方法：分账类型转换
     *
     * @param allocType 分账类型编码
     * @return 分账类型名称
     */
    private static String getAllocTypeName(Integer allocType) {
        if (allocType == null) {
            return "未知分账类型";
        }
        return switch (allocType) {
            case 1 -> "线上分账";
            case 2 -> "线下分账";
            default -> "未知分账类型";
        };
    }
}
