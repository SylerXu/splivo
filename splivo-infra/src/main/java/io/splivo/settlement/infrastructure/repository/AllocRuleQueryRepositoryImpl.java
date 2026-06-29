package io.splivo.settlement.infrastructure.repository;

import java.util.List;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.splivo.settlement.common.core.PageParam;
import io.splivo.settlement.common.core.PageResult;
import io.splivo.settlement.common.enums.DeleteFlagEnum;
import io.splivo.settlement.domain.alloc.value.AllocRule;
import io.splivo.settlement.domain.rule.repository.AllocRuleQueryRepository;
import io.splivo.settlement.domain.rule.value.PageQueryAllocRuleListQueryResult;
import io.splivo.settlement.domain.rule.value.QueryAllocPartnerQueryResult;
import io.splivo.settlement.domain.rule.value.QueryAllocRuleGroupQueryResult;
import io.splivo.settlement.domain.rule.value.QueryInitiatorAllocRuleDetailQueryResult;
import io.splivo.settlement.infrastructure.mapper.convert.AllocRuleDomainConverter;
import io.splivo.settlement.infrastructure.mapper.convert.AllocRuleQueryDomainConverter;
import io.splivo.settlement.infrastructure.mapper.logic.command.AllocRuleLogicCommandMapper;
import io.splivo.settlement.infrastructure.mapper.manual.query.AllocRuleManualQueryMapper;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Repository;

/**
 * 分账规则查询仓储实现（基础设施层）
 * <p>
 * 职责：实现领域查询接口，使用MyBatis-Plus进行数据访问
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/24
 */
@Repository
@RequiredArgsConstructor
public class AllocRuleQueryRepositoryImpl implements AllocRuleQueryRepository {

    private final AllocRuleManualQueryMapper allocRuleManualQueryMapper;

    private final AllocRuleLogicCommandMapper allocRuleLogicCommandMapper;

    @Override
    public PageResult<PageQueryAllocRuleListQueryResult> pageQueryAllocRuleList(
            Integer bizType,
            String bizCode,
            String createPartnerCode,
            String initiatorPartnerCode,
            Integer deleteFlag,
            PageParam pageParam) {

        // 1. 构建MyBatis-Plus分页对象
        Page<PageQueryAllocRuleListQueryResult> page = new Page<>(pageParam.getPageNo(), pageParam.getPageSize());

        // 2. 调用Mapper进行SQL分页查询（GROUP BY groupCode和initiatorPartnerCode）
        var result = allocRuleLogicCommandMapper.selectPageAllocRuleList(
                page,
                bizType,
                bizCode,
                createPartnerCode,
                initiatorPartnerCode
        );

        // 3. 转换为领域层值对象
        // 4. 构建并返回分页结果（MyBatis-Plus会自动填充total）
        return PageResult.of(result.getRecords(), result.getTotal(), pageParam);
    }

    @Override
    public List<QueryAllocPartnerQueryResult> findByPartnerCode(String partnerCode) {
        // 1. 调用Mapper查询AllocRulePO列表
        var pos = allocRuleManualQueryMapper.findByPartnerCode(partnerCode, DeleteFlagEnum.NOT_DELETED.getCode());

        // 3. 转换为领域层值对象
        return AllocRuleQueryDomainConverter.INSTANCE.toQueryAllocPartnerDomainValue(pos);
    }

    @Override
    public List<QueryInitiatorAllocRuleDetailQueryResult> findByGroupCodeAndInitiatorPartnerCode(
            String groupCode,
            String initiatorPartnerCode) {
        // 1. 调用Mapper查询AllocRulePO列表
        var pos = allocRuleManualQueryMapper.findByGroupCodeAndInitiatorPartnerCode(
                groupCode,
                initiatorPartnerCode,
                DeleteFlagEnum.NOT_DELETED.getCode()
        );

        // 3. 转换为领域层值对象
        return AllocRuleQueryDomainConverter.INSTANCE.toQueryInitiatorAllocRuleDetailDomainValue(pos);
    }

    @Override
    public List<AllocRule> findByRuleCodes(List<String> ruleCodes) {
        if (ruleCodes == null || ruleCodes.isEmpty()) {
            return List.of();
        }
        // 1. 调用Mapper查询AllocRulePO列表
        var pos = allocRuleManualQueryMapper.selectByRuleCodes(ruleCodes);
        // 2. 转换为领域层值对象
        return AllocRuleDomainConverter.INSTANCE.toDomainValue(pos);
    }

    @Override
    public List<QueryAllocRuleGroupQueryResult> findByGroupCode(String groupCode) {
        // 1. 调用Mapper查询AllocRulePO列表
        var pos = allocRuleManualQueryMapper.findByGroupCode(groupCode, DeleteFlagEnum.NOT_DELETED.getCode());

        // 2. 转换为领域层值对象
        return AllocRuleQueryDomainConverter.INSTANCE.toQueryAllocRuleGroupDomainValue(pos);
    }
}
