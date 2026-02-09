package com.ruoyi.pay.airwallex.model;

import lombok.Data;

@Data
public class ErrorResponse {
    private String code;
    private String message;
    private String source;
    private String request_id;
}

