package io.splivo.settlement.bootstrap.config.rocketmq;

import java.util.Properties;

import com.aliyun.openservices.ons.api.ONSFactory;
import com.aliyun.openservices.ons.api.Producer;
import com.aliyun.openservices.ons.api.PropertyKeyConst;
import lombok.extern.slf4j.Slf4j;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration(proxyBeanMethods = false)
@ConditionalOnProperty(prefix = "settlement.mq.ali-rocketmq-producer", name = "enabled", havingValue = "true", matchIfMissing = false)
public class AliRocketMQProducerConfig {

    @Bean(name = "settlementProducer", initMethod = "start", destroyMethod = "shutdown")
    public Producer settlementProducer(AliRocketMQProducerProperties aliRocketMQProducerProperties) {
        Properties properties = new Properties();
        properties.setProperty(PropertyKeyConst.GROUP_ID, aliRocketMQProducerProperties.getGroupId());
        properties.put(PropertyKeyConst.AccessKey, aliRocketMQProducerProperties.getAccessKey());
        properties.put(PropertyKeyConst.SecretKey, aliRocketMQProducerProperties.getSecretKey());
        properties.put(PropertyKeyConst.NAMESRV_ADDR, aliRocketMQProducerProperties.getNameSrvAddr());

        log.info("AliRocketMQProducer is starting with GroupId: {}, NameSrvAddr: {}",
                aliRocketMQProducerProperties.getGroupId(),
                aliRocketMQProducerProperties.getNameSrvAddr());

        return ONSFactory.createProducer(properties);
    }

}