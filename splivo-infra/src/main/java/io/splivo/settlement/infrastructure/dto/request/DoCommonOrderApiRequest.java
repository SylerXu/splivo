package io.splivo.settlement.infrastructure.dto.request;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * 单笔下单请求（分账订单V2）
 *
 * @author Cyborg
 * @since 2025/10/22
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class DoCommonOrderApiRequest {

    /**
     * 用户编码
     */
    private String userCode;

    /**
     * 账户编码
     */
    private String accountCode;

    /**
     * 车牌号
     */
    private String plateNumber;

    /**
     * 订单金额
     */
    private BigDecimal orderAmount;

    /**
     * 合作方编码
     */
    private String partnerCode;

    /**
     * 订单类型
     */
    private String orderType;

    /**
     * 备注
     */
    private String remark;

    /**
     * 场景类型
     */
    private String scenesType;

    /**
     * 支付方式
     */
    private String payMethod;

    /**
     * 子支付方式
     */
    private String subPayMethod;

    /**
     * 总金额
     */
    private BigDecimal totalAmount;

    /**
     * 用户微信 openId
     */
    private String openId;

    private String outOrderCode;

}