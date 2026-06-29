package io.splivo.settlement.adapter.facade;

import java.util.List;

import io.splivo.settlement.adapter.request.GroupCodeQueryRequest;
import io.splivo.settlement.adapter.request.PageQueryAllocRuleListRequest;
import io.splivo.settlement.adapter.request.QueryAllocPartnerRequest;
import io.splivo.settlement.adapter.request.QueryInitiatorAllocRuleDetailRequest;
import io.splivo.settlement.adapter.vo.PageQueryAllocRuleListVo;
import io.splivo.settlement.adapter.vo.QueryAllocPartnerVo;
import io.splivo.settlement.adapter.vo.QueryAllocRuleGroupVo;
import io.splivo.settlement.adapter.vo.QueryInitiatorAllocRuleDetailVo;
import io.splivo.settlement.common.core.PageResult;
import jakarta.validation.Valid;

/**
 * @author Cyborg
 * @since 2026/1/24 17:09
 */
public interface AllocRuleQueryFacade {

    /**
     * 分页查询分账规则列表
     *
     * @param request 分页查询分账规则列表请求
     * @return 分页查询结果
     */
    PageResult<PageQueryAllocRuleListVo> pageQueryAllocRuleList(@Valid PageQueryAllocRuleListRequest request);

    /**
     * 查询分账方
     *
     * @param request 查询分账方请求
     * @return 分账方列表
     */
    List<QueryAllocPartnerVo> queryAllocPartner(@Valid QueryAllocPartnerRequest request);

    /**
     * 查询支付发起方分账规则详情
     *
     * @param request 查询支付发起方分账规则详情请求
     * @return 分账规则详情列表
     */
    List<QueryInitiatorAllocRuleDetailVo> queryInitiatorAllocRuleDetail(@Valid QueryInitiatorAllocRuleDetailRequest request);

    /**
     * 根据分组编码查询分账规则组详情
     *
     * @param request 根据分组编码查询请求
     * @return 分账规则组VO（四层嵌套结构）
     */
    QueryAllocRuleGroupVo queryAllocRuleGroup(@Valid GroupCodeQueryRequest request);
}
