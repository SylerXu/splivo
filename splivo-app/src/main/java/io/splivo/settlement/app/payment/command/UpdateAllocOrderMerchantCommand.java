package io.splivo.settlement.app.payment.command;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Getter;

/**
 * 更新分账订单收款商户信息命令
 * <p>
 * 用于支付回调场景，封装需要更新的分账订单字段信息
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/24 10:40
 */
@Getter
@Builder
public class UpdateAllocOrderMerchantCommand {

    /**
     * 主键ID
     */
    private Long id;


    /**
     * 分账订单编号
     */
    private String allocOrderCode;

    /**
     * 收款方商户编码（业主商户账户）
     */
    private String acquiredMerchantCode;

    /**
     * 订单状态
     */
    private Integer status;

    /**
     * 渠道交易号（充值编码）
     */
    private String rechargeCode;

    /**
     * 渠道订单ID
     */
    private String channelOrderId;

    /**
     * 渠道订单日期
     */
    private LocalDateTime channelOrderDate;

    /**
     * 订单备注(JSON格式)
     */
    private String remark;

}
