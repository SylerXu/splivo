package io.splivo.settlement.common.constant.api;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * Recover服务API接口路径常量
 *
 * @author Cyborg
 * @since 1.0.0
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class RecoverServiceApi {

    /**
     * 更新启用分账标志接口
     * <p>请求方式：POST</p>
     */
    public static final String UPDATE_ENABLE_ALLOC_FLAG = "/recover/recoverLibrary/updateEnableAllocFlag";
}
