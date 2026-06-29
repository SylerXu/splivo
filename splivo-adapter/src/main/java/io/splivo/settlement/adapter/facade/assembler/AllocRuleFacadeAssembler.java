package io.splivo.settlement.adapter.facade.assembler;

import io.splivo.settlement.adapter.request.AddInitiatorAllocRuleRequest;
import io.splivo.settlement.adapter.request.DeleteInitiatorAllocRuleRequest;
import io.splivo.settlement.adapter.request.EditInitiatorAllocRuleRequest;
import io.splivo.settlement.adapter.request.EnableAllocRuleRequest;
import io.splivo.settlement.app.rule.command.AddInitiatorAllocRuleCommand;
import io.splivo.settlement.app.rule.command.DeleteInitiatorAllocRuleCommand;
import io.splivo.settlement.app.rule.command.EditInitiatorAllocRuleCommand;
import io.splivo.settlement.app.rule.command.EnableAllocRuleCommand;
import io.splivo.settlement.common.enums.EnableFlagEnum;
import org.apache.commons.collections4.IterableUtils;

/**
 * 分账规则命令组装器（Facade层）
 * <p>
 * 职责：负责Request→Command的转换（防腐层职责）
 * </p>
 *
 * @author Cyborg
 * @since 2025/11/28
 */
public final class AllocRuleFacadeAssembler {

    private AllocRuleFacadeAssembler() {
        // 工具类，禁止实例化
    }

    /**
     * 将Request转换为Command（修改为单个支付发起方）
     * <p>
     * 注意：虽然Request中是List，但新增场景下每次只新增一个支付发起方，
     * 所以Command中设计为单个对象，从Request的List中取第一个元素
     * </p>
     *
     * @param request 新增支付发起方分账规则请求
     * @return 新增支付发起方分账规则命令
     */
    public static AddInitiatorAllocRuleCommand toCommand(AddInitiatorAllocRuleRequest request) {
        // 新增场景下每次只新增一个支付发起方，取第一个元素
        var firstInitiatorPartner = IterableUtils.first(request.initiatorPartnerList());
        var initiatorPartner = toInitiatorPartner(firstInitiatorPartner);

        return AddInitiatorAllocRuleCommand.builder()
                .bizType(request.bizType())
                .bizName(request.bizName())
                .bizCode(request.bizCode())
                .createPartnerCode(request.createPartnerCode())
                .createPartnerName(request.createPartnerName())
                .initiatorPartner(initiatorPartner)
                .build();
    }


    /**
     * 转换支付发起方信息
     */
    private static AddInitiatorAllocRuleCommand.InitiatorPartner toInitiatorPartner(
            AddInitiatorAllocRuleRequest.InitiatorPartner request) {
        var sourcePartnerList = request.sourcePartnerList().stream()
                .map(AllocRuleFacadeAssembler::toSourcePartner)
                .toList();

        return AddInitiatorAllocRuleCommand.InitiatorPartner.builder()
                .initiatorPartnerCode(request.initiatorPartnerCode())
                .initiatorPartnerName(request.initiatorPartnerName())
                .sourcePartnerList(sourcePartnerList)
                .build();
    }

    /**
     * 转换订单来源方信息
     */
    private static AddInitiatorAllocRuleCommand.SourcePartner toSourcePartner(
            AddInitiatorAllocRuleRequest.SourcePartner request) {
        var allocPartnerList = request.allocPartnerList().stream()
                .map(AllocRuleFacadeAssembler::toAllocPartner)
                .toList();

        return AddInitiatorAllocRuleCommand.SourcePartner.builder()
                .sourcePartnerCode(request.sourcePartnerCode())
                .sourcePartnerName(request.sourcePartnerName())
                .allocPartnerList(allocPartnerList)
                .build();
    }

    /**
     * 转换分账方信息
     */
    private static AddInitiatorAllocRuleCommand.AllocPartner toAllocPartner(
            AddInitiatorAllocRuleRequest.AllocPartner request) {
        var allocRuleItemList = request.allocRuleItemList().stream()
                .map(AllocRuleFacadeAssembler::toAllocRuleItem)
                .toList();

        return AddInitiatorAllocRuleCommand.AllocPartner.builder()
                .allocType(request.allocType())
                .allocPartnerCode(request.allocPartnerCode())
                .allocPartnerName(request.allocPartnerName())
                .allocRuleItemList(allocRuleItemList)
                .build();
    }


    /**
     * 转换分账规则项
     */
    private static AddInitiatorAllocRuleCommand.AllocRuleItem toAllocRuleItem(
            AddInitiatorAllocRuleRequest.AllocRuleItem request) {
        return AddInitiatorAllocRuleCommand.AllocRuleItem.builder()
                .acquiredPartnerCode(request.acquiredPartnerCode())
                .acquiredPartnerName(request.acquiredPartnerName())
                .acquiredMerchantCode(request.acquiredMerchantCode())
                .acquiredMerchantName(request.acquiredMerchantName())
                .acquiredChannelOrg(request.acquiredChannelOrg())
                .allocRatio(request.allocRatio())
                .build();
    }

