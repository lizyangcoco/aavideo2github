package com.ruoyi.pay.controller;

import com.egzosn.pay.ali.api.AliPayConfigStorage;
import com.egzosn.pay.ali.api.AliPayService;
import com.egzosn.pay.ali.bean.AliTransactionType;
import com.egzosn.pay.common.api.PayService;
import com.egzosn.pay.common.bean.PayOrder;
import com.ruoyi.common.utils.AvuUserUtils;
import com.ruoyi.pay.airwallex.model.PaymentIntentRequest;
import com.ruoyi.pay.airwallex.service.AirwallexPaymentService;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.pay.data.OrderSnVo;
import com.ruoyi.pay.service.OrderService;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import static com.ruoyi.common.utils.SecurityUtils.getLoginUser;

/**
 * 支付控制器
 *
 * @author lizyang
 * @date 2025-09-17
 */
@Slf4j
@RestController
@RequestMapping("/pay")
public class PayController {

    @Resource
    private OrderService orderService;
    @PostConstruct
    public void init() {
        Stripe.apiKey = "sk_test_51RZr6wQdeBIsdu7QJHuqAYQ6PD7SJiBI6rQLSVaZuxgoe6Z2HNe4SKQuMx4lpqwS04bLBZawBRIB69bbdlcFWLKB00ewqLl528";
    }

    /**
     * Airwallex香港地区 支付订单创建接口
     *
     * @param request 支付意图请求参数
     * @return 订单信息，包含支付响应数据
     */
    @PostMapping("/hkdPay/overseas")
    public OrderSnVo hkdCreatePay(@RequestBody @Validated PaymentIntentRequest request) {
        // 获取当前登录用户（第三方授权登录用户）
        LoginUser loginUser = getLoginUser();
        return orderService.hkdCreatePay(request, loginUser);
    }


