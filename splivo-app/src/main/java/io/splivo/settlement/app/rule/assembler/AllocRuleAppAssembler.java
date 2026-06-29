package io.splivo.settlement.app.rule.assembler;

import java.util.ArrayList;
import java.util.List;

import io.splivo.settlement.app.rule.assembler.convert.AllocRuleAppConverter;
import io.splivo.settlement.app.rule.command.AddInitiatorAllocRuleCommand;
import io.splivo.settlement.app.rule.command.EditInitiatorAllocRuleCommand;
import io.splivo.settlement.common.util.StreamUtils;
import io.splivo.settlement.domain.rule.entity.InitiatorAllocRule;
import io.splivo.settlement.domain.rule.value.AllocRuleBaseInfo;
import io.splivo.settlement.domain.rule.value.AllocRuleDbInfo;
import io.splivo.settlement.domain.rule.value.AllocRuleFlattenedItem;
import io.splivo.settlement.domain.rule.value.EditInitiatorAllocRuleContext;
import org.apache.commons.collections4.IterableUtils;

/**
 * 分账规则应用层组装器
 * <p>
 * 职责：负责Command到领域层值对象的转换
 * </p>
 *
 * @author Cyborg
 * @since 2025/11/28
 */
public final class AllocRuleAppAssembler {

    private AllocRuleAppAssembler() {
        // 工具类，禁止实例化
    }

    /**
     * 将Command转换为扁平化的领域层值对象列表（修改为单个支付发起方）
     * <p>
     * 将三层嵌套结构（支付发起方 -> 订单来源方 -> 分账方）扁平化为列表
     * 新增场景下只有一个支付发起方
     * </p>
     *
     * @param command 新增支付发起方分账规则命令
     * @return 扁平化的分账规则项列表
     */
    public static List<AllocRuleFlattenedItem> toFlattenedItems(AddInitiatorAllocRuleCommand command) {
        var flattenedItems = new ArrayList<AllocRuleFlattenedItem>();
        var initiatorPartner = command.getInitiatorPartner();

        // 遍历嵌套结构：订单来源方 -> 分账方
        for (var sourcePartner : initiatorPartner.getSourcePartnerList()) {
            for (var allocPartner : sourcePartner.getAllocPartnerList()) {
                // 转换分账规则项列表
                var allocRuleItems = allocPartner.getAllocRuleItemList().stream()
                        .map(item -> new AllocRuleFlattenedItem.AllocRuleItem(
                                item.getAcquiredPartnerCode(),
                                item.getAcquiredPartnerName(),
                                item.getAcquiredMerchantCode(),
                                item.getAcquiredMerchantName(),
                                item.getAcquiredChannelOrg(),
                                item.getAllocRatio()
                        ))
                        .toList();

                // 创建扁平化项
                var flattenedItem = new AllocRuleFlattenedItem(
                        initiatorPartner.getInitiatorPartnerCode(),
                        initiatorPartner.getInitiatorPartnerName(),
                        sourcePartner.getSourcePartnerCode(),
                        sourcePartner.getSourcePartnerName(),
                        allocPartner.getAllocType(),
                        allocPartner.getAllocPartnerCode(),
                        allocPartner.getAllocPartnerName(),
                        allocRuleItems
                );
                flattenedItems.add(flattenedItem);
            }
        }

        return flattenedItems;
    }

    /**
     * 将Command转换为分账规则基础信息
     *
     * @param command 新增支付发起方分账规则命令
     * @return 分账规则基础信息
     */
    public static AllocRuleBaseInfo toBaseInfo(AddInitiatorAllocRuleCommand command) {
        return new AllocRuleBaseInfo(
                command.getBizType(),
                command.getBizName(),
                command.getBizCode(),
                command.getCreatePartnerCode(),
                command.getCreatePartnerName()
        );
    }

    /**
     * 将Command转换为InitiatorAllocRule
     * <p>
     * 使用MapStruct进行高性能对象映射，因为Command和InitiatorAllocRule的属性基本一致
     * </p>
     *
     * @param command 新增支付发起方分账规则命令
     * @return 支付发起方分账规则实体
     */
    public static InitiatorAllocRule toInitiatorAllocRule(AddInitiatorAllocRuleCommand command) {
        return AllocRuleAppConverter.INSTANCE.toInitiatorAllocRule(command);
    }

