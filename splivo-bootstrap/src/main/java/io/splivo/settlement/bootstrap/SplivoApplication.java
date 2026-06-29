package io.splivo.settlement.bootstrap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

/**
 * @author Cyborg
 * @since 2026/1/24
 */
@SpringBootApplication
@ConfigurationPropertiesScan
public class SplivoApplication {

    public static void main(String[] args) {
        SpringApplication.run(SplivoApplication.class, args);
    }
}
