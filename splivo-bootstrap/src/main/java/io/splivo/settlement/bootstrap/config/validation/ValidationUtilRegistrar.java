package io.splivo.settlement.bootstrap.config.validation;


import io.splivo.settlement.common.util.JakartaValidationUtils;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Component;

/**
 * 验证工具类注册桥
 *
 * <p>注册桥的 Spring 组件，初始化时注入委托到工具类中</p>
 * <p>实现静态工具类与 Spring Bean 的桥接</p>
 *
 * @author Cyborg
 * @since 2025/11/12
 */
@Slf4j
@Component
public class ValidationUtilRegistrar {

    public ValidationUtilRegistrar(ValidationDelegate delegate) {
        JakartaValidationUtils.setDelegate(delegate);
        log.info("消息验证工具类委托注册完成");
    }
}

