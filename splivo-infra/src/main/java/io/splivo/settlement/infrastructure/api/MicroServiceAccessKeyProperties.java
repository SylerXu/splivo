package io.splivo.settlement.infrastructure.api;

import lombok.Getter;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.ConstructorBinding;
import org.springframework.boot.context.properties.bind.DefaultValue;

/**
 * 微服务访问密钥配置属性类
 *
 * <p>负责从yml配置文件中读取各个微服务的访问密钥配置。
 * 使用静态变量存储配置值，供工具类直接访问，避免依赖注入。</p>
 *
 * <p>设计特点：</p>
 * <ul>
 *   <li>使用静态变量存储配置，便于工具类直接访问</li>
 *   <li>通过@PostConstruct在Spring启动时自动初始化静态变量</li>
 *   <li>支持不同环境的密钥配置切换</li>
 *   <li>提供安全的密钥访问机制</li>
 * </ul>
 *
 * <p>yml配置示例:</p>
 * <pre>
 * settlement:
 *   microservice:
 *     key:
 *       lot: lot17081517005716270
 *       recover: recover_secret_key
 * </pre>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Getter
@ConfigurationProperties(prefix = "settlement.microservice.key")
public class MicroServiceAccessKeyProperties {

    /**
     * LOT服务访问密钥 - 静态变量供工具类使用
     */
    public static String LOT;

    /**
     * Recover服务访问密钥 - 静态变量供工具类使用
     */
    public static String RECOVER;

    /**
     * Bill服务访问密钥 - 静态变量供工具类使用
     */
    public static String BILL;

    /**
     * Gate服务访问密钥 - 静态变量供工具类使用
     */
    public static String GATE;

    // ========== 以下为配置文件映射字段 ==========

    /**
     * LOT服务密钥配置
     */
    private final String lot;

    /**
     * Recover服务密钥配置
     */
    private final String recover;

    /**
     * Bill服务密钥配置
     */
    private final String bill;

    /**
     * Gate服务密钥配置
     */
    private final String gate;

    /**
     * 构造器注入配置属性
     * 使用 @ConstructorBinding 注解和 @DefaultValue 注解
     * Spring Boot 会自动绑定配置文件中的值，未配置时使用默认值
     *
     * @param lot     LOT服务密钥
     * @param recover Recover服务密钥
     * @param bill    Bill服务密钥
     * @param gate    Gate服务密钥
     */
    @ConstructorBinding
    public MicroServiceAccessKeyProperties(
            @DefaultValue("") String lot,
            @DefaultValue("") String recover,
            @DefaultValue("") String bill,
            @DefaultValue("") String gate) {
        this.lot = lot;
        this.recover = recover;
        this.bill = bill;
        this.gate = gate;

        // 初始化静态变量
        MicroServiceAccessKeyProperties.LOT = this.lot;
        MicroServiceAccessKeyProperties.RECOVER = this.recover;
        MicroServiceAccessKeyProperties.BILL = this.bill;
        MicroServiceAccessKeyProperties.GATE = this.gate;
    }
}
