package com.ruoyi.ai.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author lizyang
 * @date 2025-08-04
 */
@Data
public class AvuReqConfigEntity extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** 参数主键 */
    private Long id;

    /** 方法名称 */
    private String name;

    /** 系统用户请求路由 */
    private String route;

    /** 三方请求路由 */
    private String avRoute;

    /** 状态 0开启 1禁用 */
    private Integer state;

    /** 系统用户扣除的积分 */
    private BigDecimal points;

    /** 三方扣除的积分 */
    private BigDecimal avPoints;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    /** 备注 */
    private String remark;
}
