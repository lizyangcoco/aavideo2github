package com.ruoyi.pay.airwallex.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthenticationRequest {
    private String client_id;
    private String api_key;
}

