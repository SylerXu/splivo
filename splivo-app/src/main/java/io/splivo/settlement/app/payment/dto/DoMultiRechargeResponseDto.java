package io.splivo.settlement.app.payment.dto;

import java.math.BigDecimal;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author Cyborg
 * @since 2026/1/24 15:28
 */
@Data
@Accessors(chain = true)
public class DoMultiRechargeResponseDto {

    private String batchRechargeCode;

    private String channelName;

    private String userCode;

    private String accountCode;

    private String payMethod;

    private String subPayMethod;

    private String openId;

    private String appName;

    private String channelOrgName;

    private String needSendRedirect;

    private String redirectPath;

    private String partnerCode;

    private ChannelData channelData;

    private List<RechargeItem> rechargeItemList;

    @Data
    @Accessors(chain = true)
    public static class ChannelData {

        private String tradeNO;

        private String alipayWapUrl;

        @JsonProperty("prepay_id")
        private String prepayId;

        private String appId;

        private String timeStamp;

        private String nonceStr;

        @JsonProperty("package")
        private String packageValue;

        private String signType;

        private String paySign;

        private String bizType;
    }

    @Data
    @Accessors(chain = true)
    public static class RechargeItem {

        private String rechargeCode;

        private BigDecimal rechargeAmount;

        private String partnerCode;
    }
}
