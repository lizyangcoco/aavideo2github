package com.ruoyi.pay.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.pay.airwallex.model.PaymentIntentRequest;
import com.ruoyi.pay.airwallex.model.PaymentIntentResponse;
import com.ruoyi.pay.airwallex.service.AirwallexPaymentService;
import com.ruoyi.pay.data.OrderSnVo;
import com.ruoyi.pay.data.OrderVO;
import com.ruoyi.pay.domain.AvuOrder;
import com.ruoyi.pay.domain.OrderEntity;
import com.ruoyi.pay.mapper.AvuOrderMapper;
import com.ruoyi.pay.mapper.OrderMapper;
import com.ruoyi.pay.service.OrderService;
import com.ruoyi.system.domain.dto.ConsumePoint;
import com.ruoyi.system.service.impl.AvuUserPointServiceImpl;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;

import static com.ruoyi.common.utils.SecurityUtils.getLoginUser;

/**
 * @author lizyang
 * @date 2025-09-17
 */

@Slf4j
@Service
public class OrderServiceImpl implements OrderService {

    @Resource
    private OrderMapper orderMapper;
    @Resource
    private AirwallexPaymentService paymentService;

    @Resource
    private AvuUserPointServiceImpl avuUserPointService;
    @Resource
    private AvuOrderMapper avuOrderMapper;

    @Override
    public OrderSnVo hkdCreatePay(PaymentIntentRequest request, LoginUser user) {
        OrderSnVo orderSnVo = new OrderSnVo();

        // 1创建业务系统订单数据
        orderSnVo = this.intoOrder(user,
                new BigDecimal(request.getAmount()),request.getCredits());

        request = PaymentIntentRequest.builder()
                .request_id(UUID.randomUUID().toString())
                .amount(request.getAmount())
                .currency("HKD")
                .merchant_order_id(orderSnVo.getOrderSn())
                .return_url(request.getReturn_url())
                .description("Purchase with points:" + request.getCredits())
                .build();

        PaymentIntentResponse payOrder = paymentService.createPayOrder(request);

        orderSnVo.setPaymentIntentResponse(payOrder);
        orderSnVo.setOutTradeNo(orderSnVo.orderSn);
        orderSnVo.setOrderAmount(new BigDecimal(request.getAmount()));
        return orderSnVo;
    }
    @Override
    public OrderSnVo stripeCreatePay(PaymentIntentRequest request, LoginUser user) throws StripeException {
        OrderSnVo orderSnVo = new OrderSnVo();

        LoginUser loginUser = getLoginUser();
        String YOUR_DOMAIN = "https://www.futurelabsai.dev";
        Stripe.apiKey = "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";
        SessionCreateParams params =
                SessionCreateParams.builder()
                        .setMode(SessionCreateParams.Mode.PAYMENT)
                        .setSuccessUrl(YOUR_DOMAIN + "/#/payment-success")

                        .setAutomaticTax(
                                SessionCreateParams.AutomaticTax.builder()
                                        .setEnabled(true)
                                        .build())
                        .addLineItem(
                                SessionCreateParams.LineItem.builder()
                                        .setQuantity(Long.valueOf(request.getCredits()))
                                        // 3. 将内部订单 ID 放入 metadata
                                        .putMetadata("order_id", orderSnVo.orderSn)

                                        // Provide the exact Price ID (for example, price_1234) of the product you want to sell
                                        .setPrice("price_1SjfR5H7UjMrp0BBN7DOO06N")
                                        .build())
                        .build();
        Session session = Session.create(params);

        Map<String, String> response = new HashMap<>();

        // 1创建业务系统订单数据
        orderSnVo = this.intoOrder(loginUser,
                new BigDecimal(request.getAmount()),request.getCredits(),session.getId());
        orderSnVo.setSession(session);
        orderSnVo.setOutTradeNo(orderSnVo.orderSn);
        orderSnVo.setOrderAmount(new BigDecimal(request.getAmount()));
        return orderSnVo;
    }

