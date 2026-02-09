package com.ruoyi.pay.airwallex.service;

import com.ruoyi.pay.airwallex.client.AirwallexApiClient;
import com.ruoyi.pay.airwallex.client.exception.AirwallexApiException;
import com.ruoyi.pay.airwallex.model.ConfirmPaymentRequest;
import com.ruoyi.pay.airwallex.model.PaymentIntentRequest;
import com.ruoyi.pay.airwallex.model.PaymentIntentResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
public class AirwallexPaymentServiceImpl implements AirwallexPaymentService {

    private static final String CLIENT_ID = "7RTXr4sZRq2SMCqwEwhBug";
    private static final String API_KEY = "abf0787ede835d722678ca277fd0597efda1d1e82b33bd319ecdda64ac1f8540ce6a60fee74a022f5986ba438b992454";
    private static final boolean IS_SANDBOX = true; // Set to false for production
    private final AirwallexApiClient apiClient;


    public AirwallexPaymentServiceImpl(AirwallexApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Override
    public PaymentIntentResponse createPaymentIntent(PaymentIntentRequest request) {
        log.info("Creating payment intent for merchant order ID: {}", request.getMerchant_order_id());
        // Airwallex API endpoint for creating payment intents
        String path = "/pa/payment_intents/create";
        return apiClient.post(path, request, PaymentIntentResponse.class);
    }

    @Override
    public PaymentIntentResponse confirmPaymentIntent(String paymentIntentId, ConfirmPaymentRequest request) {
        log.info("Confirming payment intent with ID: {}", paymentIntentId);
        // Airwallex API endpoint for confirming payment intents
        String path = String.format("/pa/payment_intents/%s/confirm", paymentIntentId);
        return apiClient.post(path, request, PaymentIntentResponse.class);
    }

    @Override
    public PaymentIntentResponse retrievePaymentIntent(String paymentIntentId) {
        log.info("Retrieving payment intent with ID: {}", paymentIntentId);
        // Airwallex API endpoint for retrieving payment intents
        String path = String.format("/pa/payment_intents/%s", paymentIntentId);
        return apiClient.get(path, PaymentIntentResponse.class);
    }

    @Override
    public PaymentIntentResponse createPayOrder(PaymentIntentRequest request) {


        AirwallexApiClient apiClient = new AirwallexApiClient(CLIENT_ID, API_KEY, IS_SANDBOX);
        AirwallexPaymentService paymentService = new AirwallexPaymentServiceImpl(apiClient);

        try {
            // 1构建支付订单信息
            PaymentIntentRequest createRequest = PaymentIntentRequest.builder()
                    .request_id(request.getRequest_id())
                    .amount(request.getAmount())
                    .currency("HKD")
                    .merchant_order_id(request.getMerchant_order_id())
                    //.payment_method(paymentMethod)
                    .return_url(request.getReturn_url())
                    .description(request.getDescription() + request.getMerchant_order_id())
                    .build();

            PaymentIntentResponse paymentIntent = paymentService.createPaymentIntent(createRequest);
            log.info("Payment Intent Created: ID = {}, Status = {}, Client Secret = {}", paymentIntent.getId(), paymentIntent.getStatus(), paymentIntent.getClient_secret());
            return paymentIntent;

        } catch (AirwallexApiException e) {
            log.error("发起支付失败: Status Code = {}, Error Code = {}, Details = {}, Message = {}", e.getStatusCode(), e.getErrorCode(), e.getErrorDetails(), e.getMessage());
            return null;
        } catch (Exception e) {
            log.error("发起支付异常: {}", e.getMessage(), e);
            return null;
        }


    }

}

