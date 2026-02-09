package com.ruoyi.pay.controller;

import com.egzosn.pay.ali.api.AliPayConfigStorage;
import com.egzosn.pay.ali.api.AliPayService;
import com.egzosn.pay.ali.bean.AliTransactionType;
import com.egzosn.pay.common.api.PayService;
import com.egzosn.pay.common.bean.PayOrder;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.pay.data.OrderSnVo;
import com.ruoyi.pay.service.OrderService;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import static com.ruoyi.common.utils.SecurityUtils.getLoginUser;

/**
 * @author lizyang
 * @date 2025-09-17
 */
@RestController
@RequestMapping("/trade")
@Slf4j
public class TradeController {

    @Resource
    private OrderService orderService;



    /**
     * 生成订单
     *
     * @param price 支付金额
     */
    @ApiOperation(value = "H5生成订单", notes = "根据用户信息和支付金额生成订单")
    @PostMapping("/intoOrder/{amt}")
    public R<OrderSnVo> createOrder(
            @ApiParam(name = "amt", value = "支付金额", required = true, example = "99.00")
            @NotBlank(message = "支付金额不能为空")
            @Pattern(regexp = "^(([1-9]{1}\\d*)|([0]{1}))(\\.(\\d){0,2})?$", message = "金额格式不正确")
            @PathVariable(name = "amt") BigDecimal price) {
        OrderSnVo orderSn = new OrderSnVo();
        try {
            LoginUser user = getLoginUser();
            orderSn = orderService.intoOrder(user, price,"");
        } catch (ServiceException se) {
            log.error("创建订单失败: 用户不存在或服务异常", se);
            throw se;
        } catch (Exception e) {
            log.error("创建订单异常", e);
            return R.fail("请稍后重试！");
        }
        return R.ok(orderSn, "订单创建成功");
    }


}
