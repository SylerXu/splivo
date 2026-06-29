package io.splivo.settlement.infrastructure.restapi;

import com.dtflys.forest.annotation.BaseRequest;
import com.dtflys.forest.annotation.JSONBody;
import com.dtflys.forest.annotation.Post;
import io.splivo.settlement.common.constant.api.RecoverServiceApi;
import io.splivo.settlement.infrastructure.dto.request.UpdateEnableAllocFlagApiRequest;
import io.splivo.settlement.infrastructure.dto.response.EnableRecoverLibraryAllocApiResponse;

/**
 * @author Cyborg
 * @since 2025/10/17 13:52
 */
@BaseRequest(baseURL = "${recoverHost}")
public interface RecoverRestClient {

    /**
     * 更新启用分账标志接口
     *
     * @param request 更新启用分账标志请求参数
     * @return 追缴库信息响应
     */
    @Post(url = RecoverServiceApi.UPDATE_ENABLE_ALLOC_FLAG)
    RestResponse<EnableRecoverLibraryAllocApiResponse> updateEnableAllocFlag(@JSONBody UpdateEnableAllocFlagApiRequest request);
}
