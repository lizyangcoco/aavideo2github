package com.ruoyi.pay.airwallex.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PaymentMethod {
    private String type; // e.g., "card"
    private CardDetails card; // Only if type is "card"
    private String id; // payment_method_id, if tokenized

    @JsonCreator
    public static PaymentMethod fromString(String value) {
        PaymentMethod method = new PaymentMethod();
        method.setType(value);
        return method;
    }

    @JsonValue
    public String toString() {
        return this.type;
    }
}

