package io.splivo.settlement.adapter.facade;

import io.splivo.settlement.adapter.request.AddInitiatorAllocRuleRequest;
import io.splivo.settlement.adapter.request.DeleteInitiatorAllocRuleRequest;
import io.splivo.settlement.adapter.request.EditInitiatorAllocRuleRequest;
import io.splivo.settlement.adapter.request.EnableAllocRuleRequest;
import io.splivo.settlement.common.exception.BizException;

/**
 * 分账规则命令门面接口
 * <p>
 * 专门处理分账规则的命令操作（增、删、改）
 * </p>
 *
 * @author Cyborg
 * @since 2025/11/28
 */
public interface AllocRuleCommandFacade {

    /**
     * 新增支付发起方分账规则（增量添加）
     *
     * <p>业务流程：</p>
     * <ol>
     *   <li>按业务维度(bizType, bizCode, createPartnerCode)查询是否已存在规则</li>
     *   <li>首次新增：生成新的groupCode</li>
     *   <li>后续新增：沿用已有的groupCode</li>
     *   <li>批量保存规则</li>
     * </ol>
     *
     * @param request 新增支付发起方分账规则请求
     * @throws BizException 当业务处理失败时抛出
     * @since 2025/11/28
     */
    void addInitiatorAllocRule(AddInitiatorAllocRuleRequest request);

    /**
     * 编辑支付发起方分账规则
     *
     * <p>业务流程：</p>
     * <ol>
     *   <li>根据groupCode查询现有规则</li>
     *   <li>校验编辑请求的有效性</li>
     *   <li>归档旧规则</li>
     *   <li>创建新规则</li>
     * </ol>
     *
     * @param request 编辑支付发起方分账规则请求
     * @throws BizException 当业务处理失败时抛出
     * @since 2025/11/28
     */
    void editInitiatorAllocRule(EditInitiatorAllocRuleRequest request);

    /**
     * 删除支付发起方分账规则
     *
     * <p>业务流程：</p>
     * <ol>
     *   <li>根据groupCode和initiatorPartnerCode逻辑删除规则</li>
     * </ol>
     *
     * @param request 删除支付发起方分账规则请求
     * @throws BizException 当业务处理失败时抛出
     * @since 2025/11/28
     */
    void deleteInitiatorAllocRule(DeleteInitiatorAllocRuleRequest request);


    /**
     * 启用/禁用分账规则（完整流程）
     *
     * <p>业务流程：</p>
     * <ol>
     *   <li>根据groupCode查询分账规则，获取bizType和bizCode</li>
     *   <li>根据bizType路由到不同的外部微服务调用</li>
     *   <li>调用外部微服务更新分账功能状态</li>
     *   <li>外部服务成功后，更新本地数据库规则状态</li>
     *   <li>确保整个过程的事务一致性</li>
     * </ol>
     *
     * <p>设计特点：</p>
     * <ul>
     *   <li>先外部后内部：确保外部服务状态更新成功</li>
     *   <li>事务管理：外部服务失败时不更新本地状态</li>
     *   <li>类型路由：根据bizType调用不同微服务</li>
     *   <li>状态一致：内外部服务状态保持同步</li>
     * </ul>
     *
     * @param request 启用/禁用分账规则请求
     * @throws BizException 当业务处理失败时抛出
     */
    void enableAllocRule(EnableAllocRuleRequest request);
}