    /**
     * 将Request转换为Command（编辑场景）
     * <p>
     * 注意：虽然Request中是List，但编辑场景下每次只编辑一个支付发起方，
     * 所以Command中设计为单个对象，从Request的List中取第一个元素
     * </p>
     *
     * @param request 编辑支付发起方分账规则请求
     * @return 编辑支付发起方分账规则命令
     */
    public static EditInitiatorAllocRuleCommand toEditCommand(EditInitiatorAllocRuleRequest request) {
        // 编辑场景下每次只编辑一个支付发起方，取第一个元素
        var firstInitiatorPartner = IterableUtils.first(request.initiatorPartnerList());
        var initiatorPartner = toEditInitiatorPartner(firstInitiatorPartner);

        // 将Boolean类型的enableFlag转换为Integer类型
        var enableFlag = request.enableFlag() != null && request.enableFlag()
                ? EnableFlagEnum.ENABLED.getCode()
                : EnableFlagEnum.DISABLED.getCode();

        return EditInitiatorAllocRuleCommand.builder()
                .bizType(request.bizType())
                .bizName(request.bizName())
                .bizCode(request.bizCode())
                .groupCode(request.groupCode())
                .createPartnerCode(request.createPartnerCode())
                .createPartnerName(request.createPartnerName())
                .initiatorPartner(initiatorPartner)
                .enableFlag(enableFlag)
                .build();
    }

    /**
     * 转换支付发起方信息（编辑场景）
     */
    private static EditInitiatorAllocRuleCommand.InitiatorPartner toEditInitiatorPartner(
            EditInitiatorAllocRuleRequest.InitiatorPartner request) {
        var sourcePartnerList = request.sourcePartnerList().stream()
                .map(AllocRuleFacadeAssembler::toEditSourcePartner)
                .toList();

        return EditInitiatorAllocRuleCommand.InitiatorPartner.builder()
                .initiatorPartnerCode(request.initiatorPartnerCode())
                .initiatorPartnerName(request.initiatorPartnerName())
                .sourcePartnerList(sourcePartnerList)
                .build();
    }

    /**
     * 转换订单来源方信息（编辑场景）
     */
    private static EditInitiatorAllocRuleCommand.SourcePartner toEditSourcePartner(
            EditInitiatorAllocRuleRequest.SourcePartner request) {
        var allocPartnerList = request.allocPartnerList().stream()
                .map(AllocRuleFacadeAssembler::toEditAllocPartner)
                .toList();

        return EditInitiatorAllocRuleCommand.SourcePartner.builder()
                .sourcePartnerCode(request.sourcePartnerCode())
                .sourcePartnerName(request.sourcePartnerName())
                .allocPartnerList(allocPartnerList)
                .build();
    }

    /**
     * 转换分账方信息（编辑场景）
     */
    private static EditInitiatorAllocRuleCommand.AllocPartner toEditAllocPartner(
            EditInitiatorAllocRuleRequest.AllocPartner request) {
        var allocRuleItemList = request.allocRuleItemList().stream()
                .map(AllocRuleFacadeAssembler::toEditAllocRuleItem)
                .toList();

        return EditInitiatorAllocRuleCommand.AllocPartner.builder()
                .allocType(request.allocType())
                .allocPartnerCode(request.allocPartnerCode())
                .allocPartnerName(request.allocPartnerName())
                .allocRuleItemList(allocRuleItemList)
                .build();
    }

    /**
     * 转换分账规则项（编辑场景）
     */
    private static EditInitiatorAllocRuleCommand.AllocRuleItem toEditAllocRuleItem(
            EditInitiatorAllocRuleRequest.AllocRuleItem request) {
        return EditInitiatorAllocRuleCommand.AllocRuleItem.builder()
                .acquiredPartnerCode(request.acquiredPartnerCode())
                .acquiredPartnerName(request.acquiredPartnerName())
                .acquiredMerchantCode(request.acquiredMerchantCode())
                .acquiredMerchantName(request.acquiredMerchantName())
                .acquiredChannelOrg(request.acquiredChannelOrg())
                .allocRatio(request.allocRatio())
                .build();
    }


    /**
     * 将Request转换为Command（删除场景）
     *
     * @param request 删除支付发起方分账规则请求
     * @return 删除支付发起方分账规则命令
     */
    public static DeleteInitiatorAllocRuleCommand toDeleteCommand(DeleteInitiatorAllocRuleRequest request) {
        return DeleteInitiatorAllocRuleCommand.builder()
                .groupCode(request.groupCode())
                .initiatorPartnerCode(request.initiatorPartnerCode())
                .build();
    }

    /**
     * 将Request转换为Command（启用/禁用场景）
     *
     * @param request 启用/禁用分账规则请求
     * @return 启用/禁用分账规则命令
     */
    public static EnableAllocRuleCommand toEnableCommand(EnableAllocRuleRequest request) {
        return EnableAllocRuleCommand.builder()
                .groupCode(request.getGroupCode())
                .enableFlag(request.getEnableFlag())
                .build();
    }
}