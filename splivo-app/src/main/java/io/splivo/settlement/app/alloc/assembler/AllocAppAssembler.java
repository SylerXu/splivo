package io.splivo.settlement.app.alloc.assembler;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import io.splivo.settlement.app.alloc.command.CreateAllocOrderCommand;
import io.splivo.settlement.app.alloc.dto.DoAllocOrdersResultDto;
import io.splivo.settlement.app.payment.dto.DoCommonOrderResponseDto;
import io.splivo.settlement.common.util.StreamUtils;
import io.splivo.settlement.domain.alloc.context.AllocEntryRouteContext;
import io.splivo.settlement.domain.alloc.context.AllocRuleMatchContext;
import io.splivo.settlement.domain.alloc.context.CreateAllocOrderContext;
import io.splivo.settlement.domain.alloc.value.AllocEntryRouteIntent;

/**
 * 分账入口路由应用层组装器
 * <p>
 * 职责：负责Command到领域层值对象和上下文的转换
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/15 15:58
 */
public final class AllocAppAssembler {

    private AllocAppAssembler() {
        // 工具类，禁止实例化
    }

    /**
     * 从命令对象创建路由意图
     *
     * @param command 创建分账订单命令
     * @return 路由意图
     */
    public static AllocEntryRouteIntent toAllocEntryRouteIntent(CreateAllocOrderCommand command) {
        return new AllocEntryRouteIntent(
                command.getInitiatorPartnerCode(),
                command.getCreatePartnerCode(),
                command.getAllocEntryCode(),
                command.getBizType(),
                command.getBizCode()
        );
    }

    /**
     * 创建分账规则匹配上下文
     * <p>
     * 从分账入口路由上下文和命令中提取分账规则匹配所需的参数
     * </p>
     *
     * @param allocEntryRouteContext 分账入口路由上下文
     * @param command 创建分账订单命令
     * @return 分账规则匹配上下文
     */
    public static AllocRuleMatchContext createAllocRuleMatchContext(AllocEntryRouteContext allocEntryRouteContext, CreateAllocOrderCommand command) {
        // 从命令中的源订单项列表提取订单来源方编码集合
        Set<String> sourcePartnerCodeSet = StreamUtils.mapToSet(
                command.getSourceOrderItems(),
                CreateAllocOrderCommand.SourceOrderItem::sourcePartnerCode
        );

        return new AllocRuleMatchContext(
                allocEntryRouteContext.bizType(),
                allocEntryRouteContext.bizCode(),
                allocEntryRouteContext.initiatorPartnerCode(),
                sourcePartnerCodeSet
        );
    }

    /**
     * 从命令对象创建分账订单创建上下文
     *
     * @param command 创建分账订单命令
     * @return 创建分账订单上下文
     */
    public static CreateAllocOrderContext toCreateAllocOrderContext(CreateAllocOrderCommand command) {
        // 转换源订单项列表
        List<CreateAllocOrderContext.SourceOrderItem> sourceOrderItems = command.getSourceOrderItems().stream()
                .map(item -> new CreateAllocOrderContext.SourceOrderItem(
                        item.sourceOrderCode(),
                        item.sourcePartnerCode(),
                        item.orderAmount()
                ))
                .collect(Collectors.toList());

        return new CreateAllocOrderContext(
                command.getSourceBatchCode(),
                command.getInitiatorPartnerCode(),
                command.getCreatePartnerCode(),
                command.getAllocEntryCode(),
                command.getBizType(),
                command.getBizCode(),
                sourceOrderItems
        );
    }


    /**
     * 构建批量创建分账订单结果DTO
     *
     * @param doCommonOrderResponses Bill服务创建的订单响应列表
     * @return 批量创建分账订单结果DTO
     */
    public static DoAllocOrdersResultDto buildDoAllocOrdersResultDto(
            List<DoCommonOrderResponseDto> doCommonOrderResponses) {

        var allocOrderList = doCommonOrderResponses.stream()
                .map(response -> DoAllocOrdersResultDto.DoCommonOrderResponseItem.builder()
                        .orderId(response.getOrderId())
                        .inputDate(response.getInputDate())
                        .updateDate(response.getUpdateDate())
                        .version(response.getVersion())
                        .userCode(response.getUserCode())
                        .accountCode(response.getAccountCode())
                        .orderCode(response.getOrderCode())
                        .orderAmount(response.getOrderAmount())
                        .status(response.getStatus())
                        .chargingRuleId(response.getChargingRuleId())
                        .startDate(response.getStartDate())
                        .endDate(response.getEndDate())
                        .remark(response.getRemark())
                        .parkingSpaceId(response.getParkingSpaceId())
                        .orderType(response.getOrderType())
                        .outOrderCode(response.getOutOrderCode())
                        .rechargeCode(response.getRechargeCode())
                        .payMethod(response.getPayMethod())
                        .subPayMethod(response.getSubPayMethod())
                        .payDate(response.getPayDate())
                        .partnerCode(response.getPartnerCode())
                        .parkingLotCode(response.getParkingLotCode())
                        .parkingLotName(response.getParkingLotName())
                        .parkingLotCity(response.getParkingLotCity())
                        .parkingSpaceNumber(response.getParkingSpaceNumber())
                        .plateNumber(response.getPlateNumber())
                        .cardAmount(response.getCardAmount())
                        .cardNumber(response.getCardNumber())
                        .passRecordCode(response.getPassRecordCode())
                        .channelOrderId(response.getChannelOrderId())
                        .openId(response.getOpenId())
                        .totalAmount(response.getTotalAmount())
                        .payAmount(response.getPayAmount())
                        .reportAccount(response.getReportAccount())
                        .appId(response.getAppId())
                        .activityOrderCode(response.getActivityOrderCode())
                        .activityOrderAmount(response.getActivityOrderAmount())
                        .discountAmount(response.getDiscountAmount())
                        .parkingLotProvince(response.getParkingLotProvince())
                        .parkingLotArea(response.getParkingLotArea())
                        .discountMinute(response.getDiscountMinute())
                        .scenesType(response.getScenesType())
                        .certRemark(response.getCertRemark())
                        .mobileNumber(response.getMobileNumber())
                        .plateNumberColor(response.getPlateNumberColor())
                        .build())
                .toList();

        return DoAllocOrdersResultDto.builder()
                .allocOrders(allocOrderList)
                .build();
    }
}