    @Override
    public void updateOrderStatus(String paymentIntentId, String merchantOrderId, String status, String amount, String currency) {
        try {
            // 查询订单
            OrderVO order = orderMapper.selectByOrderSnV2(merchantOrderId);


            if (order == null) {

                log.warn("未找到对应订单: 商户订单号={}", merchantOrderId);
                return;

            }
            log.warn("找到对应订单: 商户订单号={}", order);

            // 更新订单支付信息
            order.setPaymentId(paymentIntentId);
            order.setPaymentStatus(status);
            order.setPayStatus("2");
            order.setActualAmount(new BigDecimal(amount.toString()));
            order.setCurrency(currency);

            // 如果支付成功，更新订单状态为已支付
            if ("SUCCEEDED".equals(status)||"TRADE_SUCCESS".equals(status)|| "TRADE_FINISHED".equals(status)) {
                // order.setStatus("PAID"); // 已支付状态
                ConsumePoint consumePoint = new ConsumePoint();
                consumePoint.setCustomerId(Long.valueOf(order.getMemberId()));
                consumePoint.setAvuPoint(new BigDecimal(order.getCredits()));
                // 1表示积分增加
                consumePoint.setConsumeType(1L);
                consumePoint.setConsumeDesc("Purchase with points");
                consumePoint.setConsumeTime(new Date());
                consumePoint.setConsumeStatus(0L);
                consumePoint.setAvuPointBefore(new BigDecimal(order.getCredits()));
                consumePoint.setConsumeReason("Purchase with points");
                consumePoint.setRequestId(merchantOrderId);
                consumePoint.setSvuPoint(new BigDecimal(order.getCredits()));
                consumePoint.setAvuTaskId(merchantOrderId);
                consumePoint.setSviTaskId(merchantOrderId);

                avuUserPointService.consumePointServer(consumePoint);
            }
            // 保存更新
            OrderEntity updateOrder = new OrderEntity();
            BeanUtil.copyProperties(order, updateOrder);
            orderMapper.updateById(updateOrder);

            log.info("订单状态更新成功: 订单号={}, 状态={}", merchantOrderId, status);
        } catch (Exception e) {
            log.error("更新订单状态失败: 订单号=" + merchantOrderId, e);
            throw new ServiceException("订单状态更新失败");
        }
    }