    /**
     * Airwallex香港地区 支付回调接口
     */
    @PostMapping("/hkdPay/return")
    public ResponseEntity<String> hkdPayReturn(@RequestBody Map<String, Object> payload) {
        log.info("Airwallex支付回调处理开始:参数1={}，参数2={}", payload);
        try {

            String eventType = (String) payload.get("name");
            if ("payment_intent.succeeded".equals(eventType)) {
                // 处理支付成功事件
                Map<String, Object> data = (Map<String, Object>) payload.get("data");
                Map<String, Object> object = (Map<String, Object>) data.get("object");

                // 订单信息
                String paymentIntentId = (String) object.get("id");
                // 订单id
                String merchantOrderId = (String) object.get("merchant_order_id");
                String status = (String) object.get("status");
                String amount = String.valueOf(object.get("amount"));
                String currency = (String) object.get("currency");

                // 更新订单状态
                orderService.updateOrderStatus(merchantOrderId, paymentIntentId, status, amount, currency);

                log.info("Airwallex支付成功回调处理完成: 订单号={}, 支付ID={}, 状态={}, 金额={} {}",
                        merchantOrderId, paymentIntentId, status, amount, currency);

                return ResponseEntity.ok("success");
            } else {
                log.warn("收到未处理的Airwallex事件类型: {}", eventType);
                return ResponseEntity.ok("回掉成功");
            }
        } catch (Exception e) {
            log.error("处理Airwallex回调失败", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("error");
        }
    }


    /**
     * 前端调用/pay/alipay/pc/qrcode/details接口，传入商品名称、描述、价格等参数
     * 后端生成二维码链接并返回给前端
     * 前端使用二维码生成库将链接生成二维码展示给用户
     * 用户使用支付宝扫描二维码完成支付
     * 支付完成后，支付宝会回调/pay/alipay/notify接口通知支付结果
     */

    /**
     * 创建业务订单并生成支付宝PC网站扫码支付二维码
     * 返回包含二维码链接和订单信息的JSON
     *
     * @param subject    商品名称
     * @param body       商品描述
     * @param price      支付金额
     * @param outTradeNo 商户订单号，为空则自动生成
     */
    @RequestMapping("/alipay/qrcode")
    public OrderSnVo alipayPcQrCode(@RequestParam String subject,
                                    @RequestParam String body,
                                    @RequestParam BigDecimal price,
                                    @RequestParam(required = false) String outTradeNo,@RequestParam String credits) {
        OrderSnVo orderSnVo = new OrderSnVo();

        // 1创建业务系统订单数据
        LoginUser user = getLoginUser();
        OrderSnVo orderSn = orderService.intoOrder(user, price,credits);


        AliPayConfigStorage aliPayConfigStorage = new AliPayConfigStorage();
        aliPayConfigStorage.setAppId("2021005194603550");
        aliPayConfigStorage.setKeyPublic("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAkJAjrW0Uo0nYfThJ5q5vrSVyVDWuJ5ENh7Y/tDDJIf1alH9NK6tCXIuQxgsbd9yoKoe5txrr9NRdD81fY8db7CngqovQsrGQ34uOEYJHQ69W8NrvPzCdkZFCbvRFfNzg4O7o9usGIobyt3orixVL2dT4uBDIojq95rYMUbK27JiPum+G/oMdIOk1GXbBUA2qPHLrIudPPO2eOfOuKEvmrINdQYOna+JakgtQrl7Otc29Sg570ZvESFIpCWkYTcQrQPPaHYiNx/al5oCxDuCFlqfQIFVdrSZp9qIGSw6NExYocazD7KhMidru+IWPDv4va0fg9efjv76dNO5ci5cA1QIDAQAB");
        aliPayConfigStorage.setKeyPrivate("MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQCDJISM8otaXQk1JzH7WMbweqCXGLI3Ci1iOJHcSL7cP18Ydzd+nFkHBMuife2MTQnwSAIxpuC1WKAttMZY56vpnwbT8x+GzIgT3czZoXvPmrYuZvyD6jcENAYstUBC0SKyyXqJoBGTqcv48CaFfb9dc+A1ZLzLFnQ7Vh3csBlydRUqM+DHV1aEBcrIRqBHdl7iAQNm4OFFwPuQZj2oSvlRY9gZiB48bOfjOUSMLnC3gOT4HUpeRAIBb4olxAz9u/HjccqCi1LuARfwMuhjvPuhRuWF7I9H/x/yY2kH53sRTz5gz6DBDJHMKmQ2eq3k+bf4ODweN/WnDTso8YdQpDDHAgMBAAECggEAW/I1kRDYzWFffEnfzEcBLEf94hIpmVdkXHInKhhC4O75gJDNctKxxK8DCwlZjL3S0wnZp/BFqj/aBlGxo1HDAYhC5EWYfA1Y9vzSjF+hC/x/8Oa58s87BZJoJd5qkK5Ksql6ZZW53Rr2bLILgBqbGi2NLEJV79ntYlDNnRZGsS0NavFmX4ZsJX8DAZkLH7iaYm12sV8SGD53c4TWwlCCH4iJK2m9+zVNS7xFfBYflMUd3KmrcDA4jHO09IMFxTCMLiKB3wSG/T8HioVdU83LsGedCiUYv4TTfTcfb0TjW3hwV1Oq2DdxIGbFoz6JOACq71+myImffXntG+puwtyvyQKBgQDLsxjy95Z4VHgTNO0F/MYT0/eiIvJH+6fm4GLyrlX2v24kDfnAuVUMNMrKPIK0oNJtNQ/VXNqF3+l/U+bvjWZCHRf0M8WGDIxsaRUo/Xkax9SHPZFJ1W/JdJFztcCBw3U3eq85g/xwvsd6zaIvqwXeXgATyHHCGIUo/6M0E+2yBQKBgQCk0FlLGt45tR8OJWX0vqGBkK/Kj2AnAG4L2Igw/ZUikm9sV3HPR71TY11wcTlVZEU7V2S/xNM1iaKD8NAdiEdfJEwqNy5gFt5cThldIsc1xeaOp6ND83CVbmluAwf0U6zG8jpDxYynR3lrgz3yEcLZleGtcK/3PvEcWjEiAbWVWwKBgD4lA6WMd3F6g6+IZA+BkISYFGJ4uuXPFuhO6KEVItDGkjmZsepkIFg6+us8DrxAnDIJEC2NyHUzXK8lz7yhrOLasWYlLUu6JFUmsffxbLMI6APieqLF5PbXA1ED0BlGokosuayYYbmb2ovSlHpqeL3ge7GNY3dNt8JMS2Ql+ExpAoGBAJdY1IbJl4R6tJfy89t6KymlyihC3VMza9ro7re+RfNHcZaV/mcQQ+WNe8LD1ph5ybGioVwQzLt/NoPe4d4cxR2zYVXq8mU+2tb8yQHj6/ePUhdyDdVaeepfR+XEVsuhAyp2SdbuVClQ00lNbdcbREk2/9SbhJuRayxUDoZh93O9AoGBAMK8yg0YzdmiUyRBvMwCuSNgDYE2GLsSildcX1oACcOcwYAkgfo0Y6p4eQUBB57k21r/PBwCTlezBMMtaARkym6OZnjt21ntaUIM7NUmd1LnIkWYVU1Msv9rThOL4qVTreSCaldTn4WeUUpD+9uQH0Z/PYChYkJwx5iy+5autA0c");
        aliPayConfigStorage.setNotifyUrl("https://www.imagine-future.cn/prod-api/pay/alipay/return");
        aliPayConfigStorage.setReturnUrl("https://www.imagine-future.cn/pay/index");


        aliPayConfigStorage.setSignType("RSA2");
        aliPayConfigStorage.setTest(false);

//        aliPayConfigStorage.setSeller("收款账号");
        aliPayConfigStorage.setInputCharset("utf-8");
        AliPayService aliPayService = new AliPayService(aliPayConfigStorage);
//        // 2调用支付宝支付服务生成二维码
        PayOrder payOrder = new PayOrder();
        payOrder.setSubject(subject);
        payOrder.setBody(body);
        payOrder.setPrice(price);
        payOrder.setOutTradeNo(orderSn.getOrderSn());
        payOrder.setTransactionType(AliTransactionType.PAGE); // 手机网站支付

        String qrCodeUrl = aliPayService.toPay(payOrder);

//        String qrCodeUrl = aliPayService.pcQrPay(subject, body, price, outTradeNo);

        // 创建支付服务


//
        orderSnVo.setQrCodeUrl(qrCodeUrl);
        orderSnVo.setOutTradeNo(orderSn.getOutTradeNo());
        orderSnVo.setOrderAmount(price);
        return orderSnVo;
    }


    /**
     * 支付宝异步回调通知
     */
    @RequestMapping("/alipay/notify")
    public String alipayNotify(HttpServletRequest request) {
        // 创建支付配置存储
        AliPayConfigStorage aliPayConfigStorage = new AliPayConfigStorage();
        aliPayConfigStorage.setKeyPublic("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAwRCNdlDr6IY3QXomS1dQkWGlQujcAl4eIa5akowQ2cE5x81GdIuhatj92vt2+spljXh7hFkU7r00XVDqBpKIUi9JcPV2Jj7/9O927+GoI9s/TSCnlBZEf7Ajfg5LuwcS63jasOBi9GOkDOKZ6TgMR6q3Ry0l2+veqR4IbVANqu9wOdPJZuEZnU0Wg8F5I2/+L3920Nwn09xPHfZTS8/SxATGxcsniKLPTG8QeXOHh3MP1ForVNpSasr2jivf2ajZ4FojNIMwgrDWoDoNZ9FCgBIkXZkqepiYYdL+/TZf4PN2+NG5s/EUijyBvN/3XGUg9+m/CriC+jq9C8UrLW/W9wIDAQAB");
        aliPayConfigStorage.setSignType("RSA2");
        aliPayConfigStorage.setInputCharset("UTF-8");

        // 创建支付服务
        PayService payService = new AliPayService(aliPayConfigStorage);
        Map<String, Object> params = new HashMap<>();
        try {
            params = payService.getParameter2Map(request.getParameterMap(), request.getInputStream());

        } catch (Exception e) {
            e.printStackTrace();
        }
        // 获取回调参数

        // 验证回调签名
        if (payService.verify(params)) {
            // 处理支付成功的业务逻辑
            String tradeNo = (String) params.get("trade_no"); // 支付宝交易号
            String outTradeNo = (String) params.get("out_trade_no"); // 商户订单号
            String tradeStatus = (String) params.get("trade_status"); // 交易状态

            if ("TRADE_SUCCESS".equals(tradeStatus) || "TRADE_FINISHED".equals(tradeStatus)) {
                // 支付成功，处理业务逻辑
                System.out.println("支付成功，订单号：" + outTradeNo + "，支付宝交易号：" + tradeNo);
                // TODO: 更新订单状态等业务处理


                return "success";
            }
        } else {
            System.out.println("支付宝回调签名验证失败");
        }

        return "fail";
    }

    /**
     * 支付宝同步回调通知
     */
    @RequestMapping("/alipay/return")
    public String alipayReturn(HttpServletRequest request) throws IOException {
        // 创建支付配置存储
        AliPayConfigStorage aliPayConfigStorage = new AliPayConfigStorage();
        //普通公钥方式与证书公钥方式为两者取其一的方式
        aliPayConfigStorage.setKeyPublic("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAkJAjrW0Uo0nYfThJ5q5vrSVyVDWuJ5ENh7Y/tDDJIf1alH9NK6tCXIuQxgsbd9yoKoe5txrr9NRdD81fY8db7CngqovQsrGQ34uOEYJHQ69W8NrvPzCdkZFCbvRFfNzg4O7o9usGIobyt3orixVL2dT4uBDIojq95rYMUbK27JiPum+G/oMdIOk1GXbBUA2qPHLrIudPPO2eOfOuKEvmrINdQYOna+JakgtQrl7Otc29Sg570ZvESFIpCWkYTcQrQPPaHYiNx/al5oCxDuCFlqfQIFVdrSZp9qIGSw6NExYocazD7KhMidru+IWPDv4va0fg9efjv76dNO5ci5cA1QIDAQAB");
        aliPayConfigStorage.setKeyPrivate("MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQCDJISM8otaXQk1JzH7WMbweqCXGLI3Ci1iOJHcSL7cP18Ydzd+nFkHBMuife2MTQnwSAIxpuC1WKAttMZY56vpnwbT8x+GzIgT3czZoXvPmrYuZvyD6jcENAYstUBC0SKyyXqJoBGTqcv48CaFfb9dc+A1ZLzLFnQ7Vh3csBlydRUqM+DHV1aEBcrIRqBHdl7iAQNm4OFFwPuQZj2oSvlRY9gZiB48bOfjOUSMLnC3gOT4HUpeRAIBb4olxAz9u/HjccqCi1LuARfwMuhjvPuhRuWF7I9H/x/yY2kH53sRTz5gz6DBDJHMKmQ2eq3k+bf4ODweN/WnDTso8YdQpDDHAgMBAAECggEAW/I1kRDYzWFffEnfzEcBLEf94hIpmVdkXHInKhhC4O75gJDNctKxxK8DCwlZjL3S0wnZp/BFqj/aBlGxo1HDAYhC5EWYfA1Y9vzSjF+hC/x/8Oa58s87BZJoJd5qkK5Ksql6ZZW53Rr2bLILgBqbGi2NLEJV79ntYlDNnRZGsS0NavFmX4ZsJX8DAZkLH7iaYm12sV8SGD53c4TWwlCCH4iJK2m9+zVNS7xFfBYflMUd3KmrcDA4jHO09IMFxTCMLiKB3wSG/T8HioVdU83LsGedCiUYv4TTfTcfb0TjW3hwV1Oq2DdxIGbFoz6JOACq71+myImffXntG+puwtyvyQKBgQDLsxjy95Z4VHgTNO0F/MYT0/eiIvJH+6fm4GLyrlX2v24kDfnAuVUMNMrKPIK0oNJtNQ/VXNqF3+l/U+bvjWZCHRf0M8WGDIxsaRUo/Xkax9SHPZFJ1W/JdJFztcCBw3U3eq85g/xwvsd6zaIvqwXeXgATyHHCGIUo/6M0E+2yBQKBgQCk0FlLGt45tR8OJWX0vqGBkK/Kj2AnAG4L2Igw/ZUikm9sV3HPR71TY11wcTlVZEU7V2S/xNM1iaKD8NAdiEdfJEwqNy5gFt5cThldIsc1xeaOp6ND83CVbmluAwf0U6zG8jpDxYynR3lrgz3yEcLZleGtcK/3PvEcWjEiAbWVWwKBgD4lA6WMd3F6g6+IZA+BkISYFGJ4uuXPFuhO6KEVItDGkjmZsepkIFg6+us8DrxAnDIJEC2NyHUzXK8lz7yhrOLasWYlLUu6JFUmsffxbLMI6APieqLF5PbXA1ED0BlGokosuayYYbmb2ovSlHpqeL3ge7GNY3dNt8JMS2Ql+ExpAoGBAJdY1IbJl4R6tJfy89t6KymlyihC3VMza9ro7re+RfNHcZaV/mcQQ+WNe8LD1ph5ybGioVwQzLt/NoPe4d4cxR2zYVXq8mU+2tb8yQHj6/ePUhdyDdVaeepfR+XEVsuhAyp2SdbuVClQ00lNbdcbREk2/9SbhJuRayxUDoZh93O9AoGBAMK8yg0YzdmiUyRBvMwCuSNgDYE2GLsSildcX1oACcOcwYAkgfo0Y6p4eQUBB57k21r/PBwCTlezBMMtaARkym6OZnjt21ntaUIM7NUmd1LnIkWYVU1Msv9rThOL4qVTreSCaldTn4WeUUpD+9uQH0Z/PYChYkJwx5iy+5autA0c");
        aliPayConfigStorage.setTest(false);
//        aliPayConfigStorage.setSeller("收款账号");
        aliPayConfigStorage.setInputCharset("utf-8");
        aliPayConfigStorage.setSignType("RSA2");

        // 创建支付服务
        PayService payService = new AliPayService(aliPayConfigStorage);

//        Map<String, Object> params = payService.getParameter2Map(request.getParameterMap(), request.getInputStream());
//

        /*-----------/条码付 声波付-------------------*/

        /*-----------回调处理-------------------*/
//        HttpServletRequest request
        Map<String, Object> params  = payService.getParameter2Map(request.getParameterMap(), request.getInputStream());
        // 获取回调参数
        log.info("支付回调：{}",params);
        // 验证回调签名
        if (payService.verify(params)) {
            // 处理支付成功的业务逻辑
            String tradeNo = (String) params.get("trade_no"); // 支付宝交易号
            String outTradeNo = (String) params.get("out_trade_no"); // 商户订单号
            String tradeStatus = (String) params.get("trade_status"); // 交易状态
            String invoiceAmount = (String) params.get("invoice_amount");
            if ("TRADE_SUCCESS".equals(tradeStatus) || "TRADE_FINISHED".equals(tradeStatus)) {
                // 支付成功，处理业务逻辑
                System.out.println("支付成功，订单号：" + outTradeNo + "，支付宝交易号：" + tradeNo);
                // 更新订单状态
                orderService.updateOrderStatus(outTradeNo, tradeNo, tradeStatus, invoiceAmount, "CN");

                log.info("支付成功回调处理完成: 订单号={}, 支付ID={}, 状态={}, 金额={} {}",
                        outTradeNo, tradeNo, tradeStatus, invoiceAmount, "CN");

                return "支付成功页面";
            }
        } else {
            System.out.println("支付宝回调签名验证失败");
        }

        return "支付失败页面";
    }

    /**
     * 支付宝h5页面支付接口
     */
    @RequestMapping("/alipay/h5")
    public String alipayH5(HttpServletRequest request, HttpServletResponse response) {
        // 创建支付配置存储
        AliPayConfigStorage aliPayConfigStorage = new AliPayConfigStorage();
        aliPayConfigStorage.setAppId("应用ID");
        aliPayConfigStorage.setPid("合作者ID");
        aliPayConfigStorage.setKeyPrivate("应用私钥");
        aliPayConfigStorage.setKeyPublic("支付宝公钥");
        aliPayConfigStorage.setNotifyUrl("异步回调地址");
        aliPayConfigStorage.setReturnUrl("同步回调地址");
        aliPayConfigStorage.setSignType("RSA2");
        aliPayConfigStorage.setInputCharset("UTF-8");
        // 是否为测试环境
        aliPayConfigStorage.setTest(false);

        // 创建支付服务
        PayService payService = new AliPayService(aliPayConfigStorage);

        // 创建支付订单
        PayOrder payOrder = new PayOrder();
        payOrder.setSubject("商品名称");
        payOrder.setBody("商品描述");
        payOrder.setPrice(BigDecimal.valueOf(0.01)); // 金额，单位元
        payOrder.setOutTradeNo(UUID.randomUUID().toString().replace("-", "")); // 商户订单号
        payOrder.setTransactionType(AliTransactionType.WAP); // 手机网站支付

        // 跳转到支付页面
        return payService.toPay(payOrder);
    }

    @PostMapping("/stripe/create-payment-intent")
    public ResponseEntity<?> createPaymentIntent(@RequestBody PaymentController.PaymentRequest request) {
        try {
            PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                    .setAmount(request.getAmount())
                    .setCurrency(request.getCurrency())
                    .setAutomaticPaymentMethods(
                            PaymentIntentCreateParams.AutomaticPaymentMethods
                                    .builder()
                                    .setEnabled(true)
                                    .build()
                    )
                    // 添加元数据
                    .putMetadata("customer_name", request.getName())
                    .putMetadata("customer_email", request.getEmail())
                    .putMetadata("product_id", "prod_12345")
                    .build();

            PaymentIntent intent = PaymentIntent.create(params);

            Map<String, String> response = new HashMap<>();
            response.put("clientSecret", intent.getClientSecret());
            response.put("paymentIntentId", intent.getId()); // 返回 paymentIntentId
            return ResponseEntity.ok(response);

        } catch (StripeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(500).body(error);
        }
    }

}
