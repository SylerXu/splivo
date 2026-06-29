package io.splivo.settlement.adapter.facade;

import io.splivo.settlement.adapter.request.AddAllocEntryRouteRequest;
import io.splivo.settlement.adapter.request.DeleteAllocEntryRouteRequest;
import io.splivo.settlement.common.exception.BizException;

/**
 * 分账入口路由命令门面接口
 * <p>
 * 专门处理分账入口路由的命令操作（增、删）
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/28
 */
public interface AllocEntryRouteCommandFacade {

    /**
     * 新增分账入口路由
     *
     * <p>业务流程：</p>
     * <ol>
     *   <li>校验entry_code枚举值</li>
     *   <li>检查是否已存在</li>
     *   <li>保存到数据库</li>
     *   <li>清空本地缓存</li>
     * </ol>
     *
     * @param request 新增分账入口路由请求
     * @throws BizException 当业务处理失败时抛出
     * @since 2026/1/28
     */
    void addAllocEntryRoute(AddAllocEntryRouteRequest request);

    /**
     * 删除分账入口路由
     *
     * <p>业务流程：</p>
     * <ol>
     *   <li>校验entry_code枚举值</li>
     *   <li>检查是否存在</li>
     *   <li>逻辑删除</li>
     *   <li>清空本地缓存</li>
     * </ol>
     *
     * @param request 删除分账入口路由请求
     * @throws BizException 当业务处理失败时抛出
     * @since 2026/1/28
     */
    void deleteAllocEntryRoute(DeleteAllocEntryRouteRequest request);
}
