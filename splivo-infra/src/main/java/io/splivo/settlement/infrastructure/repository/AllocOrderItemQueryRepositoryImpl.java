package io.splivo.settlement.infrastructure.repository;

import java.time.LocalDateTime;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.splivo.settlement.common.core.PageParam;
import io.splivo.settlement.common.core.PageResult;
import io.splivo.settlement.domain.alloc.repository.AllocOrderItemQueryRepository;
import io.splivo.settlement.domain.alloc.value.AllocOrderAggregateResult;
import io.splivo.settlement.domain.alloc.value.AllocOrderItem;
import io.splivo.settlement.domain.alloc.value.PageQueryAllocOrderItemQueryResult;
import io.splivo.settlement.domain.alloc.value.QueryBySourceOrderCodesV2QueryResult;
import io.splivo.settlement.infrastructure.entity.AllocOrderItemPO;
import io.splivo.settlement.infrastructure.mapper.convert.AllocOrderDomainConverter;
import io.splivo.settlement.infrastructure.mapper.logic.query.AllocOrderItemLogicQueryMapper;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Repository;

/**
 * 分账订单明细查询仓储实现（基础设施层）
 * <p>
 * 职责：实现领域查询接口，使用MyBatis-Plus进行数据访问
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Repository
@RequiredArgsConstructor
public class AllocOrderItemQueryRepositoryImpl implements AllocOrderItemQueryRepository {

    private final AllocOrderItemLogicQueryMapper allocOrderItemLogicQueryMapper;

    @Override
    public PageResult<PageQueryAllocOrderItemQueryResult> pageQueryAllocOrderItemV2(
            String partnerCode,
            String allocPartnerCode,
            String allocOrderItemCode,
            Integer status,
            String sourcePartnerCode,
            LocalDateTime allocTimeStart,
            LocalDateTime allocTimeEnd,
            PageParam pageParam) {

        // 1. 构建MyBatis-Plus分页对象
        Page<PageQueryAllocOrderItemQueryResult> page = new Page<>(pageParam.getPageNo(), pageParam.getPageSize());

        // 2. 调用Mapper进行SQL分页查询（双维度查询：partner_code = ? OR alloc_partner_code = ?）
        var result = allocOrderItemLogicQueryMapper.selectPageAllocOrderItemV2(
                page,
                partnerCode,
                allocPartnerCode,
                allocOrderItemCode,
                status,
                sourcePartnerCode,
                allocTimeStart,
                allocTimeEnd
        );

        // 3. 转换为领域层值对象
        // 4. 构建并返回分页结果（MyBatis-Plus会自动填充total）
        return PageResult.of(result.getRecords(), result.getTotal(), pageParam);
    }

    @Override
    public AllocOrderAggregateResult selectAggregateAllocOrderItemV2(
            String partnerCode,
            String allocPartnerCode,
            String allocOrderItemCode,
            Integer status,
            String sourcePartnerCode,
            LocalDateTime allocTimeStart,
            LocalDateTime allocTimeEnd) {

        return allocOrderItemLogicQueryMapper.selectAggregateAllocOrderItemV2(
                partnerCode,
                allocPartnerCode,
                allocOrderItemCode,
                status,
                sourcePartnerCode,
                allocTimeStart,
                allocTimeEnd
        );
    }

    @Override
    public List<AllocOrderItem> queryByAllocOrderCode(String allocOrderCode) {
        // 1. 使用MyBatis-Plus查询
        List<AllocOrderItemPO> poList = allocOrderItemLogicQueryMapper.selectList(
                new LambdaQueryWrapper<AllocOrderItemPO>()
                        .eq(AllocOrderItemPO::getAllocOrderCode, allocOrderCode)
                        .orderByAsc(AllocOrderItemPO::getId)
        );

        // 2. 转换为领域层值对象
        return AllocOrderDomainConverter.INSTANCE.toDomainItems(poList);
    }

    @Override
    public PageResult<QueryBySourceOrderCodesV2QueryResult> pageQueryBySourceOrderCodesV2(
            String partnerCode,
            List<String> sourceOrderCodeList,
            Integer status,
            PageParam pageParam) {

        // 1. 构建MyBatis-Plus分页对象
        Page<QueryBySourceOrderCodesV2QueryResult> page = new Page<>(pageParam.getPageNo(), pageParam.getPageSize());

        // 2. 调用Mapper进行SQL分页查询
        var result = allocOrderItemLogicQueryMapper.selectPageBySourceOrderCodesV2(
                page,
                partnerCode,
                sourceOrderCodeList,
                status
        );

        // 3. 转换为领域层值对象
        // 4. 构建并返回分页结果（MyBatis-Plus会自动填充total）
        return PageResult.of(result.getRecords(), result.getTotal(), pageParam);
    }
}
