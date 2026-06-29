package io.splivo.settlement.infrastructure;

import com.dtflys.forest.springboot.annotation.ForestScan;
import org.apache.ibatis.annotations.Mapper;
import org.mybatis.spring.annotation.MapperScan;

import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.annotation.ComponentScan;

/**
 * @author Cyborg
 * @since 2026/1/24 9:54
 */
@ConfigurationPropertiesScan
@ComponentScan
@MapperScan(annotationClass = Mapper.class)
@ForestScan(basePackages = "io.splivo.settlement.infrastructure.restapi")
public class InfraAutoConfiguration {
}
