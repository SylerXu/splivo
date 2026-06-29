package io.splivo.settlement.domain.alloc.repository;

import io.splivo.settlement.domain.alloc.context.AddAllocEntryRouteContext;
import io.splivo.settlement.domain.alloc.value.AllocEntryRouteResult;


/**
 * 分账入口路由仓库接口（领域层定义）
 * <p>
 * 职责：提供分账入口路由的数据访问能力，不依赖具体实现
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/28
 */
public interface AllocEntryRouteRepository {

    /**
     * 根据入口路由唯一键查询分账入口路由（查询操作）
     * <p>
     * 根据唯一索引维度（entry_code, create_partner_code, biz_type, biz_code）查询分账入口路由
     * 返回Result，隔离数据库实体变更的影响
     * </p>
     *
     * @param entryCode 用户触达入口编码
     * @param createPartnerCode 规则归属方/平台方编码（对应数据库字段 create_partner_code）
     * @param bizType 业务类型
     * @param bizCode 业务子编码
     * @return 分账入口路由结果，如果不存在返回null
     */
    AllocEntryRouteResult findByEntryRouteUniqueKey(String entryCode, String createPartnerCode, Integer bizType, String bizCode);

    /**
     * 保存分账入口路由（新增操作）
     *
     * @param command 分账入口路由实体
     * @return 保存成功返回true，否则返回false
     */
    boolean save(AddAllocEntryRouteContext command);

    /**
     * 根据唯一键删除分账入口路由（逻辑删除）
     *
     * @param entryCode 用户触达入口编码
     * @param createPartnerCode 规则创建方/平台方编码
     * @param bizType 业务类型
     * @param bizCode 业务子编码
     * @return 删除成功返回true，否则返回false
     */
    boolean deleteByUniqueKey(String entryCode, String createPartnerCode, Integer bizType, String bizCode);
}
