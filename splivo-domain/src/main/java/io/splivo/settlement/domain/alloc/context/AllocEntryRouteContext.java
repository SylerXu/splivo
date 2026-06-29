package io.splivo.settlement.domain.alloc.context;

import org.springframework.lang.Nullable;

/**
 * 分账入口路由上下文（领域层上下文）
 * <p>
 * 封装分账入口路由查询场景下的所有领域数据，统一传递给领域服务，减少参数传递
 * </p>
 *
 * @param entryCode 用户触达入口编码，如 PARK、ETC、MP、MINI_APP、SMS、API
 * @param createPartnerCode 规则创建方/平台方编码
 * @param bizType 业务类型
 * @param bizCode 业务子编码
 * @param initiatorPartnerCode 分账（支付）发起方编码
 * @author Cyborg
 * @since 2026/1/15 15:56
 */
public record AllocEntryRouteContext(
        @Nullable String entryCode,
        @Nullable String createPartnerCode,
        Integer bizType,
        String bizCode,
        @Nullable String initiatorPartnerCode
) {
    /**
     * 创建分账入口路由上下文（明确分账发起方模式）
     * <p>
     * 用于明确分账发起方模式的场景，直接使用命令中的参数构建上下文
     * </p>
     *
     * @param entryCode 用户触达入口编码，可能为null
     * @param createPartnerCode 规则创建方/平台方编码，可能为null
     * @param bizType 业务类型
     * @param bizCode 业务子编码
     * @param initiatorPartnerCode 分账（支付）发起方编码
     * @return 分账入口路由上下文
     */
    public static AllocEntryRouteContext ofExplicitInitiator(
            String entryCode,
            String createPartnerCode,
            Integer bizType,
            String bizCode,
            String initiatorPartnerCode
    ) {
        return new AllocEntryRouteContext(entryCode, createPartnerCode, bizType, bizCode, initiatorPartnerCode);
    }

    /**
     * 创建分账入口路由上下文（路由查询场景）
     * <p>
     * 用于路由查询场景，构建查询维度上下文，此时 initiatorPartnerCode 为 null（待查询）
     * </p>
     *
     * @param entryCode 用户触达入口编码
     * @param createPartnerCode 规则创建方/平台方编码
     * @param bizType 业务类型
     * @param bizCode 业务子编码
     * @return 分账入口路由上下文（用于查询）
     */
    public static AllocEntryRouteContext forEntryRouteQuery(
            String entryCode,
            String createPartnerCode,
            Integer bizType,
            String bizCode
    ) {
        return new AllocEntryRouteContext(entryCode, createPartnerCode, bizType, bizCode, null);
    }

    /**
     * 创建分账入口路由上下文（路由模式）
     * <p>
     * 用于路由模式的场景，从路由查询结果构建上下文
     * </p>
     *
     * @param entryCode 用户触达入口编码
     * @param createPartnerCode 规则创建方/平台方编码
     * @param bizType 业务类型
     * @param bizCode 业务子编码
     * @param initiatorPartnerCode 分账（支付）发起方编码
     * @return 分账入口路由上下文
     */
    public static AllocEntryRouteContext ofRoute(
            String entryCode,
            String createPartnerCode,
            Integer bizType,
            String bizCode,
            String initiatorPartnerCode
    ) {
        return new AllocEntryRouteContext(entryCode, createPartnerCode, bizType, bizCode, initiatorPartnerCode);
    }
}
