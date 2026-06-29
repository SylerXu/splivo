package io.splivo.settlement.adapter.facade.assembler;

import io.splivo.settlement.adapter.request.DoAllocOrdersRequest;
import io.splivo.settlement.adapter.response.DoAllocOrdersResponse;
import io.splivo.settlement.app.alloc.command.CreateAllocOrderCommand;
import io.splivo.settlement.app.alloc.dto.DoAllocOrdersResultDto;

/**
 * 分账订单组装器（Facade层）
 * <p>
 * 职责：负责Request→Command、DTO→Response的转换（防腐层职责）
 * </p>
 *
 * @author Cyborg
 * @since 2025/11/20
 */
public final class AllocOrderAssembler {

    private AllocOrderAssembler() {
        // 工具类，禁止实例化
    }


    /**
     * 将Request转换为Command
     *
     * @param request 批量创建分账订单并下单请求
     * @return 创建分账订单命令
     */
    public static CreateAllocOrderCommand toCommand(DoAllocOrdersRequest request) {
        var items = request.getOrderItemList().stream()
                .map(item -> new CreateAllocOrderCommand.SourceOrderItem(
                        item.getSourceOrderCode(),
                        item.getSourcePartnerCode(),
                        item.getOrderAmount()
                ))
                .toList();

        return new CreateAllocOrderCommand(
                request.getSourceBatchCode(),
                request.getInitiatorPartnerCode(),
                request.getCreatePartnerCode(),
                request.getAllocEntryCode(),
                request.getBizType(),
                request.getBizCode(),
                items
        );
    }


    /**
     * 将DTO转换为Response
     *
     * @param dto 批量创建分账订单并下单结果DTO
     * @return 批量创建分账订单并下单响应
     */
    public static DoAllocOrdersResponse toResponse(DoAllocOrdersResultDto dto) {
        var allocOrderList = dto.getAllocOrders().stream()
                .map(item -> new DoAllocOrdersResponse.DoAllocOrdersResponseItem(
                        item.getOrderId(),
                        item.getInputDate(),
                        item.getUpdateDate(),
                        item.getVersion(),
                        item.getUserCode(),
                        item.getAccountCode(),
                        item.getOrderCode(),
                        item.getOrderAmount(),
                        item.getStatus(),
                        item.getChargingRuleId(),
                        item.getStartDate(),
                        item.getEndDate(),
                        item.getRemark(),
                        item.getParkingSpaceId(),
                        item.getOrderType(),
                        item.getOutOrderCode(),
                        item.getRechargeCode(),
                        item.getPayMethod(),
                        item.getSubPayMethod(),
                        item.getPayDate(),
                        item.getPartnerCode(),
                        item.getParkingLotCode(),
                        item.getParkingLotName(),
                        item.getParkingLotCity(),
                        item.getParkingSpaceNumber(),
                        item.getPlateNumber(),
                        item.getCardAmount(),
                        item.getCardNumber(),
                        item.getPassRecordCode(),
                        item.getChannelOrderId(),
                        item.getOpenId(),
                        item.getTotalAmount(),
                        item.getPayAmount(),
                        item.getReportAccount(),
                        item.getAppId(),
                        item.getActivityOrderCode(),
                        item.getActivityOrderAmount(),
                        item.getDiscountAmount(),
                        item.getParkingLotProvince(),
                        item.getParkingLotArea(),
                        item.getDiscountMinute(),
                        item.getScenesType(),
                        item.getCertRemark(),
                        item.getMobileNumber(),
                        item.getPlateNumberColor()
                ))
                .toList();

        return new DoAllocOrdersResponse(allocOrderList);
    }
}