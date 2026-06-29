package io.splivo.settlement.app.refund;

import java.util.ArrayList;
import java.util.List;

import io.splivo.settlement.app.alloc.dto.PageQueryAllocRefundDto;
import io.splivo.settlement.app.alloc.dto.PageQueryAllocRefundQueryDto;
import io.splivo.settlement.app.alloc.dto.QuerySourceOrderAllocRefundDto;
import io.splivo.settlement.common.core.PageResult;
import io.splivo.settlement.domain.alloc.bo.SourceOrderAllocRefundBo;
import io.splivo.settlement.domain.alloc.repository.AllocRefundQueryRepository;
import io.splivo.settlement.domain.alloc.service.AllocRefundQueryDomainService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

/**
 * 分账退款查询应用服务
 * <p>
 * 职责：处理分账退款的查询操作，协调领域层完成业务逻辑
 * </p>
 *
 * @author Cyborg
 * @since 2025/10/28
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AllocRefundQueryApplicationService {

    private final AllocRefundQueryRepository allocRefundQueryRepository;

    private final AllocRefundQueryDomainService allocRefundQueryDomainService;

    /**
     * 查询源订单分账退款信息
     * <p>
     * 根据源订单编码查询所有已支付分账明细的退款统计信息
     * </p>
     *
     * @param sourceOrderCode 源订单编码
     * @return 分账明细退款信息列表
     */
    public List<QuerySourceOrderAllocRefundDto> querySourceOrderAllocRefund(String sourceOrderCode) {
        // 1. 查询源订单下所有已支付的分账明细（基础设施层返回原始数据）
        var allocOrderItems = allocRefundQueryRepository.queryPaidAllocOrderItems(sourceOrderCode);

        // 2. 为每个分账明细构建退款统计信息（领域服务处理业务逻辑）
        var bos = new ArrayList<SourceOrderAllocRefundBo>();
        for (var item : allocOrderItems) {
            // 查询该明细下的所有退款记录
            var refunds = allocRefundQueryRepository.queryRefundsByItemCode(item.getAllocOrderItemCode());
            // 调用领域服务构建退款统计（业务逻辑在领域层）
            var statistics = allocRefundQueryDomainService.buildRefundStatistics(item, refunds);
            bos.add(statistics);
        }

        // 3. 转换为DTO
        return QuerySourceOrderAllocRefundDto.fromList(bos);
    }

    /**
     * 分页查询分账退款记录
     * <p>
     * 根据公司编码和分账伙伴编码查询退款记录，支持按退款编码和时间范围过滤
     * </p>
     *
     * @param queryDto 查询参数DTO
     * @return 分页查询结果
     */
    public PageResult<PageQueryAllocRefundDto> pageQueryAllocRefund(PageQueryAllocRefundQueryDto queryDto) {
        // 1. 调用Repository查询（返回领域值对象，不含业务逻辑）
        var domainPageResult = allocRefundQueryRepository.pageQueryAllocRefund(
                queryDto.getPartnerCode(),
                queryDto.getAllocPartnerCode(),
                queryDto.getAllocRefundCode(),
                queryDto.getAllocRefundTimeStart(),
                queryDto.getAllocRefundTimeEnd(),
                queryDto.getPageParam()
        );

        // 2. 调用领域服务转换为业务对象（处理业务逻辑：枚举转换等）
        var bos = allocRefundQueryDomainService.toQueryBos(domainPageResult.getRecords());

        // 3. 转换为DTO
        var dtos = PageQueryAllocRefundDto.fromList(bos);

        // 4. 构建应用层分页结果
        return PageResult.of(dtos, domainPageResult.getTotal(), queryDto.getPageParam());
    }
}