    /**
     * 将Command转换为InitiatorAllocRule（编辑场景）
     * <p>
     * 使用MapStruct进行高性能对象映射，因为Command和InitiatorAllocRule的属性基本一致
     * EditInitiatorAllocRuleCommand 比 InitiatorAllocRule 多了 groupCode 和 enableFlag 字段，
     * MapStruct 会自动忽略这些字段
     * </p>
     *
     * @param command 编辑支付发起方分账规则命令
     * @return 支付发起方分账规则实体
     */
    public static InitiatorAllocRule toInitiatorAllocRule(EditInitiatorAllocRuleCommand command) {
        return AllocRuleAppConverter.INSTANCE.toInitiatorAllocRule(command);
    }


    /**
     * 将Command和查询结果转换为编辑上下文（编辑场景）
     * <p>
     * 统一封装编辑场景下的所有领域数据，包括：
     * <ul>
     *   <li>旧规则的ruleCode列表（用于归档）</li>
     *   <li>扁平化的分账规则项列表</li>
     *   <li>分账规则基础信息</li>
     *   <li>分组编码和启用标志</li>
     * </ul>
     * </p>
     *
     * @param command 编辑支付发起方分账规则命令
     * @param existingRules 已存在的支付发起方分账规则查询结果列表
     * @return 编辑上下文
     */
    public static EditInitiatorAllocRuleContext toEditContext(
            EditInitiatorAllocRuleCommand command,
            List<AllocRuleDbInfo> existingRules) {
        // 提取旧规则的ruleCode列表
        var oldRuleCodes = StreamUtils.mapToList(existingRules, AllocRuleDbInfo::getRuleCode);

        // 将Command转换为扁平化的领域层值对象
        var flattenedItems = toFlattenedItemsForEdit(command);

        // 将Command转换为分账规则基础信息
        var baseInfo = toBaseInfoForEdit(command);

        return new EditInitiatorAllocRuleContext(
                oldRuleCodes,
                flattenedItems,
                baseInfo,
                command.getGroupCode(),
                command.getEnableFlag(),
                IterableUtils.first(existingRules).getInputDate()
        );
    }


    /**
     * 将Command转换为分账规则基础信息（编辑场景）
     *
     * @param command 编辑支付发起方分账规则命令
     * @return 分账规则基础信息
     */
    public static AllocRuleBaseInfo toBaseInfoForEdit(EditInitiatorAllocRuleCommand command) {
        return new AllocRuleBaseInfo(
                command.getBizType(),
                command.getBizName(),
                command.getBizCode(),
                command.getCreatePartnerCode(),
                command.getCreatePartnerName()
        );
    }

    /**
     * 将Command转换为扁平化的领域层值对象列表（编辑场景）
     * <p>
     * 将三层嵌套结构（支付发起方 -> 订单来源方 -> 分账方）扁平化为列表。
     * 编辑场景下只有一个支付发起方。
     * </p>
     *
     * @param command 编辑支付发起方分账规则命令
     * @return 扁平化的分账规则项列表
     */
    public static List<AllocRuleFlattenedItem> toFlattenedItemsForEdit(EditInitiatorAllocRuleCommand command) {
        var flattenedItems = new ArrayList<AllocRuleFlattenedItem>();
        var initiatorPartner = command.getInitiatorPartner();

        // 遍历嵌套结构：订单来源方 -> 分账方
        for (var sourcePartner : initiatorPartner.getSourcePartnerList()) {
            for (var allocPartner : sourcePartner.getAllocPartnerList()) {
                // 转换分账规则项列表
                var allocRuleItems = allocPartner.getAllocRuleItemList().stream()
                        .map(item -> new AllocRuleFlattenedItem.AllocRuleItem(
                                item.getAcquiredPartnerCode(),
                                item.getAcquiredPartnerName(),
                                item.getAcquiredMerchantCode(),
                                item.getAcquiredMerchantName(),
                                item.getAcquiredChannelOrg(),
                                item.getAllocRatio()
                        ))
                        .toList();

                // 创建扁平化项
                var flattenedItem = new AllocRuleFlattenedItem(
                        initiatorPartner.getInitiatorPartnerCode(),
                        initiatorPartner.getInitiatorPartnerName(),
                        sourcePartner.getSourcePartnerCode(),
                        sourcePartner.getSourcePartnerName(),
                        allocPartner.getAllocType(),
                        allocPartner.getAllocPartnerCode(),
                        allocPartner.getAllocPartnerName(),
                        allocRuleItems
                );
                flattenedItems.add(flattenedItem);
            }
        }

        return flattenedItems;
    }
}