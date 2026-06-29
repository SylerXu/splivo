package io.splivo.settlement.app.rule.command;

import com.google.common.base.Strings;
import io.splivo.settlement.common.enums.AllocEntryRouteEntryCodeEnum;
import io.splivo.settlement.common.exception.CustomMessageBizException;
import lombok.Builder;
import lombok.Getter;

/**
 * 新增分账入口路由命令（Application层输入）
 * <p>
 * 从Request转换而来，不包含框架注解，用于Application层业务处理
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/28
 */
@Getter
@Builder
public class AddAllocEntryRouteCommand {

    /**
     * 用户触达入口编码，如 PARK、ETC、MP、MINI_APP、SMS、API
     */
    private String entryCode;

    /**
     * 规则创建方/平台方编码
     */
    private String createPartnerCode;

    /**
     * 业务类型
     */
    private Integer bizType;

    /**
     * 业务子编码
     */
    private String bizCode;

    /**
     * 分账（支付）发起方编码
     */
    private String initiatorPartnerCode;

    /**
     * 分账支付发起主体名称
     */
    private String initiatorPartnerName;

    /**
     * 校验命令参数合法性
     */
    public void validate() {
        if (AllocEntryRouteEntryCodeEnum.isInvalid(entryCode)) {
            throw new CustomMessageBizException(
                    Strings.lenientFormat("entry_code无效，允许的值：%s", AllocEntryRouteEntryCodeEnum.getAllowedEntryCodes()));
        }
    }
}
