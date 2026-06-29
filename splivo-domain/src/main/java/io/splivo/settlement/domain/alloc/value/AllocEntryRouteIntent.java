package io.splivo.settlement.domain.alloc.value;

import java.util.Objects;

import io.splivo.settlement.common.exception.IllegalArgsException;
import org.apache.commons.lang3.StringUtils;

import org.springframework.lang.Nullable;

/**
 * 分账入口路由意图（领域层）
 * <p>
 * 封装路由所需的参数，从应用层的命令对象转换而来
 * </p>
 *
 * @param initiatorPartnerCode 分账发起方编码（可能为null）
 * @param createPartnerCode 创建方编码（可能为null）
 * @param allocEntryCode 分账入口编码（可能为null）
 * @param bizType 业务类型
 * @param bizCode 业务编码
 * @author Cyborg
 * @since 2026/1/15
 */
public record AllocEntryRouteIntent(
        @Nullable String initiatorPartnerCode,
        @Nullable String createPartnerCode,
        @Nullable String allocEntryCode,
        Integer bizType,
        String bizCode
) {

    public AllocEntryRouteIntent {
        // 校验 bizType 和 bizCode 非空
        if (Objects.isNull(bizType)) {
            throw new IllegalArgsException("bizType 不能为空");
        }
        if (StringUtils.isBlank(bizCode)) {
            throw new IllegalArgsException("bizCode 不能为空");
        }

        // 校验 initiatorPartnerCode 与 createPartnerCode / allocEntryCode 的组合规则
        boolean initiatorNotEmpty = StringUtils.isNotBlank(initiatorPartnerCode);
        boolean createAndAllocNotEmpty = StringUtils.isNotBlank(createPartnerCode) && StringUtils.isNotBlank(allocEntryCode);

        if (!initiatorNotEmpty && !createAndAllocNotEmpty) {
            throw new IllegalArgsException("""
                    AllocEntryRouteIntent 字段约束校验失败，必须满足业务规则之一：
                      1) initiatorPartnerCode 非空；或
                      2) createPartnerCode 与 allocEntryCode 均非空
                    当前值：
                      initiatorPartnerCode=%s
                      createPartnerCode=%s
                      allocEntryCode=%s
                    """.formatted(
                    initiatorPartnerCode, createPartnerCode, allocEntryCode
            ));
        }
    }
}
