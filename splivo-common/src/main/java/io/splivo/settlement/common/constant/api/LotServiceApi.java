package io.splivo.settlement.common.constant.api;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * 车场服务API接口路径常量
 *
 * @author Cyborg
 * @since 1.0.0
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class LotServiceApi {

    /**
     * 启用或禁用固定车分账配置接口
     * <p>请求方式：POST</p>
     */
    public static final String ENABLE_ALLOC_FIX_CAR_CONFIG = "/parkingLot/parkingLotConfig/enableAllocFixCarConfig";
}