    @Override
    public void updateOrderStatus(String paymentIntentId,String status, String amount, String currency) {
        try {
            // 查询订单
            OrderVO order = orderMapper.selectByOrderPayOrderNoV2(paymentIntentId);
            if (order == null) {
                log.warn("未找到对应订单: 支付订单号={}", paymentIntentId);
                return;
            }

            // 更新订单支付信息
            order.setPaymentId(paymentIntentId);
            order.setPaymentStatus(status);
            order.setActualAmount(new BigDecimal(amount.toString()));
            order.setCurrency(currency);

            // 如果支付成功，更新订单状态为已支付
            if ("SUCCEEDED".equals(status)) {
                // order.setStatus("PAID"); // 已支付状态
                ConsumePoint consumePoint = new ConsumePoint();
                consumePoint.setCustomerId(Long.valueOf(order.getMemberId()));
                consumePoint.setAvuPoint(new BigDecimal(order.getCredits()));
                // 1表示积分增加
                consumePoint.setConsumeType(1L);
                consumePoint.setConsumeDesc("Purchase with points");
                consumePoint.setConsumeTime(new Date());
                consumePoint.setConsumeStatus(0L);
                consumePoint.setAvuPointBefore(new BigDecimal(order.getCredits()));
                consumePoint.setConsumeReason("Purchase with points");
                consumePoint.setRequestId(order.getPaymentId());
                consumePoint.setSvuPoint(new BigDecimal(order.getCredits()));
                consumePoint.setAvuTaskId(paymentIntentId);
                consumePoint.setSviTaskId(paymentIntentId);

                avuUserPointService.consumePointServer(consumePoint);
            }
            // 保存更新
            OrderEntity updateOrder = new OrderEntity();
            BeanUtil.copyProperties(order, updateOrder);
            orderMapper.updateById(updateOrder);

            log.info("订单状态更新成功: 订单号={}, 状态={}", paymentIntentId, status);
        } catch (Exception e) {
            log.error("更新订单状态失败: 订单号=" + paymentIntentId, e);
            throw new ServiceException("订单状态更新失败");
        }
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public OrderSnVo intoOrder(LoginUser user, BigDecimal price, String credits) {
        log.info("开始创建订单: 用户={}, 金额={}", user != null ? user.getUserId() : "未知", price);

        // 参数校验
        validateOrderParams(user, price);

        // 初始化订单
        OrderEntity order = new OrderEntity(user, price);

        // 设置订单金额信息
        order.setBillPrice(price);
        order.setGoodsPrice(price);
        order.setDiscountPrice(BigDecimal.ZERO);
        order.setTotalAmount(price);
        order.setOrderType("0");
        order.setCredits(Integer.valueOf(credits));

        log.info("支付参数={}", JSON.toJSONString(order));
        orderMapper.save(order);

        log.info("订单创建成功: 订单号={}", order.getSn());
        return OrderSnVo.builder()
                .orderSn(order.getSn())
                .createTime(order.getCreateTime())
                .build();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public OrderSnVo intoOrder(LoginUser user, BigDecimal price, String credits,String payOrderNo) {
        log.info("开始创建订单: 用户={}, 金额={}", user != null ? user.getUserId() : "未知", price);

        // 参数校验
        validateOrderParams(user, price);

        // 初始化订单
        OrderEntity order = new OrderEntity(user, price);

        // 设置订单金额信息
        order.setBillPrice(price);
        order.setGoodsPrice(price);
        order.setDiscountPrice(BigDecimal.ZERO);
        order.setTotalAmount(price);
        order.setOrderType("0");
        order.setCredits(Integer.valueOf(credits));
        order.setPayOrderNo(payOrderNo);
        log.info("支付参数={}", JSON.toJSONString(order));
        orderMapper.save(order);

        log.info("订单创建成功: 订单号={}", order.getSn());
        return OrderSnVo.builder()
                .orderSn(order.getSn())
                .createTime(order.getCreateTime())
                .build();
    }

    /**
     * 验证订单参数
     */
    private void validateOrderParams(LoginUser user, BigDecimal price) {
        if (user == null) {
            throw new ServiceException("用户不存在!");
        }

        if (price == null) {
            throw new ServiceException("支付金额不能为空!");
        }

        if (price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ServiceException("支付金额必须大于0!");
        }
    }



    /**
     * 查询订单列表
     */
    @Override
    public List<AvuOrder> selectOrderList(AvuOrder order) {
        return avuOrderMapper.selectOrderList(order);
    }

    /**
     * 根据ID查询订单
     */
    @Override
    public AvuOrder selectOrderById(Long id) {
        return avuOrderMapper.selectOrderById(id);
    }

    /**
     * 根据订单编号查询订单
     */
    @Override
    public AvuOrder selectOrderBySn(String sn) {
        return avuOrderMapper.selectOrderBySn(sn);
    }

    /**
     * 根据支付ID查询订单
     */
    @Override
    public AvuOrder selectOrderByPaymentId(String paymentId) {
        return avuOrderMapper.selectOrderByPaymentId(paymentId);
    }

    /**
     * 创建订单
     *
     * 生成订单编号规则：ORD + 年月日 + 4位序号
     * 例如：ORD202401250001
     */
    @Override
    @Transactional
    public AjaxResult createOrder(AvuOrder order) {
        // 生成订单编号
        String sn = generateOrderSn();
        order.setSn(sn);

        // 设置默认值
        order.setOrderStatus("0");      // 待支付
        order.setPayStatus("0");        // 未支付
        order.setGoodsNum(1);           // 默认1件商品
        order.setBillPrice(order.getTotalAmount());
        order.setGoodsPrice(order.getTotalAmount());
        order.setOrderType("1");        // 积分充值订单
        order.setDelFlag("0");
        order.setCreateTime(new Date());

        int rows = avuOrderMapper.insertOrder(order);

        if (rows > 0) {
            Map<String, Object> result = new HashMap<>();
            result.put("id", order.getId());
            result.put("sn", order.getSn());
            return AjaxResult.success("订单创建成功", result);
        }

        return AjaxResult.error("订单创建失败");
    }

    /**
     * 更新订单支付信息
     *
     * Stripe 支付成功后调用此方法更新订单状态
     */
    @Override
    @Transactional
    public int updateOrderPayment(AvuOrder order) {
        // 根据订单编号查询订单
        AvuOrder existingOrder = avuOrderMapper.selectOrderBySn(order.getSn());
        if (existingOrder == null) {
            log.error("订单不存在: {}", order.getSn());
            return 0;
        }

        // 检查订单是否已支付（防止重复处理）
        if ("1".equals(existingOrder.getPayStatus())) {
            log.warn("订单已支付，跳过处理: {}", order.getSn());
            return 1;
        }

        // 更新支付信息
        existingOrder.setPaymentId(order.getPaymentId());
        existingOrder.setTransactionId(order.getTransactionId());
        existingOrder.setPaymentStatus(order.getPaymentStatus());
        existingOrder.setActualAmount(order.getActualAmount());
        existingOrder.setCurrency(order.getCurrency());
        existingOrder.setPaymentTime(new Date());
        existingOrder.setPayStatus("1");        // 已支付
        existingOrder.setOrderStatus("1");      // 已完成
        existingOrder.setCompleteTime(new Date());
        existingOrder.setUpdateTime(new Date());

        int rows = avuOrderMapper.updateOrder(existingOrder);

        // 支付成功后增加用户积分
        if (rows > 0 && "paid".equals(order.getPaymentStatus())) {
            addUserCredits(existingOrder);
        }

        return rows;
    }

    /**
     * 取消订单
     */
    @Override
    @Transactional
    public int cancelOrder(Long id, String reason) {
        AvuOrder order = avuOrderMapper.selectOrderById(id);
        if (order == null) {
            return 0;
        }

        // 只有待支付的订单可以取消
        if (!"0".equals(order.getPayStatus())) {
            log.warn("订单已支付，无法取消: {}", order.getSn());
            return 0;
        }

        order.setOrderStatus("2");      // 已取消
        order.setCancelReason(reason);
        order.setUpdateTime(new Date());

        return avuOrderMapper.updateOrder(order);
    }

    /**
     * 获取用户订单统计
     */
    @Override
    public Map<String, Object> getOrderStats(String memberId) {
        Map<String, Object> stats = new HashMap<>();

        // 查询用户所有订单
        AvuOrder query = new AvuOrder();
        query.setMemberId(memberId);
        query.setDelFlag("0");
        List<AvuOrder> orders = avuOrderMapper.selectOrderList(query);

        int totalOrders = orders.size();
        int paidOrders = 0;
        int pendingOrders = 0;
        double totalAmount = 0;
        long totalCredits = 0;

        for (AvuOrder order : orders) {
            if ("1".equals(order.getPayStatus())) {
                paidOrders++;
                totalAmount += order.getBillPrice() != null ? order.getBillPrice() : 0;
                totalCredits += order.getCredits() != null ? order.getCredits() : 0;
            } else if ("0".equals(order.getPayStatus())) {
                pendingOrders++;
            }
        }

        stats.put("totalOrders", totalOrders);
        stats.put("paidOrders", paidOrders);
        stats.put("pendingOrders", pendingOrders);
        stats.put("totalAmount", totalAmount);
        stats.put("totalCredits", totalCredits);

        return stats;
    }

    /**
     * 生成订单编号
     */
    private String generateOrderSn() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        String dateStr = sdf.format(new Date());

        // 获取当天订单数量
        int count = avuOrderMapper.countTodayOrders(dateStr);

        // 生成4位序号
        String seq = String.format("%04d", count + 1);

        return "ORD" + dateStr + seq;
    }

    /**
     * 支付成功后增加用户积分
     */
    private void addUserCredits(AvuOrder order) {
        if (order.getCredits() == null || order.getCredits() <= 0) {
            return;
        }

        try {
            // 调用积分服务增加积分
//            pointService.addPoints(
//                    Long.parseLong(order.getMemberId()),
//                    order.getCredits(),
//                    "充值积分",
//                    "订单号: " + order.getSn()
//            );

            log.info("用户 {} 充值 {} 积分成功，订单号: {}",
                    order.getMemberId(), order.getCredits(), order.getSn());
        } catch (Exception e) {
            log.error("增加用户积分失败: {}", e.getMessage(), e);
        }
    }

}
