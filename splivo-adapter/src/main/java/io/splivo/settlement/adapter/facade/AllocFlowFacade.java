package io.splivo.settlement.adapter.facade;

import io.splivo.settlement.adapter.request.AllocOrderCreateAndPayRequestV2;
import io.splivo.settlement.adapter.request.DoAllocOrdersRequest;
import io.splivo.settlement.adapter.response.AllocOrderCreateAndPayResponseV2;
import io.splivo.settlement.adapter.response.DoAllocOrdersResponse;

/**
 * 分账流程门面接口
 * 协调多个Service完成完整的分账业务流程
 *
 * @author Cyborg
 * @since 2025/01/01
 */
public interface AllocFlowFacade {
    /**
     * 创建分账订单并支付V2（支持动态支付方式选择）
     * <p>
     * 业务流程：
     * 1. 领域服务创建分账订单聚合，工厂拆分明细并聚合
     * 2. 根据allocPayType动态选择支付方式：
     *    - SINGLE_RECHARGE_PAY: 单笔支付流程
     *    - MULTI_RECHARGE_PAY: 批量支付流程（暂未实现）
     * 3. 单笔支付流程：
     *    - 按acquired_partner_code合并金额
     *    - 调用bill服务doCommonOrder下单
     *    - 回填outOrderCode
     *    - 查询支付渠道
     *    - 调用doOrderPay发起支付
     * 4. 返回支付结果
     *
     * @param request 分账订单创建和支付请求V2
     * @return 分账订单创建和支付响应V2
     * @since 2025/10/22
     */
    AllocOrderCreateAndPayResponseV2 createAndPayAllocOrderV2(AllocOrderCreateAndPayRequestV2 request);

    /**
     * 批量创建分账订单并调用Bill服务下单
     * <p>
     * 业务流程：
     * 1. 查询分账规则
     * 2. 领域服务创建分账订单聚合，工厂拆分明细并聚合
     * 3. 保存分账订单和明细
     * 4. 构建DoCommonOrderRequest列表
     * 5. 调用BillIntegrationService.doCommonOrderList批量创建Bill订单
     * 6. 返回Bill服务的订单信息列表
     *
     * @param request 批量创建分账订单并下单请求
     * @return 批量创建分账订单并下单响应
     * @since 2025/11/11
     */
    DoAllocOrdersResponse doAllocOrders(DoAllocOrdersRequest request);
}
