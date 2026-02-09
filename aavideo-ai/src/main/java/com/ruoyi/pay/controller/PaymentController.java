package com.ruoyi.pay.controller;

import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.pay.airwallex.model.PaymentIntentRequest;
import com.ruoyi.pay.data.OrderSnVo;
import com.ruoyi.pay.service.OrderService;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.Customer;
import com.stripe.model.PaymentIntent;
import com.stripe.param.CustomerCreateParams;
import com.stripe.param.PaymentIntentCreateParams;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import com.stripe.Stripe;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;

import static com.ruoyi.common.utils.SecurityUtils.getLoginUser;

@Slf4j
@RestController
@RequestMapping("/pay/stripe")
public class PaymentController {

//    @Value("${stripe.api.key}")
    private String stripeApiKey;
    @Resource
    private OrderService orderService;

    @PostMapping("/checkout/session")
    public ResponseEntity<?> createPaymentIntent(@RequestBody PaymentIntentRequest request) {
        try {
            LoginUser loginUser = getLoginUser();
            String YOUR_DOMAIN = "https://www.futurelabsai.dev";
            Stripe.apiKey = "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";
            OrderSnVo orderSnVo = new OrderSnVo();
            // 1创建业务系统订单数据
            orderSnVo = orderService.intoOrder(loginUser,
                    new BigDecimal(Long.valueOf(request.getCredits())/2),request.getCredits(), request.getRequest_id());
            log.info("{}",orderSnVo);
// 2. 创建 Checkout Session 参数
            SessionCreateParams params = SessionCreateParams.builder()
                    .setMode(SessionCreateParams.Mode.PAYMENT)
                    .setSuccessUrl(YOUR_DOMAIN + "/payment-success")
                    .addLineItem(
                            SessionCreateParams.LineItem.builder()
                                    .setQuantity(Long.valueOf(request.getCredits())/2)
                                    .setPrice("price_1SlXG8H7UjMrp0BBpz5DmrlJ")
                                    .build())
                    // 3. 将内部订单 ID 放入 metadata
                    .putMetadata("order_id", orderSnVo.getOrderSn())
                    .build();

            Session session = Session.create(params);
            log.info("订单1"+orderSnVo.orderSn);
            log.info("订单2"+orderSnVo.getOrderSn());
            log.info("session={};params={}",session,params);
            Map<String, String> response = new HashMap<>();
            response.put("url",session.getUrl());
            response.put("id",session.getId());

            return ResponseEntity.ok(response);

        } catch (StripeException e) {
            Map<String, String> error = new HashMap<>();
            log.info("异常", e.getMessage());
            error.put("error", e.getMessage());
            return ResponseEntity.status(500).body(error);
        }
    }

    // 创建支付意图
//    @PostMapping("/create-payment-intent")
//    public ResponseEntity<?> createPaymentIntent(@RequestBody PaymentRequest request) {
//        try {
//            PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
//                    .setAmount(request.getAmount())
//                    .setCurrency(request.getCurrency())
//                    .setAutomaticPaymentMethods(
//                            PaymentIntentCreateParams.AutomaticPaymentMethods
//                                    .builder()
//                                    .setEnabled(true)
//                                    .build()
//                    )
//                    .putMetadata("product_id", "prod_12345")
//                    .build();
//
//            PaymentIntent intent = PaymentIntent.create(params);
//
//            Map<String, String> response = new HashMap<>();
//            response.put("clientSecret", intent.getClientSecret());
//            return ResponseEntity.ok(response);
//
//        } catch (StripeException e) {
//            Map<String, String> error = new HashMap<>();
//            error.put("error", e.getMessage());
//            return ResponseEntity.status(500).body(error);
//        }
//    }

    // 确认支付状态
    @PostMapping("/confirm-payment")
    public ResponseEntity<?> confirmPayment(@RequestBody ConfirmRequest request) {
        try {
            PaymentIntent intent = PaymentIntent.retrieve(request.getPaymentIntentId());
            Map<String, Object> response = new HashMap<>();
            response.put("status", intent.getStatus());
            response.put("amount", intent.getAmount());
            response.put("currency", intent.getCurrency());
            return ResponseEntity.ok(response);

        } catch (StripeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "无法验证支付: " + e.getMessage());
            return ResponseEntity.status(400).body(error);
        }
    }

    @GetMapping("/payment-status/{paymentIntentId}")
    public ResponseEntity<?> getPaymentStatus(@PathVariable String paymentIntentId) {
        try {
            PaymentIntent paymentIntent = PaymentIntent.retrieve(paymentIntentId);

            Map<String, String> response = new HashMap<>();
            response.put("status", paymentIntent.getStatus());
            response.put("amount", String.valueOf(paymentIntent.getAmount()));
            response.put("currency", paymentIntent.getCurrency());

            return ResponseEntity.ok(response);
        } catch (StripeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(500).body(error);
        }
    }

    // 请求对象
    static class PaymentRequest {
        private Long amount;
        private String currency;
        private String name;
        private String email;

        private BigDecimal credits;

        // Getters and setters
        public Long getAmount() { return amount; }
        public void setAmount(Long amount) { this.amount = amount; }
        public String getCurrency() { return currency; }
        public void setCurrency(String currency) { this.currency = currency; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }


    }

    static class ConfirmRequest {
        private String paymentIntentId;

        public String getPaymentIntentId() {
            return paymentIntentId;
        }

        public void setPaymentIntentId(String paymentIntentId) {
            this.paymentIntentId = paymentIntentId;
        }
    }
}
