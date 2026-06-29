package io.splivo.settlement.app.alloc.assembler;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.core.type.TypeReference;
import io.splivo.settlement.app.alloc.assembler.convert.AllocOrderItemQueryAppConverter;
import io.splivo.settlement.app.alloc.dto.AllocOrderItemQueryDto;
import io.splivo.settlement.app.alloc.dto.AllocPartnerMerchantDto;
import io.splivo.settlement.app.alloc.dto.AllocRuleConfigDto;
import io.splivo.settlement.app.alloc.dto.PageQueryAllocOrderItemDto;
import io.splivo.settlement.app.alloc.dto.QueryBySourceOrderCodesV2Dto;
import io.splivo.settlement.app.alloc.dto.QueryBySourceOrderCodesV2WithRuleDto;
import io.splivo.settlement.common.util.JacksonUtils;
import io.splivo.settlement.domain.alloc.bo.AllocRuleItemV2Bo;
import io.splivo.settlement.domain.alloc.value.AllocOrderItem;
import io.splivo.settlement.domain.alloc.value.AllocRule;
import io.splivo.settlement.domain.alloc.value.PageQueryAllocOrderItemQueryResult;
import io.splivo.settlement.domain.alloc.value.QueryBySourceOrderCodesV2QueryResult;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.collections4.IterableUtils;
import org.apache.commons.lang3.StringUtils;

