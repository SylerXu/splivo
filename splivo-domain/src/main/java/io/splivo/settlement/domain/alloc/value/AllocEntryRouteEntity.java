package io.splivo.settlement.domain.alloc.value;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 分账入口路由领域实体
 * <p>
 * 用于封装分账入口路由的领域数据，不依赖基础设施层
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/28
 */
@Data
@Accessors(chain = true)
public class AllocEntryRouteEntity {

    /**
     * 用户触达入口编码，如 PARK、ETC、MP、MINI_APP、SMS、API
     */
    private String entryCode;

    /**
     * 规则归属方/平台方编码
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
     * 支付发起主体编码
     */
    private String initiatorPartnerCode;

    /**
     * 支付发起主体名称
     */
    private String initiatorPartnerName;

    /**
     * 路由扩展信息（灰度、条件、标签等）(JSON格式)
     */
    private String routeExt;
}
