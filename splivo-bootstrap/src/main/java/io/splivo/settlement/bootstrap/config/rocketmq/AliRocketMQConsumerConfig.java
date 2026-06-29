package io.splivo.settlement.bootstrap.config.rocketmq;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import cn.hutool.core.util.StrUtil;
import com.aliyun.openservices.ons.api.Consumer;
import com.aliyun.openservices.ons.api.MessageListener;
import com.aliyun.openservices.ons.api.PropertyKeyConst;
import com.aliyun.openservices.ons.api.bean.ConsumerBean;
import com.aliyun.openservices.ons.api.bean.Subscription;
import io.splivo.settlement.common.constant.StringConstants;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 阿里云 RocketMQ 消费者配置
 * <p>
 * 该配置类负责初始化和配置 RocketMQ 消费者 (Consumer)。
 * 它会根据配置文件中的信息，自动创建并启动一个消费者实例，
 * 并动态订阅指定的 Topic 和 Tag，将消息监听器绑定到该实例上。
 * </p>
 *
 * @author Cyborg
 * @since 2025/7/22
 */
@Slf4j
@Configuration(proxyBeanMethods = false)
@RequiredArgsConstructor
@ConditionalOnProperty(prefix = "settlement.mq.ali-rocketmq-consumer", name = "enabled", havingValue = "true", matchIfMissing = false)
public class AliRocketMQConsumerConfig {


    private final MessageListener rocketMQListener;


    @Bean(name = "settlementConsumer", initMethod = "start", destroyMethod = "shutdown")
    public Consumer settlementConsumerBean(AliRocketMQConsumerProperties rocketMQConfigProperties) {
        Properties properties = new Properties();
        // 设置基本属性
        properties.put(PropertyKeyConst.GROUP_ID, rocketMQConfigProperties.getGroupId());
        properties.put(PropertyKeyConst.AccessKey, rocketMQConfigProperties.getAccessKey());
        properties.put(PropertyKeyConst.SecretKey, rocketMQConfigProperties.getSecretKey());
        properties.put(PropertyKeyConst.NAMESRV_ADDR, rocketMQConfigProperties.getNameSrvAddr());


        Map<Subscription, MessageListener> subscriptionTable = new HashMap<>();

        // 构建详细的订阅关系日志
        StringBuilder subscriptionDetails = new StringBuilder();
        subscriptionDetails
                .append("\n========== RocketMQ Consumer Subscription Details ==========\n")
                .append("Consumer Group ID: ").append(rocketMQConfigProperties.getGroupId()).append("\n")
                .append("NameServer Address: ").append(rocketMQConfigProperties.getNameSrvAddr()).append("\n")
                .append("Subscription Relationships:\n");

        // 计数器，用于给每个订阅关系编号
        AtomicInteger counter = new AtomicInteger(1);

        rocketMQConfigProperties.getTopicTagsMap().forEach((topic, tags) -> {

            String expression = tags.stream()
                    .filter(StrUtil::isNotBlank)
                    .collect(Collectors.joining(StringConstants.TAG_EXPR_DELIMITER));

            Subscription subscription = new Subscription();
            subscription.setTopic(topic);
            subscription.setExpression(expression);
            subscriptionTable.put(subscription, rocketMQListener);

            // 添加当前订阅关系到详细日志
            subscriptionDetails
                    .append("  ")
                    .append(counter.getAndIncrement()).append(". Topic: ").append(topic).append("\n")
                    .append("     Expression: ").append(expression).append("\n")
                    .append("     Tags: ").append(String.join(", ", tags)).append("\n");
        });

        subscriptionDetails.append("==========================================================\n");

        ConsumerBean bean = new ConsumerBean();
        bean.setProperties(properties);
        bean.setSubscriptionTable(subscriptionTable);

        // 输出详细的订阅关系日志
        log.info(subscriptionDetails.toString());
        log.info("************************【MQ】aliyun MQ consumer for Group[{}] started with {} subscriptions ************************",
                rocketMQConfigProperties.getGroupId(),
                subscriptionTable.size()
        );

        return bean;
    }
}