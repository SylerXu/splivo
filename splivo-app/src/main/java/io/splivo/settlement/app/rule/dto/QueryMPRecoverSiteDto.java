package io.splivo.settlement.app.rule.dto;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

/**
 * 查询MP追缴站点DTO（Application层输出）
 * <p>
 * 用于Application层返回查询结果，后续转换为VO
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/28
 */
@Data
@Builder
public class QueryMPRecoverSiteDto {

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 用户触达入口编码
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
     * 路由扩展信息
     */
    private String routeExt;

    /**
     * 创建时间
     */
    private LocalDateTime inputDate;

    /**
     * 更新时间
     */
    private LocalDateTime updateDate;
}
