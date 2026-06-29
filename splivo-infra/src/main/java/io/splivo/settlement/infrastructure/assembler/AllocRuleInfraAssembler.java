package io.splivo.settlement.infrastructure.assembler;

import java.time.LocalDateTime;
import java.util.List;

import io.splivo.settlement.common.enums.DeleteFlagEnum;
import io.splivo.settlement.domain.alloc.context.AllocRuleMatchContext;
import io.splivo.settlement.domain.rule.value.AllocRuleDbInfo;
import io.splivo.settlement.domain.rule.value.AllocRuleEntity;
import io.splivo.settlement.infrastructure.cache.rule.AllocRuleCacheDimension;
import io.splivo.settlement.infrastructure.entity.AllocRulePO;
import io.splivo.settlement.infrastructure.mapper.convert.AllocRuleQueryDomainConverter;
import org.apache.commons.collections4.CollectionUtils;

/**
 * 分账规则查询结果组装器（基础设施层）
 * <p>
 * 职责：负责Entity到QueryResult的转换，隔离数据库实体变更的影响
 * 使用MapStruct进行高性能对象映射
 * </p>
 *
 * @author Cyborg
 * @since 2025/11/14
 */
public final class AllocRuleInfraAssembler {

    private AllocRuleInfraAssembler() {
        // 工具类，禁止实例化
    }

    /**
     * 将领域实体列表转换为数据库实体列表
     * <p>
     * 用于批量保存场景，将领域层的 AllocRuleEntity 转换为基础设施层的 AllocRule。
     * 创建时间和更新时间都使用当前时间（用于新增场景）。
     * </p>
     *
     * @param allocRuleEntities 分账规则领域实体列表
     * @return 分账规则数据库实体列表
     */
    public static List<AllocRulePO> toEntityList(List<AllocRuleEntity> allocRuleEntities) {
        if (CollectionUtils.isEmpty(allocRuleEntities)) {
            return List.of();
        }

        var now = LocalDateTime.now();
        return toEntityList(allocRuleEntities, now);
    }


    /**
     * 将领域实体列表转换为数据库实体列表（指定创建时间）
     * <p>
     * 用于编辑场景，复用旧的创建时间，更新时间使用当前时间。
     * </p>
     *
     * @param allocRuleEntities 分账规则领域实体列表
     * @param createTime 创建时间（编辑场景下复用旧的创建时间）
     * @return 分账规则数据库实体列表
     */
    public static List<AllocRulePO> toEntityList(List<AllocRuleEntity> allocRuleEntities, LocalDateTime createTime) {
        if (CollectionUtils.isEmpty(allocRuleEntities)) {
            return List.of();
        }

        var now = LocalDateTime.now();
        return allocRuleEntities.stream()
                .map(entity -> new AllocRulePO()
                        .setInputDate(createTime)
                        .setUpdateDate(now)
                        .setRuleCode(entity.ruleCode())
                        .setBizType(entity.bizType())
                        .setBizName(entity.bizName())
                        .setAllocType(entity.allocType())
                        .setGroupCode(entity.groupCode())
                        .setInitiatorPartnerCode(entity.initiatorPartnerCode())
                        .setInitiatorPartnerName(entity.initiatorPartnerName())
                        .setCreatePartnerCode(entity.createPartnerCode())
                        .setCreatePartnerName(entity.createPartnerName())
                        .setSourcePartnerCode(entity.sourcePartnerCode())
                        .setSourcePartnerName(entity.sourcePartnerName())
                        .setAllocPartnerCode(entity.allocPartnerCode())
                        .setAllocPartnerName(entity.allocPartnerName())
                        .setBizCode(entity.bizCode())
                        .setRuleConfig(entity.ruleConfig())
                        .setEnableFlag(entity.enableFlag())
                        .setDeleteFlag(DeleteFlagEnum.NOT_DELETED.getCode()))
                .toList();
    }

    /**
     * 将Entity列表转换为QueryResult列表
     *
     * @param allocRulePOS 分账规则Entity列表
     * @return QueryResult列表，如果输入为空则返回空列表
     */
    public static List<AllocRuleDbInfo> toQueryResultList(List<AllocRulePO> allocRulePOS) {
        if (CollectionUtils.isEmpty(allocRulePOS)) {
            return List.of();
        }

        // 使用MapStruct进行高性能转换
        return AllocRuleQueryDomainConverter.INSTANCE.toQueryResultList(allocRulePOS);
    }

    /**
     * 从分账规则匹配上下文中提取缓存维度
     * <p>
     * 根据上下文中的发起方合作伙伴编码、业务类型和业务编码构建缓存维度
     *
     * @param context 分账规则匹配上下文
     * @return 缓存维度
     */
    public static AllocRuleCacheDimension toCacheDimension(AllocRuleMatchContext context) {
        return new AllocRuleCacheDimension(
                context.initiatorPartnerCode(),
                context.bizType(),
                context.bizCode());
    }

    /**
     * 将AllocRuleEntity转换为缓存维度
     *
     * @param allocRuleEntity 分账规则领域实体
     * @return 缓存维度
     */
    public static AllocRuleCacheDimension toCacheDimension(AllocRuleEntity allocRuleEntity) {
        return new AllocRuleCacheDimension(
                allocRuleEntity.initiatorPartnerCode(),
                allocRuleEntity.bizType(),
                allocRuleEntity.bizCode());
    }


    /**
     * 批量将AllocRule实体列表转换为缓存维度列表（去重）
     *
     * @param allocRules 分账规则实体列表
     * @return 缓存维度列表（已去重）
     */
    public static List<AllocRuleCacheDimension> toCacheDimensionList(List<AllocRulePO> allocRules) {
        if (CollectionUtils.isEmpty(allocRules)) {
            return List.of();
        }

        return allocRules.stream()
                .map(AllocRuleInfraAssembler::toCacheDimension)
                .distinct()
                .toList();
    }

    /**
     * 将AllocRule实体转换为缓存维度
     *
     * @param allocRule 分账规则实体
     * @return 缓存维度
     */
    public static AllocRuleCacheDimension toCacheDimension(AllocRulePO allocRule) {
        return new AllocRuleCacheDimension(
                allocRule.getInitiatorPartnerCode(),
                allocRule.getBizType(),
                allocRule.getBizCode());
    }
}