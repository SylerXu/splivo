package io.splivo.settlement.infrastructure.repository;

import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import io.splivo.settlement.app.payment.command.UpdateAllocOrderMerchantCommand;
import io.splivo.settlement.app.payment.dto.AllocOrderDto;
import io.splivo.settlement.app.payment.repository.PaymentCallbackOrderRepository;
import io.splivo.settlement.common.enums.AllocOrderItemStatusEnum;
import io.splivo.settlement.common.enums.AllocOrderStatusEnum;
import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.error.AllocFlowErrorCodeEnum;
import io.splivo.settlement.infrastructure.assembler.PaymentCallbackAssembler;
import io.splivo.settlement.infrastructure.entity.AllocOrderItemPO;
import io.splivo.settlement.infrastructure.entity.AllocOrderPO;
import io.splivo.settlement.infrastructure.mapper.logic.command.AllocOrderItemLogicCommandMapper;
import io.splivo.settlement.infrastructure.mapper.logic.command.AllocOrderLogicCommandMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

/**
 * @author Cyborg
 * @since 2026/1/23 18:06
 */
@Slf4j
@Component
@Repository
@RequiredArgsConstructor
public class PaymentCallbackOrderRepositoryImpl implements PaymentCallbackOrderRepository {

    private final AllocOrderLogicCommandMapper allocOrderLogicCommandMapper;

    private final AllocOrderItemLogicCommandMapper allocOrderItemLogicCommandMapper;

    @Override
    public List<AllocOrderDto> findByOutOrderCodeAndStatus(String outOrderCode, Integer status) {
        var allocOrders = allocOrderLogicCommandMapper.selectList(new LambdaQueryWrapper<AllocOrderPO>()
                .eq(AllocOrderPO::getOutOrderCode, outOrderCode)
                .eq(AllocOrderPO::getStatus, status)
        );
        return PaymentCallbackAssembler.INSTANCE.toDtoList(allocOrders);
    }

    @Override
    public void updateWithMerchantInfo(UpdateAllocOrderMerchantCommand command) {
        LambdaUpdateWrapper<AllocOrderPO> updateWrapper = new LambdaUpdateWrapper<AllocOrderPO>()
                .eq(AllocOrderPO::getId, command.getId())
                .set(AllocOrderPO::getAcquiredMerchantCode, command.getAcquiredMerchantCode())
                .set(AllocOrderPO::getStatus, AllocOrderStatusEnum.COMPLETED.getStatusCode())
                .set(AllocOrderPO::getRechargeCode, command.getRechargeCode())
                .set(AllocOrderPO::getChannelOrderId, command.getChannelOrderId())
                .set(AllocOrderPO::getChannelOrderDate, command.getChannelOrderDate())
                .set(AllocOrderPO::getRemark, command.getRemark());

        int updateResult = allocOrderLogicCommandMapper.update(updateWrapper);
        if (updateResult <= 0) {
            log.error("更新分账订单失败 | allocOrderCode={}", command.getAllocOrderCode());
            throw new BizException(AllocFlowErrorCodeEnum.ALLOC_ORDER_UPDATE_FAILED);
        }
    }

    @Override
    public void updateItemsWithMerchantInfo(String allocOrderCode, String acquiredMerchantCode, String acquiredMerchantName, Integer status, String remark) {

        var updateWrapper = new LambdaUpdateWrapper<AllocOrderItemPO>()
                .eq(AllocOrderItemPO::getAllocOrderCode, allocOrderCode)
                .set(AllocOrderItemPO::getAcquiredMerchantCode, acquiredMerchantCode)
                .set(AllocOrderItemPO::getAcquiredMerchantName, acquiredMerchantName)
                .set(AllocOrderItemPO::getStatus, AllocOrderItemStatusEnum.PAID.getStatusCode())
                .set(AllocOrderItemPO::getRemark, remark);

        var updateResult = allocOrderItemLogicCommandMapper.update(updateWrapper);
        if (updateResult <= 0) {
            log.error("更新分账明细失败 | allocOrderCode={}", allocOrderCode);
            throw new BizException(AllocFlowErrorCodeEnum.ALLOC_ORDER_ITEM_UPDATE_FAILED);
        }
    }
}
