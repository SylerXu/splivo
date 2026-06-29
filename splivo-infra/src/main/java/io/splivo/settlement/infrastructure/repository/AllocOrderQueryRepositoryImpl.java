package io.splivo.settlement.infrastructure.repository;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.splivo.settlement.common.core.PageParam;
import io.splivo.settlement.common.core.PageResult;
import io.splivo.settlement.domain.alloc.repository.AllocOrderQueryRepository;
import io.splivo.settlement.domain.alloc.value.AllocOrderAggregateResult;
import io.splivo.settlement.domain.alloc.value.PageQueryAllocOrderQueryResult;
import io.splivo.settlement.infrastructure.assembler.AllocOrderQueryInfraAssembler;
import io.splivo.settlement.infrastructure.dto.query.PageQueryAllocOrderInfraRow;
import io.splivo.settlement.infrastructure.mapper.logic.query.AllocOrderLogicQueryMapper;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Repository;

/**
 * 分账订单查询仓储实现（基础设施层）
 * <p>
 * 职责：实现领域查询接口，使用MyBatis-Plus进行数据访问
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Repository
@RequiredArgsConstructor
public class AllocOrderQueryRepositoryImpl implements AllocOrderQueryRepository {

    private final AllocOrderLogicQueryMapper allocOrderLogicQueryMapper;

    @Override
    public PageResult<PageQueryAllocOrderQueryResult> pageQueryAllocOrderV2(
            String partnerCode,
            String allocPartnerCode,
            String allocOrderCode,
            Integer status,
            LocalDateTime allocTimeStart,
            LocalDateTime allocTimeEnd,
            PageParam pageParam) {

        // 1. 构建MyBatis-Plus分页对象
        Page<PageQueryAllocOrderInfraRow> page = new Page<>(pageParam.getPageNo(), pageParam.getPageSize());

        // 2. 调用Mapper进行SQL分页查询（双维度查询：partner_code = ? OR alloc_partner_code = ?）
        var result = allocOrderLogicQueryMapper.selectPageAllocOrderV2(
                page,
                partnerCode,
                allocPartnerCode,
                allocOrderCode,
                status,
                allocTimeStart,
                allocTimeEnd
        );

        // 3. 转换为领域层值对象（使用Assembler处理remark JSON解析等业务逻辑）
        var domainResults = AllocOrderQueryInfraAssembler.buildDomainValue(result.getRecords());

        // 4. 构建并返回分页结果（MyBatis-Plus会自动填充total）
        return PageResult.of(domainResults, result.getTotal(), pageParam);
    }

    @Override
    public AllocOrderAggregateResult selectAggregateAllocOrderV2(
            String partnerCode,
            String allocPartnerCode,
            String allocOrderCode,
            Integer status,
            LocalDateTime allocTimeStart,
            LocalDateTime allocTimeEnd) {

        return allocOrderLogicQueryMapper.selectAggregateAllocOrderV2(
                partnerCode,
                allocPartnerCode,
                allocOrderCode,
                status,
                allocTimeStart,
                allocTimeEnd
        );
    }
}
