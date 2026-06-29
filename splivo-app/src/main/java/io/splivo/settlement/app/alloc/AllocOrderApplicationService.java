package io.splivo.settlement.app.alloc;


import io.splivo.settlement.app.alloc.assembler.AllocAppAssembler;
import io.splivo.settlement.app.alloc.client.ParkingBillClient;
import io.splivo.settlement.app.alloc.command.CreateAllocOrderCommand;
import io.splivo.settlement.app.alloc.dto.DoAllocOrdersResultDto;
import io.splivo.settlement.app.alloc.internal.AllocOrderRoutingAndCreationCoordinator;
import io.splivo.settlement.app.payment.dto.DoCommonOrderResponseDto;
import io.splivo.settlement.common.util.StreamUtils;
import io.splivo.settlement.domain.alloc.repository.AllocOrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

/**
 * 分账订单应用服务（Application层）
 * <p>
 * 职责：编排分账订单创建和下单流程，协调仓库、领域服务和外部服务
 * </p>
 *
 * @author Cyborg
 * @since 2025/11/20
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AllocOrderApplicationService {


    // ==================== 协调组件依赖 ====================
    private final AllocOrderRoutingAndCreationCoordinator routingAndCreationCoordinator;

    // ==================== 仓储依赖 ====================
    private final AllocOrderRepository allocOrderRepository;

    // ==================== 外部服务端口依赖 ====================
    private final ParkingBillClient parkingBillClient;

    /**
     * 批量创建分账订单并下单
     *
     * @param command 创建分账订单命令
     * @param plateNumber 车牌号
     * @return 批量创建分账订单结果DTO
     */
    public DoAllocOrdersResultDto doAllocOrders(
            CreateAllocOrderCommand command,
            String plateNumber) {

        // 步骤1-5：执行分账订单路由和创建流程（通过协调器统一处理）
        var allocOrderDataResult = routingAndCreationCoordinator.execute(command);

        // 步骤6：构建批量创建通用订单的请求列表
        // 步骤7：批量调用Bill服务创建通用订单
        var doCommonOrderResponses = parkingBillClient.createCommonOrderList(allocOrderDataResult.getAllocOrders(),
                command.getSourceBatchCode(),
                plateNumber
        );

        // 步骤8：建立分账订单号与外部订单号的映射关系，并批量更新到数据库
        var allocOrderCodeToOutOrderCodeMap = StreamUtils.toMap(
                doCommonOrderResponses,
                DoCommonOrderResponseDto::getOutOrderCode,
                DoCommonOrderResponseDto::getOrderCode
        );
        allocOrderRepository.batchUpdateOutOrderCode(allocOrderCodeToOutOrderCodeMap);

        // 步骤9：构建并返回批量创建分账订单的结果DTO
        return AllocAppAssembler.buildDoAllocOrdersResultDto(doCommonOrderResponses);
    }
}

