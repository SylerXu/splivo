package io.splivo.settlement.adapter.request;

import io.splivo.settlement.common.core.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * 分页查询分账规则列表请求
 *
 * @author Cyborg
 * @since 2025/11/27 10:56
 */
@Getter
@Setter
@Schema(description = "分页查询分账规则列表请求")
public class PageQueryAllocRuleListRequest extends PageParam {

    @Schema(description = "业务类型：1-联合追缴，2-包月", example = "1")
    private Integer bizType;

    @Schema(description = "业务编码：联合追缴的库ID或车场编号", example = "BIZ_001")
    private String bizCode;

    @Schema(description = "分账规则创建方编码", example = "CREATE_PARTNER_001")
    private String createPartnerCode;

    @Schema(description = "支付发起方编码", example = "INITIATOR_001")
    private String initiatorPartnerCode;
}