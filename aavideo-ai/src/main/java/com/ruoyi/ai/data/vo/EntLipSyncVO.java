package com.ruoyi.ai.data.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author lizyang
 * @date 2025-08-15
 */
@Data
public class EntLipSyncVO {
    @ApiModelProperty(value = "Vidu生成的任务ID")
    private String task_id;

    @ApiModelProperty(value = "处理状态\n" +
            "可选值：\n" +
            "        - created创建成功\n" +
            "- queueing任务排队中\n" +
            "- processing任务处理中\n" +
            "- success任务成功\n" +
            "- failed任务失败")
    private String state;

    @ApiModelProperty(value = "本次调用时传入的透传参数")
    private String payload;

    @ApiModelProperty(value = "任务创建时间")
    private String created_at;

    @ApiModelProperty(value = "本次调用使用的积分数")
    private String credits;
}
