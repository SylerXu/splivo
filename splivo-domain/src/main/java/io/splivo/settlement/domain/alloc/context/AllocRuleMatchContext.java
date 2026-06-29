package io.splivo.settlement.domain.alloc.context;

import java.util.Set;

/**
 * 分账规则匹配上下文（领域层上下文）
 * <p>
 * 封装分账规则匹配场景下的所有领域数据，统一传递给领域服务，减少参数传递
 * </p>
 *
 * @param bizType 业务类型
 * @param bizCode 业务子编码
 * @param initiatorPartnerCode 分账（支付）发起方编码
 * @param sourcePartnerCodeSet 订单来源方编码集合
 * @author Cyborg
 * @since 2026/1/15 15:56
 */
public record AllocRuleMatchContext(
        Integer bizType,
        String bizCode,
        String initiatorPartnerCode,
        Set<String> sourcePartnerCodeSet
) {
}
