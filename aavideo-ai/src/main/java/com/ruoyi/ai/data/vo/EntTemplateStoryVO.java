package com.ruoyi.ai.data.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author lizyang
 * @date 2025-08-13
 */
@Data
public class EntTemplateStoryVO {
    @ApiModelProperty(value = "Vidu 生成的任务ID")
    private String task_id;// 实际为 av_task_id

    @ApiModelProperty(value = "处理状态" + "可选值："
            + "created 创建成功"
            + "queueing 任务排队中"
            + "processing 任务处理中"
            + "success 任务成功"
            + "failed 任务失败")
    private String state;

    @ApiModelProperty(value = "本次调用的模板成片参数")
    private String story;

    @ApiModelProperty(value = "本次调用的图像参数")
    private List<String> images;

    @ApiModelProperty(value = "本次调用时传入的透传参数")
    private String payload;

    @ApiModelProperty(value = "本次调用使用的积分数")
    private String credits;

    @ApiModelProperty(value = "任务创建时间")
    private String created_at;
}
