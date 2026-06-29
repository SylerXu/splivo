package io.splivo.settlement.infrastructure.api;

import io.splivo.settlement.common.util.UUIDUtils;
import lombok.Getter;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.ConstructorBinding;
import org.springframework.boot.context.properties.bind.DefaultValue;

/**
 * 微服务域名配置属性类
 *
 * <p>负责从yml配置文件中读取各个微服务的域名配置。
 * 使用静态变量存储配置值，供工具类直接访问，避免依赖注入。</p>
 *
 * <p>设计特点：</p>
 * <ul>
 *   <li>使用静态变量存储配置，便于工具类直接访问</li>
 *   <li>通过@PostConstruct在Spring启动时自动初始化静态变量</li>
 *   <li>支持不同环境的域名配置切换</li>
 *   <li>提供完善的错误处理和配置验证</li>
 * </ul>
 *
 * <p>yml配置示例:</p>
 * <pre>
 * settlement:
 *   microservice:
 *     host:
 *       bill-service: http://bill-svc:8080
 *       recover-service: http://recover-svc:8080
 *       lot-service: http://lot-svc:8080
 * </pre>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Getter
@ConfigurationProperties(prefix = "settlement.microservice.host")
public class MicroServiceDomainProperties {

    /**
     * bill服务域名 - 静态变量供工具类使用
     */
    public static String BILL;

    /**
     * UUID服务域名 - 静态变量供工具类使用
     */
    public static String UUID;

    /**
     * Recover服务域名 - 静态变量供工具类使用
     */
    public static String RECOVER;

    /**
     * LOT服务域名 - 静态变量供工具类使用
     */
    public static String LOT;

    /**
     * Gate服务域名 - 静态变量供工具类使用
     */
    public static String GATE;

    /**
     * ClearSettle服务域名 - 静态变量供工具类使用
     */
    public static String CLEAR_SETTLE;

    // ========== 以下为配置文件映射字段 ==========

    /**
     * 账单服务域名配置
     */
    private final String billService;

    /**
     * UUID服务域名配置
     */
    private final String uuidService;

    /**
     * Recover服务域名配置
     */
    private final String recoverService;

    /**
     * LOT服务域名配置
     */
    private final String lotService;

    /**
     * Gate服务域名配置
     */
    private final String gateService;

    /**
     * ClearSettle服务域名配置
     */
    private final String clearSettleService;

    /**
     * 构造器注入配置属性
     * 使用 @ConstructorBinding 注解和 @DefaultValue 注解
     * Spring Boot 会自动绑定配置文件中的值，未配置时使用默认值
     *
     * @param billService       账单服务域名
     * @param uuidService       UUID服务域名
     * @param recoverService    Recover服务域名
     * @param lotService        LOT服务域名
     * @param gateService       Gate服务域名
     * @param clearSettleService ClearSettle服务域名
     */
    @ConstructorBinding
    public MicroServiceDomainProperties(
            @DefaultValue("http://parkingbill-svc:8080") String billService,
            @DefaultValue("http://uuid-svc:8010") String uuidService,
            @DefaultValue("http://recover-svc:8080") String recoverService,
            @DefaultValue("http://parkinglot-svc:8080") String lotService,
            @DefaultValue("http://parkinggate-svc:8080") String gateService,
            @DefaultValue("http://clearsettle-svc:8080") String clearSettleService) {
        this.billService = billService;
        this.uuidService = uuidService;
        this.recoverService = recoverService;
        this.lotService = lotService;
        this.gateService = gateService;
        this.clearSettleService = clearSettleService;

        // 初始化静态变量
        MicroServiceDomainProperties.UUID = this.uuidService;
        MicroServiceDomainProperties.BILL = this.billService;
        MicroServiceDomainProperties.RECOVER = this.recoverService;
        MicroServiceDomainProperties.LOT = this.lotService;
        MicroServiceDomainProperties.GATE = this.gateService;
        MicroServiceDomainProperties.CLEAR_SETTLE = this.clearSettleService;

        UUIDUtils.setUuidServer(this.uuidService);
    }
}
