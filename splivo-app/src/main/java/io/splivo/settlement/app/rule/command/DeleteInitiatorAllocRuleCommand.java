package io.splivo.settlement.app.rule.command;

import lombok.Builder;
import lombok.Getter;

/**
 * 删除支付发起方分账规则命令（Application层输入）
 * <p>
 * 从Request转换而来，不包含框架注解，用于Application层业务处理。
 * 逻辑简单，直接调用仓库接口进行逻辑删除。
 * </p>
 *
 * @author Cyborg
 * @since 2025/11/28
 */
@Getter
@Builder
public class DeleteInitiatorAllocRuleCommand {

    /**
     * 分组编码，用于对分账规则进行分组管理
     */
    private String groupCode;

    /**
     * 支付发起方编码
     */
    private String initiatorPartnerCode;
}