package io.splivo.settlement.bootstrap.config.forest;

import com.dtflys.forest.converter.json.ForestJacksonConverter;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Forest配置类
 *
 * @author Cyborg
 * @since 2025/10/17 15:56
 */
@Configuration(proxyBeanMethods = false)
public class ForestConfig {

    @Bean
    public ForestJacksonConverter forestJacksonConverter(ObjectMapper mapper) {
        return new ForestJacksonConverter(mapper);
    }

}
