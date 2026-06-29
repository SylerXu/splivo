package io.splivo.settlement.infrastructure.repository;

import io.splivo.settlement.app.payment.dto.AllocRuleDto;
import io.splivo.settlement.app.payment.repository.PaymentCallbackRuleRepository;
import io.splivo.settlement.infrastructure.assembler.PaymentCallbackAssembler;
import io.splivo.settlement.infrastructure.mapper.manual.query.AllocRuleManualQueryMapper;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Repository;

/**
 * @author Cyborg
 * @since 2026/1/24 10:13
 */
@Repository
@RequiredArgsConstructor
public class PaymentCallbackRuleRepositoryImpl implements PaymentCallbackRuleRepository {

    private final AllocRuleManualQueryMapper allocRuleManualQueryMapper;

    @Override
    public AllocRuleDto findByRuleCode(String ruleCode) {
        var allocRule = allocRuleManualQueryMapper.selectByRuleCode(ruleCode);
        return allocRule != null ? PaymentCallbackAssembler.INSTANCE.toRuleDto(allocRule) : null;
    }
}
