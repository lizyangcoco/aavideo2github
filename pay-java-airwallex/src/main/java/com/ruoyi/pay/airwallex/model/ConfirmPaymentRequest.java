package com.ruoyi.pay.airwallex.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ConfirmPaymentRequest {
    private String request_id;
    private String client_secret;
    private String payment_method_id;
    private String return_url;
    // Add other fields as needed, e.g., customer_id, metadata
}

