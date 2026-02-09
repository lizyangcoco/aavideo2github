package com.ruoyi.pay.airwallex.model;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
public class PaymentIntentResponse {
    private String id;
    private String status;

    private String request_id;
    private BigDecimal amount;
    private String currency;
    private String client_secret;
    private String merchant_order_id;
    private List<PaymentMethod> available_payment_method_types;
    private String next_action_url;
    private String descriptor;
    private BigDecimal captured_amount;

    private Date created_at;

    private Date updated_at;

    private String return_url;

    private BigDecimal base_amount;

    private String base_currency;

    private BigDecimal original_amount;

    private String original_currency;

    // Add other fields as needed
}
