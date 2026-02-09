package com.ruoyi.pay.data.en;

/**
 * 订单状态枚举
 * 用order_status_code 的值
 */
public enum OrderStatusEnum {

    /**
     * 订单状态
     */
    UNDELIVERED(1,"待发货"),
    DELIVERED(2,"已发货"),
    COMPLETED(3,"已完成"),
    STAY_PICKED_UP(4,"待自提"),
    /**
     * 虚拟订单需要核验商品
     */
    TAKE(5,"待核验"),
    CANCELLED(0,"已关闭");

    private final Integer code;
    private final String description;

    OrderStatusEnum(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public Integer getCode() {
        return code;
    }

    public static String getDescriptionByCode(Integer code) {
        for (OrderStatusEnum status : OrderStatusEnum.values()) {
            if (status.getCode().equals(code)) {
                return status.getDescription();
            }
        }
        throw new IllegalArgumentException("Invalid order status code: " + code);
    }
}
