package com.ruoyi.pay.airwallex.model;

import lombok.Data;

@Data
public class AuthenticationResponse {
    private String token;
    private Long expires_in;

    private String expires_at;
}

