package com.ruoyi.ai.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author lizyang
 * @date 2025-08-03
 */
@Data
public class AvuTaskEntity extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** 参数主键 */
    private Long id;

    /** 系统用户ID */
    @Excel(name = "系统用户ID")
    private Long userId;

    /** 系统任务ID(本地生成) */
    @Excel(name = "系统任务ID(本地生成)")
    private String taskId;

    /** 三方任务ID（第三方返回) */
    @Excel(name = "三方任务ID", readConverterExp = "第=三方返回")
    private String auTaskId;

    /** 任务状态(和三方保持同步） created 创建成功, queueing 任务排队中, processing 任务处理中, success 任务成功, failed 任务失败 */
    @Excel(name = "任务状态", readConverterExp = "created 创建成功, queueing 任务排队中, " +
            "processing 任务处理中, success 任务成功, failed 任务失败 ,cancelled 取消任务")
    private String state;

    /** 系统用户请求路由 */
    @Excel(name = "系统用户请求路由")
    private String reqRoute;

    /** 系统用户请求参数（JSON格式） */
    @Excel(name = "系统用户请求参数")
    private String reqParams;

    /** 系统用户扣除的积分数量 */
    @Excel(name = "系统用户扣除的积分数量")
    private BigDecimal pointsDeducted;

    /** 重试次数 */
    @Excel(name = "重试次数")
    private Integer retryCount;

    /** 下次重试时间 */
    @Excel(name = "下次重试时间")
    private String nextRetryTime;

    /** 任务结果URL */
    @Excel(name = "任务结果URL")
    private String resultUrl;

    /** 系统用户回调URL */
    @Excel(name = "系统用户回调URL")
    private String callbackUrl;

    /** 错误码 */
    @Excel(name = "错误码")
    private String errorCode;

    /** 错误信息 */
    @Excel(name = "错误信息")
    private String errorMsg;

    /** 删除标志（0代表存在 2代表删除） */
    private Integer delFlag;
}
