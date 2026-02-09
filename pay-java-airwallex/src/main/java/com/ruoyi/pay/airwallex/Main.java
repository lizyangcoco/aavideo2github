package com.ruoyi.pay.airwallex;

import com.ruoyi.pay.airwallex.client.AirwallexApiClient;
import com.ruoyi.pay.airwallex.client.exception.AirwallexApiException;
import com.ruoyi.pay.airwallex.model.PaymentIntentRequest;
import com.ruoyi.pay.airwallex.model.PaymentIntentResponse;
import com.ruoyi.pay.airwallex.service.AirwallexPaymentServiceImpl;
import com.ruoyi.pay.airwallex.service.AirwallexPaymentService;
import lombok.extern.slf4j.Slf4j;

import java.util.UUID;

@Slf4j
public class Main {

    // Replace with your actual Airwallex Client ID and API Key
//    private static final String CLIENT_ID = "SHcGP6IwShuOEDGPmMQhsA";
//    private static final String API_KEY = "401a47c0947b15be1dcae85048a3c847c9af8da9293754355ebfd1eb3f553ef56f589bc080f0e90d0b56b7294f138db5";
    private static final String CLIENT_ID = "7RTXr4sZRq2SMCqwEwhBug";
    private static final String API_KEY = "abf0787ede835d722678ca277fd0597efda1d1e82b33bd319ecdda64ac1f8540ce6a60fee74a022f5986ba438b992454";
    private static final boolean IS_SANDBOX = true; // Set to false for production

    public static void main(String[] args) {
        if (CLIENT_ID == null || API_KEY == null) {
            log.error("AIRWALLEX_CLIENT_ID and AIRWALLEX_API_KEY environment variables must be set.");
            return;
        }

        AirwallexApiClient apiClient = new AirwallexApiClient(CLIENT_ID, API_KEY, IS_SANDBOX);
        AirwallexPaymentService paymentService = new AirwallexPaymentServiceImpl(apiClient);

        try {
            // Step 1: Create Payment Intent
            log.info("\n--- Step 1: Creating Payment Intent ---");
            String merchantOrderId = "order-" + UUID.randomUUID().toString();
            String requestId = UUID.randomUUID().toString();
            PaymentIntentRequest createRequest = PaymentIntentRequest.builder()
                    .request_id(requestId)
                    .amount("100.00")
                    .currency("HKD")
                    .merchant_order_id(merchantOrderId)
                    .return_url("https://www.example.com/return") // Your return URL
                    .description("Test payment for order " + merchantOrderId)
                    .build();

            PaymentIntentResponse paymentIntent = paymentService.createPaymentIntent(createRequest);
            log.info("Payment Intent Created: ID = {}, Status = {}, Client Secret = {}",
                    paymentIntent.getId(), paymentIntent.getStatus(), paymentIntent.getClient_secret());

//

        } catch (AirwallexApiException e) {
            log.error("Airwallex API Error: Status Code = {}, Error Code = {}, Details = {}, Message = {}",
                    e.getStatusCode(), e.getErrorCode(), e.getErrorDetails(), e.getMessage());
        } catch (Exception e) {
            log.error("An unexpected error occurred: {}", e.getMessage(), e);
        }
    }
}

