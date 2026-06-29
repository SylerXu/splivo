package io.splivo.settlement.app.alloc.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import io.splivo.settlement.domain.alloc.bo.AllocRefundQueryBo;

/**
 * 分页查询分账退款DTO
 * <p>
 * 应用层数据传输对象，用于在应用层和适配器层之间传递数据
 * </p>
 *
 * @param refundDate          退款日期
 * @param allocRefundCode     分账退款编码
 * @param refundAmount        退款金额
 * @param bizType             业务类型
 * @param bizTypeName         业务类型名称
 * @param bizName             业务名称
 * @param bizCode             业务编码
 * @param allocOrderCode      分账订单编码
 * @param allocOrderItemCode  分账明细编码
 * @param allocDateTime       分账时间
 * @param allocAmount         分账金额
 * @param sourcePartnerCode   来源伙伴编码
 * @param sourcePartnerName   来源伙伴名称
 * @param sourceOrderAmount   源订单金额
 * @param allocPartnerName    分账伙伴名称
 * @author Cyborg
 * @since 2025/10/28
 */
public record PageQueryAllocRefundDto(
        LocalDateTime refundDate,
        String allocRefundCode,
        BigDecimal refundAmount,
        String bizType,
        String bizTypeName,
        String bizName,
        String bizCode,
        String allocOrderCode,
        String allocOrderItemCode,
        LocalDateTime allocDateTime,
        BigDecimal allocAmount,
        String sourcePartnerCode,
        String sourcePartnerName,
        BigDecimal sourceOrderAmount,
        String allocPartnerName) {

    /**
     * 从领域对象转换为DTO
     *
     * @param bo 领域业务对象
     * @return PageQueryAllocRefundDto
     */
    public static PageQueryAllocRefundDto from(AllocRefundQueryBo bo) {
        return new PageQueryAllocRefundDto(
                bo.refundDate(),
                bo.allocRefundCode(),
                bo.refundAmount(),
                bo.bizType(),
                bo.bizTypeName(),
                bo.bizName(),
                bo.bizCode(),
                bo.allocOrderCode(),
                bo.allocOrderItemCode(),
                bo.allocDateTime(),
                bo.allocAmount(),
                bo.sourcePartnerCode(),
                bo.sourcePartnerName(),
                bo.sourceOrderAmount(),
                bo.allocPartnerName()
        );
    }

    /**
     * 从领域对象列表转换为DTO列表
     *
     * @param bos 领域对象列表
     * @return DTO列表
     */
    public static List<PageQueryAllocRefundDto> fromList(List<AllocRefundQueryBo> bos) {
        return bos.stream()
                .map(PageQueryAllocRefundDto::from)
                .toList();
    }
}
