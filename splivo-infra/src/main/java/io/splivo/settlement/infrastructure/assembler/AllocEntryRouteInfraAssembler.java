package io.splivo.settlement.infrastructure.assembler;

import io.splivo.settlement.domain.alloc.context.AllocEntryRouteContext;
import io.splivo.settlement.domain.alloc.value.AllocEntryRouteResult;
import io.splivo.settlement.infrastructure.cache.route.AllocEntryRouteCacheDimension;
import io.splivo.settlement.infrastructure.entity.AllocEntryRoutePO;

/**
 * 分账入口路由查询结果组装器（基础设施层）
 * <p>
 * 职责：负责路由上下文到缓存维度的转换、PO到Result的转换
 * </p>
 *
 * @author Cyborg
 * @since 2026-01-15
 */
public final class AllocEntryRouteInfraAssembler {

    private AllocEntryRouteInfraAssembler() {
        // 工具类，禁止实例化
    }

    /**
     * 将PO转换为Result（基础设施层到领域层）
     *
     * @param po 数据库持久化对象
     * @return Result对象，如果输入为null则返回null
     */
    public static AllocEntryRouteResult toResult(AllocEntryRoutePO po) {
        if (po == null) {
            return null;
        }

        return new AllocEntryRouteResult()
                .setId(po.getId())
                .setInputDate(po.getInputDate())
                .setUpdateDate(po.getUpdateDate())
                .setEntryCode(po.getEntryCode())
                .setCreatePartnerCode(po.getCreatePartnerCode())
                .setBizType(po.getBizType())
                .setBizCode(po.getBizCode())
                .setInitiatorPartnerCode(po.getInitiatorPartnerCode())
                .setInitiatorPartnerName(po.getInitiatorPartnerName())
                .setDeleteFlag(po.getDeleteFlag())
                .setRouteExt(po.getRouteExt());
    }

    /**
     * 从分账入口路由上下文中提取缓存维度
     * <p>
     * 根据上下文中的入口编码、创建方编码、业务类型和业务编码构建缓存维度
     *
     * @param context 分账入口路由上下文
     * @return 缓存维度
     */
    public static AllocEntryRouteCacheDimension toCacheDimension(AllocEntryRouteContext context) {
        return new AllocEntryRouteCacheDimension(
                context.entryCode(),
                context.createPartnerCode(),
                context.bizType(),
                context.bizCode());
    }

    /**
     * 从分账入口路由实体中提取缓存维度
     * <p>
     * 根据实体中的入口编码、创建方编码、业务类型和业务编码构建缓存维度
     *
     * @param entity 分账入口路由实体
     * @return 缓存维度
     */
    public static AllocEntryRouteCacheDimension toCacheDimension(AllocEntryRoutePO entity) {
        return new AllocEntryRouteCacheDimension(
                entity.getEntryCode(),
                entity.getCreatePartnerCode(),
                entity.getBizType(),
                entity.getBizCode());
    }
}