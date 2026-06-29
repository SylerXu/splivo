package io.splivo.settlement.adapter.controller;

import java.util.List;

import io.splivo.settlement.adapter.facade.AllocRuleQueryFacade;
import io.splivo.settlement.adapter.request.GroupCodeQueryRequest;
import io.splivo.settlement.adapter.request.PageQueryAllocRuleListRequest;
import io.splivo.settlement.adapter.request.QueryAllocPartnerRequest;
import io.splivo.settlement.adapter.request.QueryInitiatorAllocRuleDetailRequest;
import io.splivo.settlement.adapter.vo.PageQueryAllocRuleListVo;
import io.splivo.settlement.adapter.vo.QueryAllocPartnerVo;
import io.splivo.settlement.adapter.vo.QueryAllocRuleGroupVo;
import io.splivo.settlement.adapter.vo.QueryInitiatorAllocRuleDetailVo;
import io.splivo.settlement.common.core.PageResult;
import io.splivo.settlement.common.core.Res;
import io.splivo.settlement.common.core.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 分账规则管理控制器
 *
 * @author Cyborg
 * @since 2025/7/17 13:14
 */
@Slf4j
@RestController
@RequestMapping("/allocRule")
@RequiredArgsConstructor
@Validated
@Tag(name = "分账规则查询")
public class AllocRuleQueryController {

    private final AllocRuleQueryFacade allocRuleQueryFacade;


    /**
     * 分页查询分账规则列表
     *
     * @param request 分页查询分账规则列表请求
     * @return 分页查询结果
     */
    @PostMapping("/pageList")
    @Operation(summary = "分页查询分账规则列表")
    public Result<PageResult<PageQueryAllocRuleListVo>> pageQueryAllocRuleList(@Valid @RequestBody PageQueryAllocRuleListRequest request) {
        PageResult<PageQueryAllocRuleListVo> response = allocRuleQueryFacade.pageQueryAllocRuleList(request);
        return Res.ok(response);
    }

    /**
     * 查询分账公司
     *
     * @param request 查询分账方请求
     * @return 查询分账方响应
     */
    @PostMapping("/queryAllocPartner")
    @Operation(summary = "查询分账公司")
    public Result<List<QueryAllocPartnerVo>> queryAllocPartner(@Valid @RequestBody QueryAllocPartnerRequest request) {
        List<QueryAllocPartnerVo> response = allocRuleQueryFacade.queryAllocPartner(request);
        return Res.ok(response);
    }

    /**
     * 查询支付发起方分账规则详情
     *
     * @param request 查询支付发起方分账规则详情请求
     * @return 分账规则详情列表
     */
    @PostMapping("/queryInitiatorAllocRuleDetail")
    @Operation(summary = "查询支付发起方分账规则详情")
    public Result<List<QueryInitiatorAllocRuleDetailVo>> queryInitiatorAllocRuleDetail(
            @Valid @RequestBody QueryInitiatorAllocRuleDetailRequest request) {
        List<QueryInitiatorAllocRuleDetailVo> response = allocRuleQueryFacade.queryInitiatorAllocRuleDetail(request);
        return Res.ok(response);
    }

    /**
     * 根据分组编码查询分账规则组详情
     *
     * @param request 根据分组编码查询请求
     * @return 分账规则组VO（四层嵌套结构）
     */
    @PostMapping("/queryAllocRuleGroup")
    @Operation(summary = "根据分组编码查询分账规则组详情")
    public Result<QueryAllocRuleGroupVo> queryAllocRuleGroup(
            @Valid @RequestBody GroupCodeQueryRequest request) {
        QueryAllocRuleGroupVo response = allocRuleQueryFacade.queryAllocRuleGroup(request);
        return Res.ok(response);
    }
}