package io.splivo.settlement.app.payment;

import java.time.LocalDateTime;

import io.splivo.settlement.app.payment.command.UpdateAllocOrderMerchantCommand;
import io.splivo.settlement.app.payment.context.MultiRechargePaySuccessCallbackContext;
import io.splivo.settlement.app.payment.context.SingleRechargePaySuccessCallbackContext;
import io.splivo.settlement.app.payment.dto.AllocOrderDto;
import io.splivo.settlement.app.payment.dto.AllocOrderItemRemarkDto;
import io.splivo.settlement.app.payment.dto.AllocRuleItemDto;
import io.splivo.settlement.app.payment.repository.PaymentCallbackOrderRepository;
import io.splivo.settlement.app.payment.repository.PaymentCallbackRuleRepository;
import io.splivo.settlement.common.enums.AllocOrderItemStatusEnum;
import io.splivo.settlement.common.enums.AllocOrderStatusEnum;
import io.splivo.settlement.common.util.BizExceptionUtils;
import io.splivo.settlement.common.util.JacksonUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 分账支付回调应用服务
 *
 * <p>统一处理单笔支付和合并支付的回调逻辑</p>
 * <p>
 * 职责：
 * - 协调领域服务和仓库完成支付回调业务逻辑
 * - 不直接操作数据库，通过仓库抽象进行数据访问
 * </p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AllocPaymentCallbackAppService {

    private final PaymentCallbackOrderRepository paymentCallbackOrderRepository;

    private final PaymentCallbackRuleRepository paymentCallbackRuleRepository;

    /**
     * 异步处理单笔支付成功回调
     *
     * <p>业务流程：</p>
     * <ol>
     *   <li>根据 outOrderCode 查询分账订单</li>
     *   <li>匹配分账规则项</li>
     *   <li>回填收款商户信息和支付信息</li>
     *   <li>更新分账订单和明细状态</li>
     * </ol>
     *
     * @param callbackContext 单笔支付成功回调上下文
     */
    @Async("paymentCallbackExecutor")
    @Transactional(rollbackFor = Exception.class)
    public void processSinglePaymentCallbackAsync(SingleRechargePaySuccessCallbackContext callbackContext) {
        var recharge = callbackContext.getRecharge();

        try {
            // 单笔支付回调处理
            processPaymentCallback(
                    recharge.getOrderCode(),
                    recharge.getPartnerCode(),
                    recharge.getChannelOrgName(),
                    recharge.getRechargeCode(),
                    recharge.getChannelOrderId(),
                    recharge.getChannelOrderDate()
            );

        }
        catch (Exception e) {
            log.error("处理单笔支付回调失败 | orderCode={} | 异常信息：{}",
                    recharge.getOrderCode(), BizExceptionUtils.formatException(e));
            throw e;
        }
    }

    /**
     * 异步处理合并支付成功回调
     *
     * <p>业务流程：</p>
     * <ol>
     *   <li>遍历每个 recharge，根据 orderCode 查询分账订单</li>
     *   <li>匹配分账规则项</li>
     *   <li>回填收款商户信息和支付信息</li>
     *   <li>更新分账订单和明细状态</li>
     * </ol>
     *
     * @param callbackContext 合并支付成功回调上下文
     */
    @Async("paymentCallbackExecutor")
    @Transactional(rollbackFor = Exception.class)
    public void processMultiPaymentCallbackAsync(MultiRechargePaySuccessCallbackContext callbackContext) {
        var rechargeList = callbackContext.getRechargeList();
        try {
            // 批量处理：遍历每个 recharge，调用单笔处理逻辑
            for (var recharge : rechargeList) {
                processPaymentCallback(
                        recharge.getOrderCode(),
                        recharge.getPartnerCode(),
                        recharge.getChannelOrgName(),
                        recharge.getRechargeCode(),
                        recharge.getChannelOrderId(),
                        recharge.getChannelOrderDate()
                );
            }

        }
        catch (Exception e) {
            log.error("处理合并支付回调失败 | rechargeCount={} | 异常信息：{}",
                    rechargeList.size(), BizExceptionUtils.formatException(e));
            throw e;
        }
    }

    /**
     * 处理支付回调的核心逻辑
     *
     * @param outOrderCode     外部订单编码（Bill 订单编码）
     * @param partnerCode      业主编号
     * @param channelOrgName   渠道机构名称
     * @param rechargeCode     充值编码
     * @param channelOrderId   渠道订单ID
     * @param channelOrderDate 渠道订单日期
     */
    private void processPaymentCallback(
            String outOrderCode,
            String partnerCode,
            String channelOrgName,
            String rechargeCode,
            String channelOrderId,
            LocalDateTime channelOrderDate) {

        // 1. 根据 outOrderCode 查询分账订单
        var allocOrders = paymentCallbackOrderRepository.findByOutOrderCodeAndStatus(
                outOrderCode,
                AllocOrderStatusEnum.PROCESSING.getStatusCode()
        );

        if (CollectionUtils.isEmpty(allocOrders)) {
            log.warn("未找到待处理的分账订单 | outOrderCode={}", outOrderCode);
            return;
        }

        // 2. 遍历每个分账订单，处理回填和状态更新
        for (var allocOrder : allocOrders) {
            processAllocOrder(allocOrder, partnerCode, channelOrgName, rechargeCode, channelOrderId, channelOrderDate);
        }
    }

    /**
     * 处理单个分账订单的回填和状态更新
     */
    private void processAllocOrder(
            AllocOrderDto allocOrder,
            String partnerCode,
            String channelOrgName,
            String rechargeCode,
            String channelOrderId,
            LocalDateTime channelOrderDate) {

        // 1. 查询分账规则（使用手动查询，不考虑逻辑删除）
        var allocRule = paymentCallbackRuleRepository.findByRuleCode(allocOrder.getAllocRuleCode());
        if (allocRule == null) {
            log.warn("未找到分账规则 | ruleCode={}", allocOrder.getAllocRuleCode());
            return;
        }

        // 2. 匹配分账规则项
        var matchedRuleItem = AllocRuleItemDto.matchRule(
                allocRule.getRuleConfig(),
                partnerCode,
                channelOrgName
        );

        if (matchedRuleItem == null) {
            log.warn("未匹配到分账规则项 | ruleCode={}, partnerCode={}, channelOrgName={}",
                    allocRule.getRuleCode(), partnerCode, channelOrgName);
            return;
        }

        // 3. 回填分账订单信息
        updateAllocOrderWithMerchant(allocOrder, matchedRuleItem, rechargeCode, channelOrderId, channelOrderDate);

        // 4. 回填分账明细信息
        updateAllocOrderItemsWithMerchant(allocOrder.getAllocOrderCode(), matchedRuleItem);

        log.info("支付回调处理完成 | allocOrderCode={}, outOrderCode={}",
                allocOrder.getAllocOrderCode(), allocOrder.getOutOrderCode());
    }

    /**
     * 更新分账订单的收款商户信息和状态
     *
     * @param allocOrder 分账订单DTO
     * @param matchedRuleItem 匹配的分账规则项
     * @param rechargeCode 充值编码
     * @param channelOrderId 渠道订单ID
     * @param channelOrderDate 渠道订单日期
     */
    private void updateAllocOrderWithMerchant(
            AllocOrderDto allocOrder,
            AllocRuleItemDto matchedRuleItem,
            String rechargeCode,
            String channelOrderId,
            LocalDateTime channelOrderDate) {

        String updatedRemark = matchedRuleItem.buildUpdatedRemark(allocOrder.getRemark());

        // 构建更新命令
        var updateCommand = UpdateAllocOrderMerchantCommand.builder()
                .id(allocOrder.getId())
                .allocOrderCode(allocOrder.getAllocOrderCode())
                .acquiredMerchantCode(matchedRuleItem.getAcquiredMerchantCode())
                .status(AllocOrderStatusEnum.COMPLETED.getStatusCode())
                .rechargeCode(rechargeCode)
                .channelOrderId(channelOrderId)
                .channelOrderDate(channelOrderDate)
                .remark(updatedRemark)
                .build();

        // 通过仓库更新
        paymentCallbackOrderRepository.updateWithMerchantInfo(updateCommand);
    }

    /**
     * 更新分账明细的收款商户信息和状态
     */
    private void updateAllocOrderItemsWithMerchant(String allocOrderCode, AllocRuleItemDto matchedRuleItem) {
        var allocOrderItemRemarkBo = AllocOrderItemRemarkDto.builder()
                .acquiredChannelOrg(matchedRuleItem.getAcquiredChannelOrg())
                .build();

        String remarkJson = JacksonUtils.toJson(allocOrderItemRemarkBo);

        // 通过仓库批量更新订单项
        paymentCallbackOrderRepository.updateItemsWithMerchantInfo(
                allocOrderCode,
                matchedRuleItem.getAcquiredMerchantCode(),
                matchedRuleItem.getAcquiredMerchantName(),
                AllocOrderItemStatusEnum.PAID.getStatusCode(),
                remarkJson
        );
    }
}
