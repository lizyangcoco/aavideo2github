package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.math.BigDecimal;

/**
 * 客户积分日志对象 avu_customer_point_log
 *
 * @author ruoyi
 * @date 2025-08-03
 */
public class AvuCustomerPointLog extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 参数主键 */
    private Long id;

    /** 客户id */
    @Excel(name = "客户id")
    private Long customerId;

    /** 调用方积分变动(正数为增加，负数为扣除) */
    @Excel(name = "调用方积分变动(正数为增加，负数为扣除)")
    private BigDecimal avuPoint;

    /** 第三方积分变动(正数为增加，负数为扣除) */
    @Excel(name = "第三方积分变动(正数为增加，负数为扣除)")
    private BigDecimal svuPoint;

    /** 调用方任务ID */
    @Excel(name = "调用方任务ID")
    private String avuTaskId;

    /** 第三方任务ID */
    @Excel(name = "第三方任务ID")
    private String sviTaskId;

    /** 调用方任务状态 默认成功0  */
    @Excel(name = "调用方任务状态 默认成功0 ")
    private Long avuTaskStatus;

    /** 第三方任务状态 默认成功0 */
    @Excel(name = "第三方任务状态 默认成功0")
    private Long sviTaskStatus;

    /** 调用方变动前积分 */
    @Excel(name = "调用方变动前积分")
    private BigDecimal avuPointBefore;

    /** 调用方变动后积分 */
    @Excel(name = "调用方变动后积分")
    private BigDecimal avuPointAfter;

    /** 请求ID */
    @Excel(name = "请求ID")
    private String requestId;

    /** 处理状态 */
    @Excel(name = "处理状态")
    private Long status;

    /** 变更类型1增加，2扣减 */
    @Excel(name = "变更类型1增加，2扣减")
    private Long type;

    /** 变更原因 */
    @Excel(name = "变更原因")
    private String reason;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setCustomerId(Long customerId)
    {
        this.customerId = customerId;
    }

    public Long getCustomerId()
    {
        return customerId;
    }

    public void setAvuPoint(BigDecimal avuPoint)
    {
        this.avuPoint = avuPoint;
    }

    public BigDecimal getAvuPoint()
    {
        return avuPoint;
    }

    public void setSvuPoint(BigDecimal svuPoint)
    {
        this.svuPoint = svuPoint;
    }

    public BigDecimal getSvuPoint()
    {
        return svuPoint;
    }

    public void setAvuTaskId(String avuTaskId)
    {
        this.avuTaskId = avuTaskId;
    }

    public String getAvuTaskId()
    {
        return avuTaskId;
    }

    public void setSviTaskId(String sviTaskId)
    {
        this.sviTaskId = sviTaskId;
    }

    public String getSviTaskId()
    {
        return sviTaskId;
    }

    public void setAvuTaskStatus(Long avuTaskStatus)
    {
        this.avuTaskStatus = avuTaskStatus;
    }

    public Long getAvuTaskStatus()
    {
        return avuTaskStatus;
    }

    public void setSviTaskStatus(Long sviTaskStatus)
    {
        this.sviTaskStatus = sviTaskStatus;
    }

    public Long getSviTaskStatus()
    {
        return sviTaskStatus;
    }

    public void setAvuPointBefore(BigDecimal avuPointBefore)
    {
        this.avuPointBefore = avuPointBefore;
    }

    public BigDecimal getAvuPointBefore()
    {
        return avuPointBefore;
    }

    public void setAvuPointAfter(BigDecimal avuPointAfter)
    {
        this.avuPointAfter = avuPointAfter;
    }

    public BigDecimal getAvuPointAfter()
    {
        return avuPointAfter;
    }

    public void setRequestId(String requestId)
    {
        this.requestId = requestId;
    }

    public String getRequestId()
    {
        return requestId;
    }

    public void setStatus(Long status)
    {
        this.status = status;
    }

    public Long getStatus()
    {
        return status;
    }

    public void setType(Long type)
    {
        this.type = type;
    }

    public Long getType()
    {
        return type;
    }

    public void setReason(String reason)
    {
        this.reason = reason;
    }

    public String getReason()
    {
        return reason;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("customerId", getCustomerId())
                .append("avuPoint", getAvuPoint())
                .append("svuPoint", getSvuPoint())
                .append("avuTaskId", getAvuTaskId())
                .append("sviTaskId", getSviTaskId())
                .append("avuTaskStatus", getAvuTaskStatus())
                .append("sviTaskStatus", getSviTaskStatus())
                .append("avuPointBefore", getAvuPointBefore())
                .append("avuPointAfter", getAvuPointAfter())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("requestId", getRequestId())
                .append("status", getStatus())
                .append("type", getType())
                .append("reason", getReason())
                .toString();
    }
}
