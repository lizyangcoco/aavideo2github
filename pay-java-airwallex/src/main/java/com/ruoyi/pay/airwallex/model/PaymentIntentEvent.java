package com.ruoyi.pay.airwallex.model;

import lombok.Data;

import java.util.Date;

@Data
public class PaymentIntentEvent {
    private String id;
    private String name;
    private String account_id;
    private EventData data;
    private Date created_at;
    private String version;
}
