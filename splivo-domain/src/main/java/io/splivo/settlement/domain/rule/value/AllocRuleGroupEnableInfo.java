package io.splivo.settlement.domain.rule.value;

import io.splivo.settlement.common.enums.EnableFlagEnum;
import io.splivo.settlement.common.util.UUIDUtils;

/**
 * 分账规则分组信息查询结果（基础设施层查询结果）
 * <p>
 * 用于查询已存在的分组编码和启用标志，用于判断是首次添加还是增量添加
 * </p>
 *
 * @param groupCode 分组编码，如果不存在则返回null
 * @param enableFlag 启用标志，如果不存在则返回null
 * @author Cyborg
 * @since 2025/11/28
 */
public record AllocRuleGroupEnableInfo(
        String groupCode,
        Integer enableFlag
) {

    private static final AllocRuleGroupEnableInfo EMPTY = new AllocRuleGroupEnableInfo(null, null);

    /**
     * 首次添加时使用，表示不存在已有分组信息
     */
    public static AllocRuleGroupEnableInfo empty() {
        return EMPTY;
    }

    /**
     * 获取有效的 groupCode：已存在则复用，否则生成新的
     */
    public String resolveGroupCode() {
        return groupCode != null ? groupCode : UUIDUtils.createByTimestamp();
    }

    /**
     * 获取有效的 enableFlag：已存在则复用，否则默认禁用
     */
    public Integer resolveEnableFlag() {
        return enableFlag != null ? enableFlag : EnableFlagEnum.DISABLED.getCode();
    }
}