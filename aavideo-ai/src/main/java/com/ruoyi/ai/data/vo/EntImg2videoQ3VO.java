package com.ruoyi.ai.data.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author lizyang
 * @date 2026-01-31
 */
@Data
public class EntImg2videoQ3VO {
    @ApiModelProperty(value = "Vidu 生成的任务ID")
    private String task_id;

    @ApiModelProperty(value = "处理状态，可选值：created 创建成功, queueing 任务排队中, processing 任务处理中, success 任务成功, failed 任务失败")
    private String state;

    @ApiModelProperty(value = "本次调用的模型名称")
    private String model;

    @ApiModelProperty(value = "本次调用的提示词参数")
    private String prompt;

    @ApiModelProperty(value = "本次调用的图像参数")
    private List<String> images;

    @ApiModelProperty(value = "本次调用的视频时长参数")
    private Integer duration;

    @ApiModelProperty(value = "本次调用的随机种子参数")
    private Integer seed;

    @ApiModelProperty(value = "本次调用的分辨率参数")
    private String resolution;

    @ApiModelProperty(value = "本次调用的背景音乐参数")
    private Boolean bgm;

    @ApiModelProperty(value = "本次调用的镜头动态幅度参数")
    private String movement_amplitude;

    @ApiModelProperty(value = "本次调用时传入的透传参数")
    private String payload;

    @ApiModelProperty(value = "本次调用时是否使用错峰模式")
    private Boolean off_peak;

    @ApiModelProperty(value = "本次调用使用的积分数")
    private String credits;

    @ApiModelProperty(value = "本次调用是否使用音视频直出")
    private Boolean audio;

    @ApiModelProperty(value = "本次提交任务是否使用水印")
    private Boolean watermark;

    @ApiModelProperty(value = "任务创建时间")
    private String created_at;
}