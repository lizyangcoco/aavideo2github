package com.ruoyi.pay.data.en;

/**
 * 支付状态枚举
 *
 * @author Chopper
 * @since 2020/11/17 7:28 下午
 */
public enum PayStatusEnum {

    /**
     * 支付状态
     */
    UNPAID(1, "未付款"),
    PAID(2, "已付款"),
    CANCEL(3, "已取消");

    private final Integer code;
    private final String description;

    PayStatusEnum(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    public Integer getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static String getDescriptionByCode(Integer code) {
        for (PayStatusEnum status : PayStatusEnum.values()) {
            if (status.getCode().equals(code)) {
                return status.getDescription();
            }
        }
        throw new IllegalArgumentException("Invalid pay status code: " + code);
    }
}
