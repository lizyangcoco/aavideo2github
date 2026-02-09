package com.ruoyi.ai.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 任务请求对象 avu_task
 *
 * @author ruoyi
 * @date 2025-08-10
 */
public class AvuTask extends BaseEntity
{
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
    @Excel(name = "三方任务ID", readConverterExp = "三方任务ID（第三方返回)")
    private String auTaskId;

    /** 任务状态(和三方保持同步） created 创建成功, queueing 任务排队中, processing 任务处理中, success 任务成功, failed 任务失败
 */
    @Excel(name = "任务状态(和三方保持同步） created 创建成功, queueing 任务排队中, processing 任务处理中, success 任务成功, failed 任务失败 ")
    private String state;

    /** 系统用户请求路由 */
    private String reqRoute;

    /** 系统用户请求参数（JSON格式） */
    private String reqParams;

    /** 系统用户扣除的积分数量 */
    @Excel(name = "系统用户扣除的积分数量")
    private Long pointsDeducted;

    /** 重试次数 */
    private Long retryCount;

    /** 下次重试时间 */
    private Date nextRetryTime;

    /** 任务结果URL */
    @Excel(name = "任务结果URL")
    private String resultUrl;

    /** 系统用户回掉URL */
    @Excel(name = "系统用户回掉URL")
    private String callbackUrl;

    /** 错误码 */
    @Excel(name = "错误码")
    private String errorCode;

    /** 错误信息 */
    @Excel(name = "错误信息")
    private String errorMsg;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public Long getUserId()
    {
        return userId;
    }

    public void setTaskId(String taskId)
    {
        this.taskId = taskId;
    }

    public String getTaskId()
    {
        return taskId;
    }

    public void setAuTaskId(String auTaskId)
    {
        this.auTaskId = auTaskId;
    }

    public String getAuTaskId()
    {
        return auTaskId;
    }

    public void setState(String state)
    {
        this.state = state;
    }

    public String getState()
    {
        return state;
    }

    public void setReqRoute(String reqRoute)
    {
        this.reqRoute = reqRoute;
    }

    public String getReqRoute()
    {
        return reqRoute;
    }

    public void setReqParams(String reqParams)
    {
        this.reqParams = reqParams;
    }

    public String getReqParams()
    {
        return reqParams;
    }

    public void setPointsDeducted(Long pointsDeducted)
    {
        this.pointsDeducted = pointsDeducted;
    }

    public Long getPointsDeducted()
    {
        return pointsDeducted;
    }

    public void setRetryCount(Long retryCount)
    {
        this.retryCount = retryCount;
    }

    public Long getRetryCount()
    {
        return retryCount;
    }

    public void setNextRetryTime(Date nextRetryTime)
    {
        this.nextRetryTime = nextRetryTime;
    }

    public Date getNextRetryTime()
    {
        return nextRetryTime;
    }

    public void setResultUrl(String resultUrl)
    {
        this.resultUrl = resultUrl;
    }

    public String getResultUrl()
    {
        return resultUrl;
    }

    public void setCallbackUrl(String callbackUrl)
    {
        this.callbackUrl = callbackUrl;
    }

    public String getCallbackUrl()
    {
        return callbackUrl;
    }

    public void setErrorCode(String errorCode)
    {
        this.errorCode = errorCode;
    }

    public String getErrorCode()
    {
        return errorCode;
    }

    public void setErrorMsg(String errorMsg)
    {
        this.errorMsg = errorMsg;
    }

    public String getErrorMsg()
    {
        return errorMsg;
    }

    public void setDelFlag(String delFlag)
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag()
    {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("userId", getUserId())
            .append("taskId", getTaskId())
            .append("auTaskId", getAuTaskId())
            .append("state", getState())
            .append("reqRoute", getReqRoute())
            .append("reqParams", getReqParams())
            .append("pointsDeducted", getPointsDeducted())
            .append("retryCount", getRetryCount())
            .append("nextRetryTime", getNextRetryTime())
            .append("resultUrl", getResultUrl())
            .append("callbackUrl", getCallbackUrl())
            .append("errorCode", getErrorCode())
            .append("errorMsg", getErrorMsg())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
