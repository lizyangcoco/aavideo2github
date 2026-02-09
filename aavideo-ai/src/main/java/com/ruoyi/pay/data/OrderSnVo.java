package com.ruoyi.pay.data;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.pay.airwallex.model.PaymentIntentResponse;
import com.stripe.model.checkout.Session;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.math.BigDecimal;
import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderSnVo {

    @ApiModelProperty(value = "订单编号")
    public String orderSn;

    @ApiModelProperty(value = "下单时间")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @ApiModelProperty(value = "二维码链接")
    private String qrCodeUrl;

    @ApiModelProperty(value = "订单号")
    private String outTradeNo;

    @ApiModelProperty(value = "订单金额")
    private BigDecimal orderAmount;

    @ApiModelProperty(value = "香港海外支付信息")
    private PaymentIntentResponse paymentIntentResponse;

    @ApiModelProperty(value = "海外支付")
    private Session session;

}
