package com.ruoyi.pay.mapper;

import com.ruoyi.pay.data.OrderVO;
import com.ruoyi.pay.domain.OrderEntity;
import org.mapstruct.Mapper;

/**
 * @author lizyang
 * @date 2025-08-03
 */
@Mapper
public interface OrderMapper {


    /**
     * 保存订单
     *
     * @param order 订单实体
     */
    void save(OrderEntity order);

    /**
     * 根据订单号查询订单
     *
     * @param orderSn 订单号
     * @return 订单实体
     */
    OrderEntity selectByOrderSn(String orderSn);
    OrderVO selectByOrderSnV2(String orderSn);

    OrderVO selectByOrderPayOrderNoV2(String orderSn);



    /**
     * 根据ID更新订单
     *
     * @param order 订单实体
     * @return 更新记录数
     */
    int updateById(OrderEntity order);

}
