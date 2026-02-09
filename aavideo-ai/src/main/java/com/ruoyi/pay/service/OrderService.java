package com.ruoyi.pay.service;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.pay.airwallex.model.PaymentIntentRequest;
import com.ruoyi.pay.data.OrderSnVo;
import com.ruoyi.pay.domain.AvuOrder;
import com.stripe.exception.StripeException;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * @author lizyang
 * @date 2025-09-17
 */
public interface OrderService {


    /**
     * 创建香港订单
     *
     * @param request 请求参数
     * @return 订单信息
     */
    OrderSnVo hkdCreatePay(PaymentIntentRequest request, LoginUser user);

    OrderSnVo stripeCreatePay(PaymentIntentRequest request, LoginUser user) throws StripeException;
    /**
     * 更新订单状态
     *
     * @param merchantOrderId 订单号
     * @param paymentIntentId 支付ID
     * @param status          订单状态
     * @param amount          支付金额
     * @param currency        币种
     */
    void updateOrderStatus(String paymentIntentId, String merchantOrderId, String status, String amount, String currency);


    void updateOrderStatus(String paymentIntentId, String status, String amount, String currency);

    /**
     * 创建本地订单
     *
     * @param loginUser 登录用户
     * @param price     支付金额
     * @return 订单信息
     */
    OrderSnVo intoOrder(LoginUser loginUser, BigDecimal price, String credits);

    OrderSnVo intoOrder(LoginUser loginUser, BigDecimal price, String credits,String payOrderNo);


    List<AvuOrder> selectOrderList(AvuOrder order);

    AvuOrder selectOrderById(Long id);

    AvuOrder selectOrderBySn(String sn);

    AvuOrder selectOrderByPaymentId(String paymentId);

    @Transactional
    AjaxResult createOrder(AvuOrder order);

    @Transactional
    int updateOrderPayment(AvuOrder order);

    @Transactional
    int cancelOrder(Long id, String reason);

    Map<String, Object> getOrderStats(String memberId);
}
