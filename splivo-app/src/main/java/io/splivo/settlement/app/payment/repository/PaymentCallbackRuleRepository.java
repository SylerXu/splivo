package io.splivo.settlement.app.payment.repository;

import io.splivo.settlement.app.payment.dto.AllocRuleDto;


/**
 * 支付回调规则仓库接口（应用层定义）
 * <p>
 * 职责：提供支付回调场景下的规则数据访问能力
 * </p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
public interface PaymentCallbackRuleRepository {

    /**
     * 根据规则编码查询分账规则
     * <p>
     * 用于支付回调场景，根据规则编码查询规则配置
     * 注意：不考虑逻辑删除，使用唯一索引匹配
     * </p>
     *
     * @param ruleCode 规则编码
     * @return 分账规则实体，如果不存在返回null
     */
    AllocRuleDto findByRuleCode(String ruleCode);
}
