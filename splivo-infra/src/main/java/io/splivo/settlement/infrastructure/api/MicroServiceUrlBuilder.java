package io.splivo.settlement.infrastructure.api;

import com.google.common.base.Strings;
import io.splivo.settlement.common.constant.StringConstants;
import io.splivo.settlement.common.constant.api.BillServiceApi;
import io.splivo.settlement.common.constant.api.ClearSettleServiceApi;
import io.splivo.settlement.common.constant.api.GateServiceApi;
import io.splivo.settlement.common.constant.api.LotServiceApi;
import io.splivo.settlement.common.constant.api.RecoverServiceApi;
import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.error.CommonErrorCodeEnum;
import io.splivo.settlement.common.exception.error.MicroServiceUrlErrorCodeEnum;
import lombok.extern.slf4j.Slf4j;

/**
 * 微服务URL构建工具类
 *
 * <p>提供静态方法来构建完整的微服务请求URL。
 * 使用静态方法设计，无需创建实例即可使用，便于在任何地方调用。</p>
 *
 * <p>设计特点：</p>
 * <ul>
 *   <li>所有方法都是静态的，无需创建实例</li>
 *   <li>通过静态变量获取配置，避免依赖注入</li>
 *   <li>提供完善的错误处理和参数验证</li>
 *   <li>支持URL路径的自动拼接和格式化</li>
 * </ul>
 *
 * <p>使用示例：</p>
 * <pre>{@code
 * String url = MicroServiceUrlBuilder.getBillServiceUrl(BillServiceApi.PARKING_BILL_DO_COMMON_ORDER);
 * // 结果：http://bill-svc:8080/parkingBill/order/doCommonOrder
 * }</pre>
 *
 * <p>扩展说明：</p>
 * <ul>
 *   <li>当需要添加新的微服务时，只需要：</li>
 *   <li>在MicroServiceProperties中添加对应的域名配置</li>
 *   <li>创建对应的ServiceApi接口定义URL常量</li>
 *   <li>在此工具类中添加对应的构建方法</li>
 * </ul>
 *
 * <p>错误处理：</p>
 * <ul>
 *   <li>当域名配置为空时抛出IllegalArgumentException</li>
 *   <li>当API路径为空时抛出IllegalArgumentException</li>
 *   <li>提供详细的错误信息，便于问题排查</li>
 * </ul>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Slf4j
public final class MicroServiceUrlBuilder {

    /**
     * 私有构造函数，防止实例化
     *
     * <p>工具类不应该被实例化，所有方法都是静态的。
     * 如果尝试实例化，将抛出UnsupportedOperationException异常。</p>
     */
    private MicroServiceUrlBuilder() {
        throw new BizException(CommonErrorCodeEnum.UTILITY_CLASS_CANNOT_BE_INSTANTIATED);
    }

    // ========== 账单服务URL构建方法 ==========

    /**
     * 构建账单服务完整URL
     *
     * <p>将账单服务域名与API路径拼接成完整的请求URL。
     * 自动处理域名和路径的格式，确保URL的正确性。</p>
     *
     * @param apiPath 接口路径，建议使用BillServiceApi中定义的常量
     * @return 完整的请求URL
     * @throws BizException 当域名配置为空时抛出异常
     *
     * @see BillServiceApi
     *
     * <p>使用示例：</p>
     * <pre><code>
     * String url = MicroServiceUrlBuilder.getBillServiceUrl(BillServiceApi.PARKING_BILL_DO_COMMON_ORDER);
     * // 结果: http://bill-svc:8080/parkingBill/order/doCommonOrder
     * </code></pre>
     */
    public static String getBillServiceUrl(String apiPath) {
        validateDomainConfig(MicroServiceDomainProperties.BILL, "BILL_SERVICE");
        return buildUrl(MicroServiceDomainProperties.BILL, apiPath);
    }

    // ========== Recover服务URL构建方法 ==========

    /**
     * 构建Recover服务完整URL
     *
     * <p>将Recover服务域名与API路径拼接成完整的请求URL。
     * 自动处理域名和路径的格式，确保URL的正确性。</p>
     *
     * @param apiPath 接口路径，建议使用RecoverServiceApi中定义的常量
     * @return 完整的请求URL
     * @throws BizException 当域名配置为空时抛出异常
     *
     * @see RecoverServiceApi
     *
     * <p>使用示例：</p>
     * <pre><code>
     * String url = MicroServiceUrlBuilder.getRecoverServiceUrl(RecoverServiceApi.UPDATE_ENABLE_ALLOC_FLAG);
     * // 结果: http://recover-svc:8080/recoverLibrary/updateEnableAllocFlag
     * </code></pre>
     */
    public static String getRecoverServiceUrl(String apiPath) {
        validateDomainConfig(MicroServiceDomainProperties.RECOVER, "RECOVER_SERVICE");
        return buildUrl(MicroServiceDomainProperties.RECOVER, apiPath);
    }

    // ========== LOT服务URL构建方法 ==========

    /**
     * 构建LOT服务完整URL
     *
     * <p>将LOT服务域名与API路径拼接成完整的请求URL。
     * 自动处理域名和路径的格式，确保URL的正确性。</p>
     *
     * @param apiPath 接口路径，建议使用LotServiceApi中定义的常量
     * @return 完整的请求URL
     * @throws BizException 当域名配置为空时抛出异常
     *
     * @see LotServiceApi
     *
     * <p>使用示例：</p>
     * <pre><code>
     * String url = MicroServiceUrlBuilder.getLotServiceUrl(LotServiceApi.ENABLE_ALLOC_FIX_CAR_CONFIG);
     * // 结果: http://lot-svc:8080/parkingLot/parkingLotConfig/enableAllocFixCarConfig
     * </code></pre>
     */
    public static String getLotServiceUrl(String apiPath) {
        validateDomainConfig(MicroServiceDomainProperties.LOT, "LOT_SERVICE");
        return buildUrl(MicroServiceDomainProperties.LOT, apiPath);
    }

    // ========== Gate服务URL构建方法 ==========

    /**
     * 构建Gate服务完整URL
     *
     * <p>将Gate服务域名与API路径拼接成完整的请求URL。
     * 自动处理域名和路径的格式，确保URL的正确性。</p>
     *
     * @param apiPath 接口路径，建议使用GateServiceApi中定义的常量
     * @return 完整的请求URL
     * @throws BizException 当域名配置为空时抛出异常
     *
     * @see GateServiceApi
     *
     * <p>使用示例：</p>
     * <pre><code>
     * String url = MicroServiceUrlBuilder.getGateServiceUrl(GateServiceApi.QUERY_CHANNEL_NAME);
     * // 结果: http://gate-svc:8080/parkingGate/channel/queryChannelName
     * </code></pre>
     */
    public static String getGateServiceUrl(String apiPath) {
        validateDomainConfig(MicroServiceDomainProperties.GATE, "GATE_SERVICE");
        return buildUrl(MicroServiceDomainProperties.GATE, apiPath);
    }

    // ========== ClearSettle服务URL构建方法 ==========

    /**
     * 构建ClearSettle服务完整URL
     *
     * <p>将ClearSettle服务域名与API路径拼接成完整的请求URL。
     * 自动处理域名和路径的格式，确保URL的正确性。</p>
     *
     * @param apiPath 接口路径，建议使用ClearSettleServiceApi中定义的常量
     * @return 完整的请求URL
     * @throws BizException 当域名配置为空时抛出异常
     *
     * @see ClearSettleServiceApi
     *
     * <p>使用示例：</p>
     * <pre><code>
     * String url = MicroServiceUrlBuilder.getClearSettleServiceUrl(ClearSettleServiceApi.ADD_REPORT_RULE);
     * // 结果: http://clearsettle-svc:8080/clearSettle/dataReportC/addReportRule
     * </code></pre>
     */
    public static String getClearSettleServiceUrl(String apiPath) {
        validateDomainConfig(MicroServiceDomainProperties.CLEAR_SETTLE, "CLEAR_SETTLE_SERVICE");
        return buildUrl(MicroServiceDomainProperties.CLEAR_SETTLE, apiPath);
    }

    // ========== 私有工具方法 ==========

    /**
     * 构建完整URL
     *
     * <p>将域名和API路径拼接成完整的URL。
     * 自动处理域名末尾的斜杠和路径开头的斜杠，确保URL格式正确。</p>
     *
     * @param domain  域名（如：http://bill-svc:8080）
     * @param apiPath 接口路径（如：/parkingBill/order/doCommonOrder）
     * @return 完整URL（如：http://bill-svc:8080/parkingBill/order/doCommonOrder）
     * @throws BizException 当API路径为空时抛出异常
     *
     * <p>处理逻辑：</p>
     * <ul>
     *   <li>如果域名以/结尾，自动去除末尾的斜杠</li>
     *   <li>如果API路径不以/开头，自动添加开头的斜杠</li>
     *   <li>确保最终URL格式正确，避免重复斜杠</li>
     * </ul>
     */
    private static String buildUrl(String domain, String apiPath) {
        // 使用JDK17的isBlank()方法进行空值检查，性能更好
        if (apiPath == null || apiPath.isBlank()) {
            throw new BizException(MicroServiceUrlErrorCodeEnum.API_PATH_IS_EMPTY);
        }

        // 使用JDK17的var关键字进行类型推断，代码更简洁
        // 使用现代字符串处理方法，避免重复的字符串操作
        var cleanDomain = domain.endsWith(StringConstants.URL_PATH_SEPARATOR)
                ? domain.substring(0, domain.length() - 1)
                : domain;
        var cleanApiPath = apiPath.startsWith(StringConstants.URL_PATH_SEPARATOR)
                ? apiPath
                : StringConstants.URL_PATH_SEPARATOR + apiPath;

        return cleanDomain + cleanApiPath;
    }

    /**
     * 验证域名配置是否有效
     *
     * <p>检查域名配置是否为空或无效，如果无效则抛出异常。
     * 提供详细的错误信息，便于问题排查和配置修复。</p>
     *
     * @param domainConfig 域名配置值
     * @param configName   配置名称（用于错误提示）
     * @throws BizException 当域名配置为空时抛出异常
     *
     * <p>验证规则：</p>
     * <ul>
     *   <li>域名配置不能为null</li>
     *   <li>域名配置不能为空字符串</li>
     *   <li>域名配置不能只包含空白字符</li>
     * </ul>
     *
     * <p>错误处理：</p>
     * <ul>
     *   <li>提供详细的错误信息，包含配置名称</li>
     *   <li>建议检查application.yml配置文件</li>
     *   <li>确保Spring容器已正确启动</li>
     * </ul>
     */
    private static void validateDomainConfig(String domainConfig, String configName) {
        // 使用JDK17的isBlank()方法进行空值检查，性能更好
        // 使用var关键字进行类型推断，代码更简洁
        var isEmpty = domainConfig == null || domainConfig.isBlank();

        if (isEmpty) {
            // 使用Guava的字符串格式化，提供更详细的错误信息
            var errorMessage = Strings.lenientFormat("[MicroServiceUrlBuilder] 域名配置为空，请检查%s配置", configName);
            log.error(errorMessage);
            throw new BizException(MicroServiceUrlErrorCodeEnum.DOMAIN_NOT_CONFIGURED);
        }
    }
}
