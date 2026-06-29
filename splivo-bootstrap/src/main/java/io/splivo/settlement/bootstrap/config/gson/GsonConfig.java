package io.splivo.settlement.bootstrap.config.gson;

import java.lang.reflect.Type;
import java.math.BigDecimal;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import io.splivo.settlement.common.constant.StringConstants;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Gson配置类
 * <p>用于配置和初始化Gson实例，统一JSON序列化和反序列化的行为</p>
 *
 * @author Cyborg
 * @since 2025/10/30 16:47
 */
@Configuration
public class GsonConfig {

    /**
     * 创建并配置Gson实例
     * <p>设置日期格式为美国时间格式"MMM d, yyyy h:mm:ss a"，用于JSON序列化和反序列化过程中的日期处理</p>
     *
     * @return 配置好的Gson实例
     */
    @Bean
    public Gson gson() {
        return new GsonBuilder()
                .serializeNulls()
                .disableHtmlEscaping()
                .setDateFormat(StringConstants.US_TIME_FORMAT)
                .registerTypeAdapter(Long.class, new LongToStringSerializer())
                .registerTypeAdapter(BigDecimal.class, new BigDecimalToStringSerializer())
                .create();
    }


    /**
     * Long类型序列化为字符串，避免JS端精度丢失
     */
    static class LongToStringSerializer implements JsonSerializer<Long> {
        @Override
        public JsonElement serialize(Long src, Type typeOfSrc, JsonSerializationContext context) {
            return new JsonPrimitive(String.valueOf(src));
        }
    }

    /**
     * BigDecimal类型序列化为字符串，避免JS端精度丢失
     */
    static class BigDecimalToStringSerializer implements JsonSerializer<BigDecimal> {
        @Override
        public JsonElement serialize(BigDecimal src, Type typeOfSrc, JsonSerializationContext context) {
            return new JsonPrimitive(src.toPlainString());
        }
    }
}