package io.splivo.settlement.app.rule.command;

import lombok.Builder;
import lombok.Getter;

/**
 * 启用/禁用分账规则命令（Application层输入）
 * <p>
 * 从Request转换而来，不包含框架注解，用于Application层业务处理。
 * </p>
 *
 * @author Cyborg
 * @since 2025/11/28
 */
@Getter
@Builder
public class EnableAllocRuleCommand {

    /**
     * 分组编码，用于对分账规则进行分组管理
     */
    private String groupCode;

    /**
     * 启用标志：0-禁用，1-启用
     */
    private Integer enableFlag;
}
