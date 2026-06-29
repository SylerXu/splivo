package io.splivo.settlement.infrastructure.client;

import io.splivo.settlement.app.rule.client.RecoverIntegrationClient;
import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.error.AllocRuleErrorCodeEnum;
import io.splivo.settlement.infrastructure.dto.request.UpdateEnableAllocFlagApiRequest;
import io.splivo.settlement.infrastructure.dto.response.EnableRecoverLibraryAllocApiResponse;
import io.splivo.settlement.infrastructure.restapi.RecoverRestClient;
import io.splivo.settlement.infrastructure.restapi.RestResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Component;

/**
 * Recover服务集成客户端实现类
 * <p>
 * 负责调用Recover服务的外部接口，实现追缴库启用/禁用分账配置的功能
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/24 13:19
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class RecoverIntegrationClientImpl implements RecoverIntegrationClient {

    private final RecoverRestClient recoverRestClient;

    @Override
    public void enableRecoverLibraryAlloc(String bizCode, Integer enableFlag) {
        try {
            // 构建请求参数并调用外部服务
            RestResponse<EnableRecoverLibraryAllocApiResponse> response = recoverRestClient.updateEnableAllocFlag(
                    new UpdateEnableAllocFlagApiRequest()
                            .setId(Long.valueOf(bizCode))
                            .setEnableAllocFlag(enableFlag)
            );

            // 验证响应
            if (!RestResponse.isSuccessful(response) || response.getData() == null) {
                log.error("Recover服务调用失败 | bizCode={}, enableFlag={}, code={}, message={}",
                        bizCode, enableFlag, response != null ? response.getCode() : null, response != null ? response.getMessage() : null);
                throw new BizException(response != null && response.getData() == null
                        ? AllocRuleErrorCodeEnum.EXTERNAL_SERVICE_EMPTY_RESPONSE
                        : AllocRuleErrorCodeEnum.EXTERNAL_SERVICE_CALL_FAILED);
            }
        }
        catch (BizException e) {
            throw e;
        }
        catch (Exception e) {
            log.error("Recover服务调用异常 | bizCode={}, enableFlag={}", bizCode, enableFlag, e);
            throw new BizException(AllocRuleErrorCodeEnum.EXTERNAL_SERVICE_CALL_FAILED);
        }
    }
}
