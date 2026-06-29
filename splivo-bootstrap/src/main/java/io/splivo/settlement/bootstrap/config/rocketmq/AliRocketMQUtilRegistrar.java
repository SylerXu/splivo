package io.splivo.settlement.bootstrap.config.rocketmq;

import io.splivo.settlement.infrastructure.util.AliRocketMQUtils;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Component;

/**
 * RocketMQ工具类注册桥
 *
 * <p>注册桥的Spring组件，初始化时注入委托到工具类中</p>
 * <p>实现静态工具类与Spring Bean的桥接</p>
 *
 * @author Cyborg
 * @since 2025-01-19
 */
@Slf4j
@Component
public class AliRocketMQUtilRegistrar {

    public AliRocketMQUtilRegistrar(AliRocketMQUtils.AliRocketMQDelegateInterface delegate) {
        AliRocketMQUtils.setDelegate(delegate);
    }
} 