/**
 * 分账订单明细查询应用层组装器
 * <p>
 * 职责：负责领域层值对象到应用层DTO的转换
 * 使用MapStruct处理相同字段，Assembler处理业务逻辑和差异化字段
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Slf4j
public final class AllocOrderItemQueryAppAssembler {

    private AllocOrderItemQueryAppAssembler() {
        // 工具类，禁止实例化
    }

    /**
     * 将领域层值对象转换为应用层DTO（AllocOrderItem -> AllocOrderItemQueryDto）
     * <p>
     * 使用MapStruct自动映射所有字段
     * </p>
     *
     * @param allocOrderItem 领域层值对象
     * @return 应用层DTO
     */
    public static AllocOrderItemQueryDto toItemDto(AllocOrderItem allocOrderItem) {
        return AllocOrderItemQueryAppConverter.INSTANCE.toAllocOrderItemQueryDtoFromDomainValue(allocOrderItem);
    }

    /**
     * 将领域层值对象列表转换为应用层DTO列表（AllocOrderItem -> AllocOrderItemQueryDto）
     *
     * @param allocOrderItems 领域层值对象列表
     * @return 应用层DTO列表
     */
    public static List<AllocOrderItemQueryDto> toItemDtoList(List<AllocOrderItem> allocOrderItems) {
        return AllocOrderItemQueryAppConverter.INSTANCE.toAllocOrderItemQueryDtoListFromDomainValueList(allocOrderItems);
    }

    /**
     * 将领域层查询结果转换为应用层DTO（PageQueryAllocOrderItemQueryResult -> PageQueryAllocOrderItemDto）
     * <p>
     * 使用MapStruct自动映射所有字段
     * </p>
     *
     * @param queryResult 领域层查询结果值对象
     * @return 应用层DTO
     */
    public static PageQueryAllocOrderItemDto toPageDto(PageQueryAllocOrderItemQueryResult queryResult) {
        return AllocOrderItemQueryAppConverter.INSTANCE.toPageQueryAllocOrderItemDtoFromQueryResult(queryResult);
    }

    /**
     * 将领域层查询结果列表转换为应用层DTO列表（PageQueryAllocOrderItemQueryResult -> PageQueryAllocOrderItemDto）
     *
     * @param queryResults 领域层查询结果值对象列表
     * @return 应用层DTO列表
     */
    public static List<PageQueryAllocOrderItemDto> toPageDtoList(List<PageQueryAllocOrderItemQueryResult> queryResults) {
        return AllocOrderItemQueryAppConverter.INSTANCE.toPageQueryAllocOrderItemDtoListFromQueryResultList(queryResults);
    }

    /**
     * 构建根据源订单编码列表查询分账明细DTO
     * <p>
     * 使用MapStruct自动映射所有字段
     * </p>
     *
     * @param queryResult 领域层查询结果值对象
     * @return 应用层DTO
     */
    public static QueryBySourceOrderCodesV2Dto buildQueryBySourceOrderCodesV2Dto(
            QueryBySourceOrderCodesV2QueryResult queryResult) {
        return AllocOrderItemQueryAppConverter.INSTANCE.toQueryBySourceOrderCodesV2DtoFromQueryResult(queryResult);
    }

    /**
     * 构建根据源订单编码列表查询分账明细DTO列表
     *
     * @param queryResults 领域层查询结果值对象列表
     * @return 应用层DTO列表
     */
    public static List<QueryBySourceOrderCodesV2Dto> buildQueryBySourceOrderCodesV2Dto(
            List<QueryBySourceOrderCodesV2QueryResult> queryResults) {
        return AllocOrderItemQueryAppConverter.INSTANCE.toQueryBySourceOrderCodesV2DtoListFromQueryResultList(queryResults);
    }

    /**
     * 构建包含规则配置的DTO列表
     * <p>
     * 业务逻辑：从AllocRule中解析ruleConfig JSON，构建AllocRuleConfigDto，并组装到DTO中
     * </p>
     *
     * @param dtos 基础DTO列表
     * @param ruleMap 规则编码到规则的映射
     * @return 包含规则配置的DTO列表
     */
    public static List<QueryBySourceOrderCodesV2WithRuleDto> buildQueryBySourceOrderCodesV2WithRuleDto(
            List<QueryBySourceOrderCodesV2Dto> dtos,
            Map<String, AllocRule> ruleMap) {
        // 1. 构建ruleCode -> AllocRuleConfigDto的映射
        Map<String, AllocRuleConfigDto> ruleConfigMap = buildRuleConfigMap(ruleMap);

        // 2. 组装规则配置到DTO
        return dtos.stream()
                .map(dto -> buildQueryBySourceOrderCodesV2WithRuleDto(dto, ruleConfigMap))
                .toList();
    }

    /**
     * 构建包含规则配置的DTO
     *
     * @param dto 基础DTO
     * @param ruleConfigMap 规则配置映射
     * @return 包含规则配置的DTO
     */
    private static QueryBySourceOrderCodesV2WithRuleDto buildQueryBySourceOrderCodesV2WithRuleDto(
            QueryBySourceOrderCodesV2Dto dto,
            Map<String, AllocRuleConfigDto> ruleConfigMap) {
        return QueryBySourceOrderCodesV2WithRuleDto.builder()
                .allocDateTime(dto.getAllocDateTime())
                .sourceOrderCode(dto.getSourceOrderCode())
                .allocPartnerCode(dto.getAllocPartnerCode())
                .allocPartnerName(dto.getAllocPartnerName())
                .allocAmount(dto.getAllocAmount())
                .allocRuleConfig(ruleConfigMap.get(dto.getAllocRuleCode()))
                .build();
    }

    /**
     * 构建规则配置映射
     * <p>
     * 业务逻辑：从 AllocRule 中解析 ruleConfig JSON，转换为 AllocRuleConfigDto。
     * 提取第一个 item 的 allocRatio，构建 AllocRuleConfigDto。
     * </p>
     *
     * @param ruleMap 规则编码到规则的映射
     * @return 规则编码到规则配置的映射
     */
    private static Map<String, AllocRuleConfigDto> buildRuleConfigMap(Map<String, AllocRule> ruleMap) {
        Map<String, AllocRuleConfigDto> configMap = new HashMap<>();

        ruleMap.forEach((ruleCode, rule) -> {
            String ruleConfigJson = rule.getRuleConfig();
            if (StringUtils.isBlank(ruleConfigJson)) {
                return;
            }

            try {
                // 解析 rule_config JSON 为 List<AllocRuleItemV2Bo>
                List<AllocRuleItemV2Bo> itemList = JacksonUtils.toBean(ruleConfigJson, new TypeReference<>() {
                });

                if (CollectionUtils.isEmpty(itemList)) {
                    return;
                }

                BigDecimal allocRatio = IterableUtils.first(itemList).getAllocRatio();

                // 转换为 AllocPartnerMerchantDto 列表
                var merchantList = List.of(
                        AllocPartnerMerchantDto.builder()
                                .allocRatio(allocRatio)
                                .allocPartnerCode(rule.getAllocPartnerCode())
                                .allocPartnerName(rule.getAllocPartnerName())
                                .build()
                );

                // 构建 AllocRuleConfigDto
                configMap.put(ruleCode, AllocRuleConfigDto.builder()
                        .sourcePartnerCode(rule.getSourcePartnerCode())
                        .allocPartnerMerchantList(merchantList)
                        .build());

            }
            catch (Exception e) {
                log.warn("解析规则配置JSON失败 | ruleCode={}, ruleConfig={}", ruleCode, ruleConfigJson, e);
            }
        });

        return configMap;
    }
}
