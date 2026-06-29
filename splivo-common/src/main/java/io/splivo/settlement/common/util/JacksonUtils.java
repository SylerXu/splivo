package io.splivo.settlement.common.util;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import cn.hutool.core.date.DateException;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.deser.std.DateDeserializers;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.ser.std.DateSerializer;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalTimeSerializer;
import com.google.common.base.Strings;
import io.splivo.settlement.common.constant.StringConstants;

/**
 * Jackson JSON工具类
 * <p>
 * 提供JSON序列化和反序列化的便捷方法，并配置完整的ObjectMapper。
 * 工具类内部管理ObjectMapper实例，同时为Spring提供Bean。
 * </p>
 *
 * <p>功能特性：</p>
 * <ul>
 *   <li>自动初始化ObjectMapper，包含所有自定义模块和反序列化器</li>
 *   <li>支持标准序列化和忽略空值序列化</li>
 *   <li>支持对象、列表、TypeReference等多种反序列化方式</li>
 *   <li>线程安全，使用静态实例</li>
 *   <li>为Spring提供ObjectMapper Bean</li>
 * </ul>
 *
 * <p>自定义配置：</p>
 * <ul>
 *   <li>Long类型序列化为String（避免前端精度丢失）</li>
 *   <li>Java 8时间类型自定义格式支持</li>
 *   <li>Date类型增强反序列化（支持多种格式）</li>
 * </ul>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
public final class JacksonUtils {

    /** 标准ObjectMapper（不忽略空值） */
    private static final ObjectMapper objectMapper;

    /** 忽略空值的ObjectMapper */
    private static final ObjectMapper ignoreNullObjectMapper;

    // 静态初始化ObjectMapper
    static {
        // 初始化标准ObjectMapper
        objectMapper = createObjectMapper(false);

        // 初始化忽略空值的ObjectMapper
        ignoreNullObjectMapper = createObjectMapper(true);
    }

    private JacksonUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    /**
     * 创建ObjectMapper实例
     *
     * @param ignoreNull 是否忽略空值
     * @return ObjectMapper实例
     */
    private static ObjectMapper createObjectMapper(boolean ignoreNull) {
        ObjectMapper mapper = new ObjectMapper()
                // 指定要序列化的域
                .setVisibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.ANY)
                // 不将日期写为时间戳
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
                // 忽略未知属性
                .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                // 对象属性为空时可以序列化
                .disable(SerializationFeature.FAIL_ON_EMPTY_BEANS)
                // 循环引用不报错
                .disable(SerializationFeature.FAIL_ON_SELF_REFERENCES)
                // 注册JDK8模块
                .registerModule(new Jdk8Module())
                // 注册Java时间模块（支持LocalDateTime、LocalDate、LocalTime等）
                .registerModule(new JavaTimeModule())
                // 注册自定义模块
                .registerModule(new JavaLongTypeModule())
                .registerModule(new Java8TimeModule());

        // 如果忽略空值，设置序列化包含策略
        if (ignoreNull) {
            mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        }

        return mapper;
    }

    /**
     * 获取标准ObjectMapper实例
     * <p>
     * 不会记录被序列化的类型信息，就是最常见的那种json格式数据。
     * 不会忽略空值。
     * </p>
     *
     * @return ObjectMapper实例的副本（避免修改影响静态实例）
     */
    public static ObjectMapper getObjectMapper() {
        return objectMapper.copy();
    }

    /**
     * 获取忽略空值的ObjectMapper实例
     *
     * @return 忽略空值的ObjectMapper实例的副本（避免修改影响静态实例）
     */
    public static ObjectMapper getIgnoreNullObjectMapper() {
        return ignoreNullObjectMapper.copy();
    }

    /**
     * 对象序列化为JSON字符串
     * <p>默认忽略空值</p>
     *
     * @param obj 待序列化的对象
     * @return JSON字符串
     * @throws RuntimeException 序列化失败时抛出
     */
    public static String toJson(Object obj) {
        return toJson(obj, true);
    }

    /**
     * 对象序列化为JSON字符串
     *
     * @param obj        待序列化的对象
     * @param ignoreNull 是否忽略空值
     * @return JSON字符串
     * @throws RuntimeException 序列化失败时抛出
     */
    public static String toJson(Object obj, boolean ignoreNull) {
        try {
            if (ignoreNull) {
                return ignoreNullObjectMapper.writeValueAsString(obj);
            }
            else {
                return objectMapper.writeValueAsString(obj);
            }
        }
        catch (JsonProcessingException e) {
            throw new RuntimeException("JSON序列化失败: " + e.getMessage(), e);
        }
    }

    /**
     * JSON字符串转为实体类对象
     * <p>使用标准ObjectMapper（不忽略空值）</p>
     *
     * @param <T>       目标类型
     * @param content   JSON字符串
     * @param valueType 目标类型Class
     * @return 反序列化后的对象
     * @throws RuntimeException 反序列化失败时抛出
     */
    public static <T> T toBean(String content, Class<T> valueType) {
        try {
            return objectMapper.readValue(content, valueType);
        }
        catch (JsonProcessingException e) {
            throw new RuntimeException("JSON反序列化失败: " + e.getMessage(), e);
        }
    }

    /**
     * JSON字符串转为实体类对象
     * <p>默认使用忽略空值的ObjectMapper</p>
     *
     * @param <T> 目标类型
     * @param content JSON字符串
     * @param ref     TypeReference类型引用
     * @return 反序列化后的对象
     * @throws RuntimeException 反序列化失败时抛出
     */
    public static <T> T toBean(String content, TypeReference<? extends T> ref) {
        return toBean(content, ref, true);
    }

    /**
     * JSON字符串转为实体类对象
     *
     * @param <T>        目标类型
     * @param content     JSON字符串
     * @param ref         TypeReference类型引用
     * @param ignoreNull 是否使用忽略空值的ObjectMapper
     * @return 反序列化后的对象
     * @throws RuntimeException 反序列化失败时抛出
     */
    public static <T> T toBean(String content, TypeReference<? extends T> ref, boolean ignoreNull) {
        try {
            if (ignoreNull) {
                return ignoreNullObjectMapper.readValue(content, ref);
            }
            else {
                return objectMapper.readValue(content, ref);
            }
        }
        catch (JsonProcessingException e) {
            throw new RuntimeException("JSON反序列化失败: " + e.getMessage(), e);
        }
    }

    /**
     * JSON字符串转为实体类对象列表
     * <p>默认使用忽略空值的ObjectMapper</p>
     *
     * @param <T>       列表元素类型
     * @param content   JSON字符串
     * @param valueType 列表元素类型Class
     * @return 反序列化后的对象列表
     * @throws RuntimeException 反序列化失败时抛出
     */
    public static <T> List<T> toList(String content, Class<T> valueType) {
        return toList(content, valueType, true);
    }

    /**
     * JSON字符串转为实体类对象列表
     *
     * @param <T>        列表元素类型
     * @param content     JSON字符串
     * @param valueType   列表元素类型Class
     * @param ignoreNull 是否使用忽略空值的ObjectMapper
     * @return 反序列化后的对象列表
     * @throws RuntimeException 反序列化失败时抛出
     */
    public static <T> List<T> toList(String content, Class<T> valueType, boolean ignoreNull) {
        try {
            ObjectMapper mapper = ignoreNull ? ignoreNullObjectMapper : objectMapper;
            return mapper.readValue(
                    content,
                    mapper.getTypeFactory().constructCollectionType(List.class, valueType)
            );
        }
        catch (JsonProcessingException e) {
            throw new RuntimeException("JSON反序列化失败: " + e.getMessage(), e);
        }
    }

    /**
     * Jackson Long类型序列化模块
     * <p>
     * 在进行Jackson序列化时，将Long（包括基本类型long）类型转换为String类型。
     * </p>
     *
     * <p>设计目的：</p>
     * <p>
     * 这是一个非常重要的实践，旨在解决前端JavaScript在处理超过
     * {@code Number.MAX_SAFE_INTEGER} (2^53 - 1) 的大整数时可能发生的精度丢失问题。
     * 通过将Long序列化为字符串，可以确保前端接收到的数值的精确性。
     * </p>
     */
    public static class JavaLongTypeModule extends SimpleModule {

        public JavaLongTypeModule() {
            super("JavaLongTypeModule");

            // 将基本类型 long 转 String
            this.addSerializer(Long.TYPE, ToStringSerializer.instance);

            // 将包装类型 Long 转 String
            this.addSerializer(Long.class, ToStringSerializer.instance);
        }
    }

    /**
     * Java 8时间类型Jackson模块
     * <p>
     * 配置Java 8时间类型（LocalDateTime、LocalDate、LocalTime）和Date类型的序列化和反序列化。
     * </p>
     *
     * <p>支持的格式：</p>
     * <ul>
     *   <li>LocalDateTime: yyyy-MM-dd HH:mm:ss</li>
     *   <li>LocalDate: yyyy-MM-dd</li>
     *   <li>LocalTime: HH:mm:ss</li>
     *   <li>Date: yyyy-MM-dd HH:mm:ss</li>
     * </ul>
     */
    public static class Java8TimeModule extends SimpleModule {

        public Java8TimeModule() {
            super("Java8TimeModule");

            // ===== 序列化配置 =====
            // LocalDateTime序列化
            this.addSerializer(LocalDateTime.class,
                    new LocalDateTimeSerializer(DateTimeFormatter.ofPattern(DatePattern.NORM_DATETIME_PATTERN)));

            // LocalDate序列化
            this.addSerializer(LocalDate.class,
                    new LocalDateSerializer(DateTimeFormatter.ofPattern(DatePattern.NORM_DATE_PATTERN)));

            // LocalTime序列化
            this.addSerializer(LocalTime.class,
                    new LocalTimeSerializer(DateTimeFormatter.ofPattern(DatePattern.NORM_TIME_PATTERN)));

            // Date类型序列化
            this.addSerializer(Date.class,
                    new DateSerializer(false, new SimpleDateFormat(DatePattern.NORM_DATETIME_PATTERN)));

            // ===== 反序列化配置 =====
            // LocalDateTime反序列化（支持多种格式）
            this.addDeserializer(LocalDateTime.class, new JacksonLocalDateTimeDeserializer());

            // LocalDate反序列化
            this.addDeserializer(LocalDate.class,
                    new LocalDateDeserializer(DateTimeFormatter.ofPattern(DatePattern.NORM_DATE_PATTERN)));

            // LocalTime反序列化（支持多种格式）
            this.addDeserializer(LocalTime.class, new JacksonLocalTimeDeserializer());

            // Date类型反序列化（支持多种格式）
            this.addDeserializer(Date.class, new JacksonDateDeserializer());
        }
    }

    /**
     * 增强的Date反序列化器
     * <p>
     * 功能特性：
     * </p>
     * <ul>
     *   <li>支持多种日期字符串格式（基于Hutool DateUtil）</li>
     *   <li>支持时间戳格式（long类型，毫秒/秒级自动识别）</li>
     *   <li>支持空值和空字符串处理</li>
     *   <li>提供详细的错误信息</li>
     *   <li>性能优化的解析策略</li>
     * </ul>
     */
    public static class JacksonDateDeserializer extends DateDeserializers.DateDeserializer {

        /**
         * 秒级时间戳的最大值（10位数字）
         * 用于区分毫秒级和秒级时间戳
         */
        private static final long SECOND_TIMESTAMP_MAX = 10_000_000_000L;

        @Override
        public Date deserialize(JsonParser parser, DeserializationContext context) throws IOException {
            JsonToken token = parser.getCurrentToken();
            if (token == JsonToken.VALUE_NULL) {
                return null;
            }
            try {
                if (token.isNumeric()) {
                    return parseTimestamp(parser);
                }
                if (token == JsonToken.VALUE_STRING) {
                    return parseStringDate(parser, context);
                }
                return super.deserialize(parser, context);
            }
            catch (Exception e) {
                throw JsonMappingException.from(context,
                        Strings.lenientFormat("无法解析日期值 '%s': %s", getCurrentValue(parser), e.getMessage()), e);
            }
        }

        private Date parseTimestamp(JsonParser parser) throws IOException {
            long ts = parser.getLongValue();
            if (ts < SECOND_TIMESTAMP_MAX) {
                ts *= 1000;
            }
            return new Date(ts);
        }

        private Date parseStringDate(JsonParser parser, DeserializationContext context) throws IOException {
            String text = parser.getText();
            if (StrUtil.isBlank(text)) {
                return null;
            }
            text = text.trim();

            // 专门识别美式格式（如：Jan 1, 2025 12:00:00 AM）
            String up = text.toUpperCase(Locale.ROOT);
            if ((up.contains("AM") || up.contains("PM")) && containsEnglishMonth(up)) {
                try {
                    DateTimeFormatter usFmt = DateTimeFormatter.ofPattern("MMM d, yyyy h:mm:ss a", Locale.US);
                    LocalDateTime ldt = LocalDateTime.parse(text, usFmt);
                    return Date.from(ldt.atZone(ZoneId.systemDefault()).toInstant());
                }
                catch (DateTimeParseException npe) {
                    // 如果这一步失败，继续下面的通用解析
                }
            }

            // 纯数字字符串 → 时间戳
            if (isNumericString(text)) {
                long ts = Long.parseLong(text);
                if (ts < SECOND_TIMESTAMP_MAX) {
                    ts *= 1000;
                }
                return new Date(ts);
            }

            // 借助Hutool通用解析
            try {
                return DateUtil.parse(text);
            }
            catch (DateException e) {
                // 最后回退给父类
                try {
                    return super._parseDate(parser, context);
                }
                catch (Exception ex) {
                    throw new IllegalArgumentException(
                            Strings.lenientFormat("无法识别的日期格式: '%s'。支持的格式包括：yyyy-MM-dd, yyyy-MM-dd HH:mm:ss, yyyy/MM/dd, ISO 8601, RFC 2822 或时间戳", text),
                            ex
                    );
                }
            }
        }

        private boolean containsEnglishMonth(String s) {
            return s.contains("JAN") || s.contains("FEB") || s.contains("MAR") ||
                    s.contains("APR") || s.contains("MAY") || s.contains("JUN") ||
                    s.contains("JUL") || s.contains("AUG") || s.contains("SEP") ||
                    s.contains("OCT") || s.contains("NOV") || s.contains("DEC");
        }

        private boolean isNumericString(String str) {
            if (StrUtil.isEmpty(str)) {
                return false;
            }
            char c0 = str.charAt(0);
            if (c0 != '-' && !Character.isDigit(c0)) {
                return false;
            }
            for (int i = 1; i < str.length(); i++) {
                if (!Character.isDigit(str.charAt(i))) {
                    return false;
                }
            }
            return true;
        }

        private String getCurrentValue(JsonParser parser) {
            try {
                JsonToken t = parser.getCurrentToken();
                if (t == JsonToken.VALUE_STRING) {
                    return parser.getText();
                }
                else if (t.isNumeric()) {
                    return String.valueOf(parser.getLongValue());
                }
                else if (t == JsonToken.VALUE_NULL) {
                    return "null";
                }
                return t.toString();
            }
            catch (Exception e) {
                return "unparseable";
            }
        }
    }

    /**
     * 增强的LocalDateTime反序列化器
     * <p>
     * 支持多种日期时间格式的反序列化：
     * </p>
     * <ul>
     *   <li>标准格式：yyyy-MM-dd HH:mm:ss</li>
     *   <li>毫秒格式：yyyy-MM-dd HH:mm:ss.SSS</li>
     *   <li>美式格式：MMM d, yyyy h:mm:ss a（如：Jan 1, 2025 12:00:00 AM）</li>
     * </ul>
     */
    public static class JacksonLocalDateTimeDeserializer extends LocalDateTimeDeserializer {

        /**
         * 美式日期时间格式化器
         */
        private static final DateTimeFormatter usFormatter =
                DateTimeFormatter.ofPattern(StringConstants.US_TIME_FORMAT, Locale.US);

        @Override
        protected LocalDateTime _fromString(JsonParser p, DeserializationContext ctxt, String string0) {
            // 首先尝试标准格式解析
            try {
                return LocalDateTimeUtil.parse(string0, DatePattern.NORM_DATETIME_PATTERN);
            }
            catch (DateTimeParseException e) {
                // 如果失败，尝试美式格式
                try {
                    return LocalDateTime.parse(string0, usFormatter);
                }
                catch (DateTimeParseException ex) {
                    // 最后尝试毫秒格式
                    return LocalDateTimeUtil.parse(string0, DatePattern.NORM_DATETIME_MS_PATTERN);
                }
            }
        }
    }

    /**
     * 增强的LocalTime反序列化器
     * <p>
     * 支持多种时间格式的反序列化：
     * </p>
     * <ul>
     *   <li>毫秒格式：HH:mm:ss.SSS</li>
     *   <li>标准格式：HH:mm:ss</li>
     * </ul>
     */
    public static class JacksonLocalTimeDeserializer extends LocalTimeDeserializer {

        @Override
        protected LocalTime _fromString(JsonParser p, DeserializationContext ctxt, String string0) {
            // 首先尝试毫秒格式
            try {
                return LocalTime.parse(string0, DateTimeFormatter.ofPattern("HH:mm:ss.SSS"));
            }
            catch (DateTimeParseException e) {
                // 如果失败，使用标准格式
                return LocalTime.parse(string0, DatePattern.NORM_TIME_FORMATTER);
            }
        }
    }
}
