package com.ruoyi.ai.data.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author lizyang
 * @date 2025-08-13
 */
@Data
public class UpscaleNewVO {
    @ApiModelProperty(value = "Vidu 生成的任务ID")
    private String task_id;

    @ApiModelProperty(value = "处理状态\n" +
            "可选值：\n" +
            "created 创建成功\n" +
            "queueing 任务排队中\n" +
            "processing 任务处理中\n" +
            "success 任务成功\n" +
            "failed 任务失败")
    private String state;

    @ApiModelProperty(value = "本次调用需要超清的 视频")
    private String video_url;

    @ApiModelProperty(value = "本次调用需要超清的 视频")
    private String video_creation_id;

    @ApiModelProperty(value = "本次调用的 超清清晰度")
    private String upscale_resolution;

    @ApiModelProperty(value = "本次调用时传入的透传参数")
    private String payload;

    @ApiModelProperty(value = "本次调用使用的积分数")
    private String credits;

    @ApiModelProperty(value = "任务创建时间")
    private String created_at;
}
