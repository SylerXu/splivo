package io.splivo.settlement.infrastructure.restapi;

import com.dtflys.forest.annotation.BaseRequest;
import com.dtflys.forest.annotation.Body;
import com.dtflys.forest.annotation.JSONBody;
import com.dtflys.forest.annotation.Post;
import io.splivo.settlement.app.payment.dto.DoCommonOrderResponseDto;
import io.splivo.settlement.app.payment.dto.DoMultiRechargeResponseDto;
import io.splivo.settlement.app.payment.dto.DoOrderPayResponseDto;
import io.splivo.settlement.common.constant.api.BillServiceApi;
import io.splivo.settlement.infrastructure.dto.request.DoCommonOrderApiRequest;
import io.splivo.settlement.infrastructure.dto.request.DoMultiRechargeApiRequestV2;
import io.splivo.settlement.infrastructure.dto.request.DoOrderPayApiRequest;

/**
 * @author Cyborg
 * @since 2025/10/17 13:54
 */
@BaseRequest(baseURL = "${parkingBillHost}")
public interface ParkingBillRestClient {


    /**
     * 通用下单接口
     *
     * @param request 订单参数
     * @return 订单创建结果
     */
    @Post(url = BillServiceApi.PARKING_BILL_DO_COMMON_ORDER)
    RestResponse<DoCommonOrderResponseDto> doCommonOrder(@Body DoCommonOrderApiRequest request);


    /**
     * 批量充值接口
     * @param request 批量充值参数
     */
    @Post(url = BillServiceApi.PARKING_BILL_DO_MULTI_RECHARGE)
    RestResponse<DoMultiRechargeResponseDto> doMultiRecharge(@JSONBody DoMultiRechargeApiRequestV2 request);


    /**
     * 单笔支付接口
     *
     * @param request 支付参数
     * @return 支付结果
     */
    @Post(url = BillServiceApi.PARKING_BILL_DO_ORDER_PAY)
    RestResponse<DoOrderPayResponseDto> doOrderPay(@Body DoOrderPayApiRequest request);

}