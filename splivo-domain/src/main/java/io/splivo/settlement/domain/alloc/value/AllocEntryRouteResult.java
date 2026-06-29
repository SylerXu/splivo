package io.splivo.settlement.domain.alloc.value;

import java.time.LocalDateTime;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 分账入口到支付发起主体的路由表结果类
 * <p>
 * 用于 API 层返回，承载分账入口与支付发起主体之间的路由结果信息。
 * 原 Swagger/OpenAPI 注解已收敛为字段级注释，便于在领域模型与接口模型解耦后复用。
 * </p>
 *
 * @author Cyborg
 * @since 2024-01-01
 */
@Data
@Accessors(chain = true)
public class AllocEntryRouteResult {

    /**
     * 主键 ID
     * 示例：1
     */
    private Long id;

    /**
     * 创建时间
     * 示例：2024-01-01 10:00:00
     */
    private LocalDateTime inputDate;

    /**
     * 更新时间
     * 示例：2024-01-01 10:00:00
     */
    private LocalDateTime updateDate;

    /**
     * 用户触达入口编码
     * 可选值示例：PARK、ETC、MP、MINI_APP、SMS、API
     * 示例：PARK
     */
    private String entryCode;

    /**
     * 规则归属方 / 平台方编码
     * 示例：PARTNER_001
     */
    private String createPartnerCode;

    /**
     * 业务类型
     * 可选值：1、2、3
     * 示例：1
     */
    private Integer bizType;

    /**
     * 业务子编码
     * 示例：BIZ_SUB_001
     */
    private String bizCode;

    /**
     * 支付发起主体编码
     * 示例：PAY_INITIATOR_001
     */
    private String initiatorPartnerCode;

    /**
     * 支付发起主体名称
     * 示例：支付发起方A
     */
    private String initiatorPartnerName;

    /**
     * 删除标识
     * 0：正常
     * 1：已删除
     * 示例：0
     */
    private Integer deleteFlag;

    /**
     * 路由扩展信息
     * <p>
     * JSON 格式字符串，用于承载灰度、条件、标签等扩展路由能力。
     * 示例：{"gray":true,"tags":["vip"]}
     * </p>
     */
    private String routeExt;
}
