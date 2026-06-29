package io.splivo.settlement.app.alloc.service;

import io.splivo.settlement.app.alloc.assembler.AllocOrderQueryAppAssembler;
import io.splivo.settlement.app.alloc.dto.PageQueryAllocOrderDto;
import io.splivo.settlement.app.alloc.dto.PageQueryAllocOrderQueryDto;
import io.splivo.settlement.common.core.PageResult;
import io.splivo.settlement.domain.alloc.repository.AllocOrderQueryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

/**
 * 分账订单查询应用服务
 * <p>
 * 职责：处理分账订单的查询操作，协调领域层完成数据查询
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AllocOrderQueryApplicationService {

    private final AllocOrderQueryRepository allocOrderQueryRepository;

    /**
     * 分页查询分账订单V2
     * <p>
     * 双维度查询策略：partner_code = ? OR alloc_partner_code = ?
     * </p>
     *
     * @param queryDto 查询参数DTO
     * @return 分页查询结果
     */
    public PageResult<PageQueryAllocOrderDto> pageQueryAllocOrderV2(PageQueryAllocOrderQueryDto queryDto) {
        // 调用领域Repository查询（返回领域层分页结果）
        var domainPageResult = allocOrderQueryRepository.pageQueryAllocOrderV2(
                queryDto.getPartnerCode(),
                queryDto.getAllocPartnerCode(),
                queryDto.getAllocOrderCode(),
                queryDto.getStatus(),
                queryDto.getAllocTimeStart(),
                queryDto.getAllocTimeEnd(),
                queryDto.getPageParam()
        );

        // 转换为DTO
        var dtos = AllocOrderQueryAppAssembler.toDto(domainPageResult.getRecords());

        // 构建应用层分页结果
        PageResult<PageQueryAllocOrderDto> pageResult = PageResult.of(
                dtos,
                domainPageResult.getTotal(),
                queryDto.getPageParam()
        );

        // 如果需要聚合查询，查询聚合信息
        if (Boolean.TRUE.equals(queryDto.getIsSum())) {
            var aggregateResult = allocOrderQueryRepository.selectAggregateAllocOrderV2(
                    queryDto.getPartnerCode(),
                    queryDto.getAllocPartnerCode(),
                    queryDto.getAllocOrderCode(),
                    queryDto.getStatus(),
                    queryDto.getAllocTimeStart(),
                    queryDto.getAllocTimeEnd()
            );
            pageResult.setCount(aggregateResult.getCount());
            pageResult.setTotalAmount(aggregateResult.getTotalAmount());
        }

        return pageResult;
    }
}
