package com.ruoyi.pay.airwallex.service;

import com.ruoyi.pay.airwallex.model.ConfirmPaymentRequest;
import com.ruoyi.pay.airwallex.model.PaymentIntentRequest;
import com.ruoyi.pay.airwallex.model.PaymentIntentResponse;

public interface AirwallexPaymentService {

    /**
     * Creates a payment intent with Airwallex.
     * @param request PaymentIntentRequest containing details for the payment.
     * @return PaymentIntentResponse with payment intent details.
     */
    PaymentIntentResponse createPaymentIntent(PaymentIntentRequest request);

    /**
     * Confirms a payment intent with Airwallex.
     * @param paymentIntentId The ID of the payment intent to confirm.
     * @param request ConfirmPaymentRequest containing details for confirmation.
     * @return PaymentIntentResponse with updated payment intent details.
     */
    PaymentIntentResponse confirmPaymentIntent(String paymentIntentId, ConfirmPaymentRequest request);

    /**
     * Retrieves the status of a payment intent from Airwallex.
     * @param paymentIntentId The ID of the payment intent to retrieve.
     * @return PaymentIntentResponse with current payment intent details.
     */
    PaymentIntentResponse retrievePaymentIntent(String paymentIntentId);

    // 创建支付订单
    PaymentIntentResponse createPayOrder(PaymentIntentRequest request);
}

