package io.splivo.settlement.bootstrap.config.swagger;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import lombok.Getter;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.ConstructorBinding;
import org.springframework.boot.context.properties.bind.DefaultValue;

/**
 * <p>
 * Swagger/OpenAPI 接口文档配置 (Swagger/OpenAPI Documentation Configuration)
 * </p>
 * <p>
 * 用于自定义API文档的元数据, 如标题、版本、描述、联系人信息以及要扫描的API包路径。
 * Used to customize API documentation metadata such as title, version, description, contact info, and base packages to scan.
 * </p>
 * <p>
 * <b>YML配置示例 (YML Configuration Example):</b>
 * <pre>
 * settlement:
 *   common:
 *     swagger:
 *       # API文档标题 (API document title)
 *       title: "结算服务接口文档"
 *       # 作者 (Author)
 *       author: "Cyborg"
 *       # 描述 (Description)
 *       description: "提供结算相关的核心业务接口"
 *       # 服务条款URL (Terms toAllocEntryRouteContext service URL)
 *       terms-toAllocEntryRouteContext-service-url: "https://github.com/SylerXu/splivo"
 *       # 版本号 (Version)
 *       version: "1.0.0"
 *       # 开源协议 (License name)
 *       license-name: "Apache 2.0"
 *       # 开源协议地址 (License URL)
 *       license-url: "https://www.apache.org/licenses/LICENSE-2.0"
 *       # 配置API分组及扫描的包路径 (Configure API groups and base packages to scan)
 *       # key为组名, value为该组包含的Controller包路径列表
 *       # The key is the group name, and the value is a list toAllocEntryRouteContext controller package paths for that group.
 *       base-packages:
 *         默认接口: # Group Name 1
 *           - io.splivo.settlement.controller
 *         管理接口: # Group Name 2
 *           - io.splivo.settlement.admin.controller
 * </pre>
 *
 * @author cyborg
 */
@Getter
@ConfigurationProperties(prefix = SwaggerProperties.PREFIX)
public class SwaggerProperties {

    public static final String PREFIX = "settlement.common.swagger";

    /**
     * 业务模块模块
     */
    private final Map<String, List<String>> basePackages;

    /**
     * 标题
     */
    private final String title;

    /**
     * 作者
     */
    private final String author;

    /**
     * 描述
     */
    private final String description;

    /**
     * 服务条款网址
     */
    private final String termsOfServiceUrl;

    /**
     * 版本号
     */
    private final String version;

    /**
     * 开源协议
     */
    private final String licenseName;

    /**
     * 开源协议地址
     */
    private final String licenseUrl;

    /**
     * 构造器注入配置属性
     * 使用 @ConstructorBinding 注解和 @DefaultValue 注解
     * Spring Boot 会自动绑定配置文件中的值，未配置时使用默认值
     */
    @ConstructorBinding
    public SwaggerProperties(
            Map<String, List<String>> basePackages,
            @DefaultValue("") String title,
            @DefaultValue("") String author,
            @DefaultValue("") String description,
            @DefaultValue("") String termsOfServiceUrl,
            @DefaultValue("") String version,
            @DefaultValue("Apache 2.0") String licenseName,
            @DefaultValue("https://www.apache.org/licenses/LICENSE-2.0") String licenseUrl) {
        this.basePackages = basePackages != null ? basePackages : new LinkedHashMap<>();
        this.title = title;
        this.author = author;
        this.description = description;
        this.termsOfServiceUrl = termsOfServiceUrl;
        this.version = version;
        this.licenseName = licenseName;
        this.licenseUrl = licenseUrl;
    }


    /**
     * 默认构造函数，用于初始化默认值
     */
    public SwaggerProperties() {
        this.basePackages = new LinkedHashMap<>();
        this.title = "";
        this.author = "";
        this.description = "";
        this.termsOfServiceUrl = "";
        this.version = "";
        this.licenseName = "Apache 2.0";
        this.licenseUrl = "https://www.apache.org/licenses/LICENSE-2.0";
    }

}