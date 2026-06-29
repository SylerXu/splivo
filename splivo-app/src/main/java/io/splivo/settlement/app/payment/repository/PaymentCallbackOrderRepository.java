package io.splivo.settlement.app.payment.repository;

import java.util.List;

import io.splivo.settlement.app.payment.command.UpdateAllocOrderMerchantCommand;
import io.splivo.settlement.app.payment.dto.AllocOrderDto;


/**
 * 支付回调订单仓库接口（应用层定义）
 * <p>
 * 职责：提供支付回调场景下的订单数据访问能力
 * </p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
public interface PaymentCallbackOrderRepository {

    /**
     * 根据外部订单编码和状态查询分账订单列表
     * <p>
     * 用于支付回调场景，查询待处理的分账订单
     * </p>
     *
     * @param outOrderCode 外部订单编码（Bill 订单编码）
     * @param status 订单状态
     * @return 分账订单列表
     */
    List<AllocOrderDto> findByOutOrderCodeAndStatus(String outOrderCode, Integer status);

    /**
     * 更新分账订单的收款商户信息和状态
     * <p>
     * 用于支付回调场景，回填收款商户信息、充值编码、渠道订单信息等
     * </p>
     *
     * @param command 更新分账订单收款商户信息命令（包含需要更新的字段）
     */
    void updateWithMerchantInfo(UpdateAllocOrderMerchantCommand command);

    /**
     * 更新分账订单项的收款商户信息和状态
     * <p>
     * 用于支付回调场景，批量更新指定订单编码下的所有订单项
     * </p>
     *
     * @param allocOrderCode 分账订单编码
     * @param acquiredMerchantCode 收款商户编码
     * @param acquiredMerchantName 收款商户名称
     * @param status 订单项状态
     * @param remark 备注（JSON格式）
     */
    void updateItemsWithMerchantInfo(String allocOrderCode, String acquiredMerchantCode, String acquiredMerchantName, Integer status, String remark);
}
