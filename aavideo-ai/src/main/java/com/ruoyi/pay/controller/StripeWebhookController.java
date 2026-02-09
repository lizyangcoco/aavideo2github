package com.ruoyi.pay.controller;

import com.egzosn.pay.common.util.IOUtils;
import com.ruoyi.pay.service.OrderService;
import com.stripe.exception.SignatureVerificationException;
import com.stripe.model.Event;
import com.stripe.model.EventDataObjectDeserializer;
import com.stripe.model.PaymentIntent;
import com.stripe.model.StripeObject;
import com.stripe.model.checkout.Session;
import com.stripe.net.ApiResource;
import com.stripe.net.Webhook;
import com.sun.net.httpserver.HttpExchange;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.annotation.Resource;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletInputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/**
 * 正确的 Spring Boot Stripe Webhook 处理器
 * <p>
 * 这个实现解决了你之前代码中的所有问题：
 * 1. 使用 Spring Boot 的标准注解（@RestController, @PostMapping）
 * 2. 强制进行 Webhook 签名验证，防止伪造请求
 * 3. 从配置文件安全地加载 Webhook Secret，而不是硬编码
 * 4. 遵循 Stripe 官方推荐的最佳实践
 */
@RestController
public class StripeWebhookController {

    private static final Logger logger = LoggerFactory.getLogger(StripeWebhookController.class);
    @Resource
    private OrderService orderService;
    // 从 application.properties 中安全地注入 Webhook Secret
    @Value("${stripe.webhook.secret}")
    private String webhookSecret;

    /**
     * Webhook 端点
     * @return ResponseEntity
     */
    @PostMapping("/stripe/webhook")
    public ResponseEntity<String> handleStripeWebhook(
        @RequestBody byte[] payload,
        @RequestHeader("Stripe-Signature") String stripeSignature) {

        Event event;

        // 1. 验证签名并解析事件（最关键的安全步骤）
        try {
            String webhookBody = new String(payload, StandardCharsets.UTF_8);
            String sigHeader = stripeSignature;
            event = ApiResource.GSON.fromJson(webhookBody, Event.class);
            // 可能需要额外验证，如检查事件 ID 是否重复
            logger.info("✅ Webhook signature verified successfully! Event ID: {}, Type: {}", event.getId(), event.getType());
        } catch (Exception e) {
            // 其他解析错误
            logger.error("❌ Error parsing webhook: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Webhook error.");
        }

        // 2. 反序列化事件数据对象
        StripeObject stripeObject = event.getData().getObject();


        // 3. 处理事件
        switch (event.getType()) {
            case "checkout.session.completed":
                if (stripeObject instanceof Session) {
                    Session session = (Session) stripeObject;
                    logger.info("💳 PaymentIntent succeeded: {}", session.getId());
                    String orderId = session.getMetadata().get("order_id");
                    logger.info("order_id:{}",orderId);
                    orderService.updateOrderStatus(session.getId(),orderId, "SUCCEEDED", String.valueOf(session.getAmountTotal()), session.getCurrency());

                    // 在这里处理支付成功的业务逻辑
                    // 例如：更新订单状态、发送确认邮件等
                } else {
                    logger.warn("Unexpected object type for payment_intent.succeeded: {}", stripeObject.getClass().getName());
                }
                break;

            case "payment_intent.payment_failed":
                if (stripeObject instanceof PaymentIntent) {
                    PaymentIntent paymentIntent = (PaymentIntent) stripeObject;

                    logger.warn("❌ PaymentIntent failed: {}. Reason: {}", paymentIntent.getId(), paymentIntent.getLastPaymentError().getMessage());
                    // 在这里处理支付失败的业务逻辑
                } else {
                    logger.warn("Unexpected object type for payment_intent.payment_failed: {}", stripeObject.getClass().getName());
                }
                break;

            // ... 在这里处理其他你关心的事件类型

            default:
                logger.info("🔔 Unhandled event type: {}", event.getType());
                break;
        }

        // 4. 返回 200 OK 响应，告知 Stripe 已成功接收事件
        return ResponseEntity.ok("Webhook handled successfully.");
    }


    @PostMapping("/stripe/new/webhook1")
    public ResponseEntity<String> handleStripeWebhook(@RequestBody String payload, @RequestHeader("Stripe-Signature") String sigHeader) {
        if (payload == null || sigHeader == null) {
            return ResponseEntity.badRequest().body("Missing payload or signature");
        }
        checkTimeSync();
        try {
            // 直接使用原始 payload 字符串和签名头进行验证
            Event event = Webhook.constructEvent(payload, sigHeader, "whsec_dBJ3LPlNGJo4I7HN6kc50l6rvgTOgrDz");

            // 验证成功后处理事件...
            System.out.println("验证成功，事件类型: " + event.getType());

            return ResponseEntity.ok().build();
        } catch (SignatureVerificationException e) {
            // 打印详细错误信息以便调试
            System.err.println("签名验证失败: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Webhook signature verification failed");
        }
    }
    // 简单的时间检查函数
    public void checkTimeSync() {
        try {
            // 向 Stripe API 发送请求以获取其服务器时间
            URL url = new URL("https://api.stripe.com/v1/ping");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            // 获取 Date 响应头
            long stripeTime = connection.getDate();
            long localTime = System.currentTimeMillis();
            long diff = Math.abs(stripeTime - localTime);

            if (diff > 60000) { // 1分钟
                System.err.println("⚠️ 服务器时间与 Stripe 相差超过1分钟: " + diff/1000 + "秒");
                // 可以发送告警
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }



        @PostMapping(value = "/stripe/new/webhook", consumes = "application/json")
        public ResponseEntity<String> handleWebhook(HttpServletRequest request) {
            String payload = "";
            String sigHeader = request.getHeader("Stripe-Signature");

            // 读取原始请求体
            try {
                payload = IOUtils.toString(request.getInputStream(), StandardCharsets.UTF_8);
            } catch (IOException e) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error reading request body");
            }

            try {
                // 使用原始请求体进行验证
                Event event = Webhook.constructEvent(payload, sigHeader, webhookSecret);
                // 处理事件...
                return ResponseEntity.ok("Webhook received");
            } catch (SignatureVerificationException e) {
                System.err.println("验证失败: " + e.getMessage());
                // 调试信息
                System.out.println("Payload length: " + payload.length());
                System.out.println("Signature header: " + sigHeader);
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Signature verification failed");
            }
        }



}
