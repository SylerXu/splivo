package io.splivo.settlement.infrastructure.repository;

import java.time.LocalDateTime;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.splivo.settlement.common.core.PageParam;
import io.splivo.settlement.common.core.PageResult;
import io.splivo.settlement.common.enums.AllocOrderItemStatusEnum;
import io.splivo.settlement.domain.alloc.repository.AllocRefundQueryRepository;
import io.splivo.settlement.domain.alloc.value.AllocOrderItem;
import io.splivo.settlement.domain.alloc.value.AllocRefund;
import io.splivo.settlement.domain.alloc.value.AllocRefundQuery;
import io.splivo.settlement.infrastructure.dto.query.AllocRefundQueryRow;
import io.splivo.settlement.infrastructure.entity.AllocOrderItemPO;
import io.splivo.settlement.infrastructure.entity.AllocRefundPO;
import io.splivo.settlement.infrastructure.mapper.convert.AllocOrderDomainConverter;
import io.splivo.settlement.infrastructure.mapper.logic.command.AllocOrderItemLogicCommandMapper;
import io.splivo.settlement.infrastructure.mapper.logic.command.AllocRefundLogicCommandMapper;
import io.splivo.settlement.infrastructure.mapper.logic.query.AllocRefundLogicQueryMapper;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Repository;

/**
 * 分账退款查询仓储实现（基础设施层）
 * <p>
 * 职责：只负责数据查询和转换，不包含业务逻辑
 * </p>
 *
 * @author Cyborg
 * @since 2025/10/28
 */
@Repository
@RequiredArgsConstructor
public class AllocRefundQueryRepositoryImpl implements AllocRefundQueryRepository {

    private final AllocRefundLogicQueryMapper allocRefundLogicQueryMapper;

    private final AllocRefundLogicCommandMapper allocRefundLogicCommandMapper;

    private final AllocOrderItemLogicCommandMapper allocOrderItemLogicCommandMapper;

    @Override
    public List<AllocOrderItem> queryPaidAllocOrderItems(String sourceOrderCode) {
        // 查询源订单下所有已支付状态的分账明细
        List<AllocOrderItemPO> allocOrderItems = allocOrderItemLogicCommandMapper.selectList(
                new LambdaQueryWrapper<AllocOrderItemPO>()
                        .eq(AllocOrderItemPO::getSourceOrderCode, sourceOrderCode)
                        .eq(AllocOrderItemPO::getStatus, AllocOrderItemStatusEnum.PAID.getStatusCode())
                        .eq(AllocOrderItemPO::getDeleteFlag, 0)
        );

        // 转换为领域对象（使用已有的Converter）
        return AllocOrderDomainConverter.INSTANCE.toDomainItems(allocOrderItems);
    }

    @Override
    public List<AllocRefund> queryRefundsByItemCode(String allocOrderItemCode) {
        // 查询该明细的所有退款记录
        List<AllocRefundPO> refunds = allocRefundLogicCommandMapper.selectList(
                new LambdaQueryWrapper<AllocRefundPO>().eq(AllocRefundPO::getAllocOrderItemCode, allocOrderItemCode)
        );

        // 转换为领域对象
        return refunds.stream()
                .map(this::toAllocRefund)
                .toList();
    }

    @Override
    public PageResult<AllocRefundQuery> pageQueryAllocRefund(
            String partnerCode,
            String allocPartnerCode,
            String allocRefundCode,
            LocalDateTime allocRefundTimeStart,
            LocalDateTime allocRefundTimeEnd,
            PageParam pageParam) {

        // 1. 构建MyBatis-Plus分页对象
        Page<AllocRefundQueryRow> page = new Page<>(pageParam.getPageNo(), pageParam.getPageSize());

        // 2. 调用Mapper进行SQL分页查询
        var result = allocRefundLogicQueryMapper.selectPageAllocRefund(
                page,
                partnerCode,
                allocPartnerCode,
                allocRefundCode,
                allocRefundTimeStart,
                allocRefundTimeEnd
        );

        // 3. 转换查询结果为领域值对象
        List<AllocRefundQuery> queries = result.getRecords().stream()
                .map(this::toAllocRefundQuery)
                .toList();

        // 4. 构建并返回分页结果
        return PageResult.of(queries, result.getTotal(), pageParam);
    }

    /**
     * PO转换为领域对象
     */
    private AllocRefund toAllocRefund(AllocRefundPO po) {
        return new AllocRefund()
                .setId(po.getId())
                .setInputDate(po.getInputDate())
                .setUpdateDate(po.getUpdateDate())
                .setAllocRefundCode(po.getAllocRefundCode())
                .setAllocOrderCode(po.getAllocOrderCode())
                .setAllocOrderItemCode(po.getAllocOrderItemCode())
                .setAllocPartnerCode(po.getAllocPartnerCode())
                .setPartnerCode(po.getPartnerCode())
                .setBizType(po.getBizType())
                .setBizCode(po.getBizCode())
                .setBizName(po.getBizName())
                .setRefundDate(po.getRefundDate())
                .setRefundAmount(po.getRefundAmount())
                .setRefundStatus(po.getRefundStatus())
                .setRemark(po.getRemark());
    }

    /**
     * 查询结果转换为领域值对象
     */
    private AllocRefundQuery toAllocRefundQuery(AllocRefundQueryRow result) {
        return new AllocRefundQuery(
                result.getRefundDate(),
                result.getAllocRefundCode(),
                result.getRefundAmount(),
                result.getBizType(),
                result.getBizName(),
                result.getBizCode(),
                result.getAllocOrderCode(),
                result.getAllocOrderItemCode(),
                result.getAllocDateTime(),
                result.getAllocAmount(),
                result.getSourcePartnerCode(),
                result.getSourcePartnerName(),
                result.getSourceOrderAmount(),
                result.getAllocPartnerName()
        );
    }
}
