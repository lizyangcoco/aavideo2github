package com.ruoyi.pay.airwallex.model;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
public class PaymentIntentObject {
    private String id;
    private String status;
    private String request_id;
    private BigDecimal amount;
    private String currency;
    private String descriptor;
    private String merchant_order_id;
    private BigDecimal captured_amount;
    private Date created_at;
    private Date updated_at;
    private BigDecimal base_amount;
    private String base_currency;
    private AdditionalInfo additional_info;
    private LatestPaymentAttempt latest_payment_attempt;
    private Order order;
    private PaymentMethodOptions payment_method_options;
    private RiskControlOptions risk_control_options;

    @Data
    public static class AdditionalInfo {
        private EnhancedSchemeData enhanced_scheme_data;
    }

    @Data
    public static class EnhancedSchemeData {
        private Customer customer;
        private String customer_tax_identifier;
        private BigDecimal duty_amount;
        private String invoice_reference;
        private BigDecimal local_tax_amount;
        private String merchant_reference;
        private String merchant_tax_identifier;
        private BigDecimal national_tax_amount;
        private List<Product> products;
        private Shipping shipping;
        private String summary_commodity_code;
        private BigDecimal total_tax_amount;
        private String vat_invoice_reference;

        @Data
        public static class Customer {
            private String first_name;
            private String last_name;
            private String reference;
        }

        @Data
        public static class Product {
            private String code;
            private String commodity_code;
            private String desc;
            private BigDecimal discount_amount;
            private Integer quantity;
            private BigDecimal tax_percent;
            private BigDecimal total_amount;
            private BigDecimal total_tax_amount;
            private String unit;
            private BigDecimal unit_price;
        }

        @Data
        public static class Shipping {
            private Address address;
            private String date;
            private BigDecimal fee_amount;
            private String from_postcode;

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

    @Data
    public static class LatestPaymentAttempt {
        private BigDecimal amount;
        private AuthenticationData authentication_data;
        private String authorization_code;
        private BigDecimal captured_amount;
        private Date created_at;
        private String currency;
        private String id;
        private String merchant_order_id;
        private String payment_intent_id;
        private PaymentMethod payment_method;
        private PaymentMethodOptions payment_method_options;
        private String provider_original_response_code;
        private String provider_transaction_id;
        private BigDecimal refunded_amount;
        private String settle_via;
        private String status;
        private Date updated_at;

        @Data
        public static class AuthenticationData {
            private String avs_result;
            private String cvc_code;
            private String cvc_result;
            private DsData ds_data;
            private FraudData fraud_data;

            @Data
            public static class DsData {
                private Integer retry_count_for_auth_decline;
            }

            @Data
            public static class FraudData {
                private String action;
                private List<RiskFactor> risk_factors;
                private String score;

                @Data
                public static class RiskFactor {
                    private String description;
                }
            }
        }
    }

    @Data
    public static class Order {
        private List<OrderProduct> products;
        private String type;

        @Data
        public static class OrderProduct {
            private String code;
            private String desc;
            private String name;
            private Integer quantity;
            private String sku;
            private String type;
            private BigDecimal unit_price;
            private String url;
        }
    }

    @Data
    public static class PaymentMethodOptions {
        private Card card;

        @Data
        public static class Card {
            private String authorization_type;
            private RiskControl risk_control;

            @Data
            public static class RiskControl {
                private Boolean skip_risk_processing;
            }
        }
    }

    @Data
    public static class RiskControlOptions {
        private Boolean skip_risk_processing;
    }
}
