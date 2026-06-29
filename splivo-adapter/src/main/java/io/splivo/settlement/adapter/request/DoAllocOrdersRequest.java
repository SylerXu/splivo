package io.splivo.settlement.adapter.request;

import java.math.BigDecimal;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 批量创建分账订单并下单请求
 *
 * <p>用于批量创建分账订单，并调用Bill服务创建订单。</p>
 *
 * <p>业务流程：</p>
 * <ol>
 *   <li>创建分账订单（根据分账规则拆分订单金额）</li>
 *   <li>调用Bill服务doCommonOrderList批量创建订单</li>
 *   <li>返回Bill服务的订单信息列表</li>
 * </ol>
 *
 * @author Cyborg
 * @since 2025/11/11 14:45
 */
@Data
@Schema(description = "批量创建分账订单并下单请求")
public class DoAllocOrdersRequest {


    /**
     * 订单来源的批次编号
     */
    @NotBlank(message = "批次编号不能为空")
    @Schema(description = "订单来源的批次编号", example = "BATCH_20250718001", requiredMode = Schema.RequiredMode.REQUIRED)
    private String sourceBatchCode;

    /**
     * 支付发起方编码
     */
    @Schema(description = "支付发起方编码", example = "ALIPAY", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String initiatorPartnerCode;

    /**
     * 创建方编码
     */
    @Schema(description = "创建方编码", example = "CREATE_PARTNER_001", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String createPartnerCode;

    /**
     * 分账入口编码
     */
    @Schema(description = "分账入口编码，如 PARK、ETC、MP、MINI_APP、SMS、API", example = "MP", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String allocEntryCode;

    /**
     * 业务类型
     */
    @NotNull(message = "业务类型不能为空")
    @Schema(description = "业务类型：1-联合追缴", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer bizType;

    /**
     * 业务编码
     */
    @NotBlank(message = "业务编码不能为空")
    @Schema(description = "业务编码", example = "WL_JOINT_RECOVERY_20251020", requiredMode = Schema.RequiredMode.REQUIRED)
    private String bizCode;


    /**
     * 车牌号
     */
    @Schema(description = "车牌号", example = "京A12345")
    private String plateNumber;


    /**
     * 分账订单创建项列表
     */
    @NotEmpty(message = "分账订单创建项列表不能为空")
    @Valid
    @Schema(description = "分账订单创建项列表", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<OrderItem> orderItemList;

    /**
     * 分账订单创建项
     */
    @Data
    @Accessors(chain = true)
    @Schema(description = "分账订单创建项")
    public static class OrderItem {

        /**
         * 订单来源方订单编号
         */
        @NotBlank(message = "订单编号不能为空")
        @Schema(description = "订单来源方订单编号", example = "ORDER_001_20250718143001", requiredMode = Schema.RequiredMode.REQUIRED)
        private String sourceOrderCode;

        /**
         * 源订单来源号（sourcePartnerCode）
         */
        @NotBlank(message = "源订单来源号不能为空")
        @Schema(description = "源订单来源号", example = "MWPARK_APP", requiredMode = Schema.RequiredMode.REQUIRED)
        private String sourcePartnerCode;


        /**
         * 订单金额
         */
        @NotNull(message = "订单金额不能为空")
        @Positive(message = "订单金额必须大于0")
        @Schema(description = "订单金额，单位：元", example = "10000.00", requiredMode = Schema.RequiredMode.REQUIRED)
        private BigDecimal orderAmount;
    }
}
