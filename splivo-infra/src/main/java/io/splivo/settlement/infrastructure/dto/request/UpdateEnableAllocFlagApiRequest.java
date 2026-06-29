package io.splivo.settlement.infrastructure.dto.request;


import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 更新启用分账标志请求
 * 用于调用Recover服务更新追缴库的分账启用状态
 *
 * @author Cyborg
 * @since 2025-01-19
 */
@Data
@Accessors(chain = true)
public class UpdateEnableAllocFlagApiRequest {

    /**
     * 追缴库ID
     */
    @NotNull(message = "追缴库ID不能为空")
    private Long id;

    /**
     * 启用分账标志：0-禁用，1-启用
     */
    @NotNull(message = "启用分账标志不能为空")
    private Integer enableAllocFlag;
} 