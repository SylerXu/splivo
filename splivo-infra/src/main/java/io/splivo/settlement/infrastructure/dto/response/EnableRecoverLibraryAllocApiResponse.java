package io.splivo.settlement.infrastructure.dto.response;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 追缴库信息响应
 * Recover服务返回的追缴库详细信息
 *
 * @author Cyborg
 * @since 2025-01-19
 */
@Data
@Accessors(chain = true)
public class EnableRecoverLibraryAllocApiResponse {

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date inputDate;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateDate;

    /**
     * id
     */
    private Long id;

    /**
     * 版本号
     */
    private Integer version;

    /**
     * 库名称
     */
    private String libraryName;

    /**
     * 追缴笔数
     */
    private Integer recoverQuantity;

    /**
     * 来源类型：咪网云/API/导入
     */
    private String sourceType;

    /**
     * API的三方appid
     */
    private String appId;

    /**
     * 结算类型：三方、分账、自营、单车场
     */
    private String settleType;

    /**
     * 三方追缴地址
     */
    private String tripartiteRecoverUrl;

    /**
     * 合作方code
     */
    private String partnerCode;

    /**
     * 备注
     */
    private String remark;

    /**
     * 开启状态 开启/关闭
     */
    private String openStatus;

    /**
     * 追缴车牌同步时间
     */
    private String recoverPlateReportDate;

    /**
     * 追缴车牌文件路径
     */
    private String recoverPlateFileUrl;

    /**
     * 启用分账标志：0-禁用，1-启用
     */
    private Integer enableAllocFlag;
} 