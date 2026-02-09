package com.ruoyi.pay.mapper;

import com.ruoyi.pay.domain.AvuOrder;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 订单数据访问层
 *
 * @author Future Labs
 */
@Mapper
public interface AvuOrderMapper {

    /**
     * 查询订单列表
     *
     * @param order 查询条件
     * @return 订单列表
     */
    List<AvuOrder> selectOrderList(AvuOrder order);

    /**
     * 根据ID查询订单
     *
     * @param id 订单ID
     * @return 订单信息
     */
    AvuOrder selectOrderById(Long id);

    /**
     * 根据订单编号查询订单
     *
     * @param sn 订单编号
     * @return 订单信息
     */
    AvuOrder selectOrderBySn(String sn);

    /**
     * 根据支付ID查询订单
     *
     * @param paymentId 支付ID (Stripe session ID)
     * @return 订单信息
     */
    AvuOrder selectOrderByPaymentId(String paymentId);

    /**
     * 新增订单
     *
     * @param order 订单信息
     * @return 影响行数
     */
    int insertOrder(AvuOrder order);

    /**
     * 更新订单
     *
     * @param order 订单信息
     * @return 影响行数
     */
    int updateOrder(AvuOrder order);

    /**
     * 删除订单
     *
     * @param id 订单ID
     * @return 影响行数
     */
    int deleteOrderById(Long id);

    /**
     * 统计当天订单数量（用于生成订单编号）
     *
     * @param dateStr 日期字符串 (yyyyMMdd)
     * @return 订单数量
     */
    int countTodayOrders(@Param("dateStr") String dateStr);
}
