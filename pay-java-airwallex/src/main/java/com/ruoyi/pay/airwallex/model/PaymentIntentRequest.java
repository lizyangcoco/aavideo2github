package com.ruoyi.pay.airwallex.model;

import lombok.*;
import org.jetbrains.annotations.NotNull;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentIntentRequest {
    // 积分
    private String credits;

    // 单次请求id
    private String request_id;
    // 金额
    private String amount;
    private String currency;
    // 订单编号
    private String merchant_order_id;
    private List<PaymentMethod> available_payment_method_types;
    // 前段跳转路径
    private String return_url;
    // 商品描述
    private String description;


}

