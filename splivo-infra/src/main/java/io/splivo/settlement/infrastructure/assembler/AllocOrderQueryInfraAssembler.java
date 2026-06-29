package io.splivo.settlement.infrastructure.assembler;

import java.util.List;
import java.util.Objects;

import io.splivo.settlement.common.util.JacksonUtils;
import io.splivo.settlement.domain.alloc.bo.AllocOrderRemarkBo;
import io.splivo.settlement.domain.alloc.value.PageQueryAllocOrderQueryResult;
import io.splivo.settlement.infrastructure.dto.query.PageQueryAllocOrderInfraRow;
import io.splivo.settlement.infrastructure.mapper.convert.AllocOrderQueryDomainConverter;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

/**
 * 分账订单查询基础设施层组装器
 * <p>
 * 职责：处理基础设施层到领域层的转换，包含业务逻辑（如remark JSON解析）
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/26
 */
@Slf4j
public final class AllocOrderQueryInfraAssembler {

    private AllocOrderQueryInfraAssembler() {
        // 工具类，禁止实例化
    }

    /**
     * 构建领域层查询结果值对象（包含remark JSON解析）
     * <p>
     * 业务逻辑：从remark JSON中解析name字段并填充到领域对象中
     * </p>
     *
     * @param infraResult 基础设施层查询结果
     * @return 领域层查询结果值对象
     */
    public static PageQueryAllocOrderQueryResult buildDomainValue(PageQueryAllocOrderInfraRow infraResult) {
        // 1. 使用MapStruct转换相同字段
        PageQueryAllocOrderQueryResult domainResult = AllocOrderQueryDomainConverter.INSTANCE.toDomainValue(infraResult);

        // 2. 解析remark JSON，填充差异化字段
        parseRemarkToAllocOrderRemarkBo(domainResult, infraResult.getRemark());

        return domainResult;
    }

    /**
     * 构建领域层查询结果值对象列表（包含remark JSON解析）
     *
     * @param infraResults 基础设施层查询结果列表
     * @return 领域层查询结果值对象列表
     */
    public static List<PageQueryAllocOrderQueryResult> buildDomainValue(List<PageQueryAllocOrderInfraRow> infraResults) {
        return infraResults.stream()
                .map(AllocOrderQueryInfraAssembler::buildDomainValue)
                .toList();
    }

    /**
     * 从remark JSON中解析name字段
     * <p>
     * remark格式示例：
     * {
     *   "acquiredPartnerMerchant": {
     *     "acquiredPartnerName": "咪网科技",
     *     "acquiredMerchantName": "咪网停车账户"
     *   },
     *   "allocPartnerName": "分账公司A"
     * }
     * </p>
     *
     * @param domainResult 领域层查询结果对象
     * @param remark remark JSON字符串
     */
    private static void parseRemarkToAllocOrderRemarkBo(PageQueryAllocOrderQueryResult domainResult, String remark) {
        if (StringUtils.isBlank(remark)) {
            return;
        }

        try {
            var allocOrderRemarkBo = JacksonUtils.toBean(remark, AllocOrderRemarkBo.class);

            // 从acquiredPartnerMerchant中获取name字段
            var acquiredPartnerMerchant = allocOrderRemarkBo.getAcquiredPartnerMerchant();
            if (Objects.nonNull(acquiredPartnerMerchant)) {
                domainResult.setAcquiredMerchantName(acquiredPartnerMerchant.getAcquiredMerchantName());
                domainResult.setAcquiredPartnerName(acquiredPartnerMerchant.getAcquiredPartnerName());
            }

            var allocPartnerName = allocOrderRemarkBo.getAllocPartnerName();
            if (StringUtils.isNotBlank(allocPartnerName)) {
                domainResult.setAllocPartnerName(allocPartnerName);
            }
        }
        catch (Exception e) {
            log.warn("解析remark JSON失败 | allocOrderCode={}, remark={}, error={}",
                    domainResult.getAllocOrderCode(), remark, e.getMessage());
        }
    }
}
