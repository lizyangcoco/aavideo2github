package com.ruoyi.pay.airwallex.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CardDetails {
    private String number;
    private String expiry_month;
    private String expiry_year;
    private String cvc;
    private String name;

    // Additional fields from payment_intent.succeeded event
    private Billing billing;
    private String bin;
    private String brand;
    private String card_type;
    private String fingerprint;
    private Boolean is_commercial;
    private String issuer_country_code;
    private String issuer_name;
    private String last4;
    private String number_type;

    @Data
    public static class Billing {
        private Address address;
        private String date_of_birth;
        private String email;
        private String first_name;
        private String last_name;
        private String phone_number;

        @Data
        public static class Address {
            private String city;
            private String country_code;
            private String postcode;
            private String state;
            private String street;
        }
    }
}

