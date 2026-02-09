package com.ruoyi.system.domain.dto;

import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class ConsumePoint {

    private Long customerId;
    private BigDecimal avuPoint;
    private BigDecimal svuPoint;
    private String avuTaskId;
    private String sviTaskId;
    private String requestId;

    // 1加积分；2减积分
    private Long consumeType;

    private String consumeReason;

    private String consumeDesc;

    private Date consumeTime;

    private Long consumeStatus;

    private String avuTaskStatus;

    /** 第三方任务状态 默认成功0 */
    private String sviTaskStatus;


    /** 调用方变动前积分 */
    private BigDecimal avuPointBefore;

    /** 调用方变动后积分 */
    private BigDecimal avuPointAfter;


}
