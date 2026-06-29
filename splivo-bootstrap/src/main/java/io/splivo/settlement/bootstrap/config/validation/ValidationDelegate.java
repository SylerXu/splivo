package io.splivo.settlement.bootstrap.config.validation;

import java.util.Set;
import java.util.stream.Collectors;

import io.splivo.settlement.common.util.JakartaValidationUtils;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Component;

/**
 * 验证委托类
 *
 * <p>核心逻辑类（非静态），封装 Validator 验证逻辑</p>
 * <p>作为 Spring Bean，可以享受依赖注入、AOP 等功能</p>
 *
 * @author Cyborg
 * @since 2025/11/12
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ValidationDelegate implements JakartaValidationUtils.ValidationDelegateInterface {

    private final Validator validator;

    /**
     * 验证消息对象
     *
     * @param message 消息对象
     * @param <T>     消息类型
     * @return 验证通过返回 true，验证失败返回 false 并记录错误日志
     */
    public <T> boolean validate(T message) {
        Set<ConstraintViolation<T>> violations = validator.validate(message);

        if (violations.isEmpty()) {
            return true;
        }

        // 收集所有验证错误信息
        String errorMessages = violations.stream()
                .map(violation -> violation.getPropertyPath() + ": " + violation.getMessage())
                .collect(Collectors.joining(", "));

        log.error("消息验证失败 | errors={}", errorMessages);
        return false;
    }
}

