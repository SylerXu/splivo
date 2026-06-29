package io.splivo.settlement.domain.alloc.context;

import lombok.Builder;
import lombok.Getter;

/**
 * @author Cyborg
 * @since 2026/1/28 11:37
 */
@Getter
@Builder
public class AddAllocEntryRouteContext {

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
}
