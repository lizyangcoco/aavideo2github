package com.ruoyi.pay.controller;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.pay.domain.AvuOrder;
import com.ruoyi.pay.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

import static com.ruoyi.common.utils.PageUtils.startPage;

/**
 * 订单管理控制器
 *
 * 提供订单查询、创建、支付回调等接口
 *
 * @author Future Labs
 */
@RestController
@RequestMapping("/order")
public class OrderController extends BaseController {

    @Resource
    private OrderService orderService;

    /**
     * 获取用户订单列表（分页）
     *
     * 前端接口：GET /order/list
     *
     * 请求参数：
     * - pageNum: 页码（默认1）
     * - pageSize: 每页数量（默认10）
     * - memberId: 会员ID（必填）
     * - orderStatus: 订单状态（可选）
     * - payStatus: 支付状态（可选）
     *
     * 响应示例：
     * {
     *   "code": 200,
     *   "msg": "查询成功",
     *   "total": 50,
     *   "rows": [
     *     {
     *       "id": 1,
     *       "sn": "ORD202401250001",
     *       "memberId": "116",
     *       "memberName": "张三",
     *       "orderStatus": "1",
     *       "payStatus": "1",
     *       "paymentMethod": "stripe",
     *       "paymentTime": "2024-01-25 10:30:00",
     *       "totalAmount": 99.00,
     *       "billPrice": 99.00,
     *       "credits": 10000,
     *       "paymentId": "cs_live_xxx",
     *       "paymentStatus": "paid",
     *       "actualAmount": 99.00,
     *       "currency": "USD"
     *     }
     *   ]
     * }
     */
    @GetMapping("/list")
    public TableDataInfo list(AvuOrder order) {
        startPage();
        List<AvuOrder> list = orderService.selectOrderList(order);
        return getDataTable(list);
    }

    /**
     * 根据订单ID获取订单详情
     *
     * 前端接口：GET /order/{id}
     *
     * 响应示例：
     * {
     *   "code": 200,
     *   "msg": "操作成功",
     *   "data": {
     *     "id": 1,
     *     "sn": "ORD202401250001",
     *     ...
     *   }
     * }
     */
    @GetMapping("/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return AjaxResult.success(orderService.selectOrderById(id));
    }

    /**
     * 根据订单编号获取订单详情
     *
     * 前端接口：GET /order/sn/{sn}
     */
    @GetMapping("/sn/{sn}")
    public AjaxResult getInfoBySn(@PathVariable("sn") String sn) {
        return AjaxResult.success(orderService.selectOrderBySn(sn));
    }

    /**
     * 根据支付ID获取订单详情
     *
     * 前端接口：GET /order/payment/{paymentId}
     *
     * 用于支付成功后根据 Stripe session ID 查询订单信息
     */
    @GetMapping("/payment/{paymentId}")
    public AjaxResult getInfoByPaymentId(@PathVariable("paymentId") String paymentId) {
        return AjaxResult.success(orderService.selectOrderByPaymentId(paymentId));
    }

    /**
     * 创建订单（发起支付前调用）
     *
     * 前端接口：POST /order/create
     *
     * 请求参数：
     * {
     *   "memberId": "116",
     *   "memberName": "张三",
     *   "credits": 10000,
     *   "totalAmount": 99.00,
     *   "paymentMethod": "stripe"
     * }
     *
     * 响应示例：
     * {
     *   "code": 200,
     *   "msg": "操作成功",
     *   "data": {
     *     "id": 162,
     *     "sn": "ORD202401250162"
     *   }
     * }
     */
    @PostMapping("/create")
    public AjaxResult create(@RequestBody AvuOrder order) {
        return orderService.createOrder(order);
    }

    /**
     * 更新订单支付信息（Stripe 回调时调用）
     *
     * 前端接口：POST /order/updatePayment
     *
     * 请求参数：
     * {
     *   "sn": "ORD202401250162",
     *   "paymentId": "cs_live_xxx",
     *   "transactionId": "pi_xxx",
     *   "paymentStatus": "paid",
     *   "actualAmount": 99.00,
     *   "currency": "USD"
     * }
     */
    @PostMapping("/updatePayment")
    public AjaxResult updatePayment(@RequestBody AvuOrder order) {
        return toAjax(orderService.updateOrderPayment(order));
    }

    /**
     * 取消订单
     *
     * 前端接口：PUT /order/cancel/{id}
     */
    @PutMapping("/cancel/{id}")
    public AjaxResult cancel(@PathVariable("id") Long id, @RequestBody(required = false) String reason) {
        return toAjax(orderService.cancelOrder(id, reason));
    }

    /**
     * 获取用户订单统计
     *
     * 前端接口：GET /order/stats/{memberId}
     *
     * 响应示例：
     * {
     *   "code": 200,
     *   "msg": "操作成功",
     *   "data": {
     *     "totalOrders": 10,
     *     "paidOrders": 8,
     *     "pendingOrders": 2,
     *     "totalAmount": 792.00,
     *     "totalCredits": 80000
     *   }
     * }
     */
    @GetMapping("/stats/{memberId}")
    public AjaxResult getStats(@PathVariable("memberId") String memberId) {
        return AjaxResult.success(orderService.getOrderStats(memberId));
    }
}
