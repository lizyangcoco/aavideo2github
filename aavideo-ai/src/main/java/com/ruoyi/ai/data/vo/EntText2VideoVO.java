package com.ruoyi.ai.data.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author lizyang
 * @date 2025-08-13
 */
@Data
public class EntText2VideoVO {
    @ApiModelProperty(value = "Vidu 生成的任务ID")
    private String task_id;// 实际为 av_task_id

    @ApiModelProperty(value = "处理状态" + "可选值："
            + "created 创建成功"
            + "queueing 任务排队中"
            + "processing 任务处理中"
            + "success 任务成功"
            + "failed 任务失败")
    private String state;

    @ApiModelProperty(value = "本次调用的模型名称")
    private String model;

    @ApiModelProperty(value = "本次调用的风格参数")
    private String style;

    @ApiModelProperty(value = "本次调用的提示词参数")
    private String prompt;

    @ApiModelProperty(value = "本次调用的视频时长参数")
    private Integer duration;

    @ApiModelProperty(value = "本次调用的随机种子参数")
    private Integer seed;

    @ApiModelProperty(value = "本次调用的 比例 参数")
    private String aspect_ratio;

    @ApiModelProperty(value = "本次调用的分辨率参数")
    private String resolution;

    @ApiModelProperty(value = "本次调用的镜头动态幅度参数")
    private String movement_amplitude;

    @ApiModelProperty(value = "本次调用的背景音乐参数")
    private Boolean bgm;

    @ApiModelProperty(value = "本次调用时传入的透传参数")
    private String payload;

    @ApiModelProperty(value = "本次调用时是否使用错峰模式")
    private Boolean off_peak;

    @ApiModelProperty(value = "本次调用使用的积分数")
    private String credits;

    @ApiModelProperty(value = "任务创建时间")
    private String created_at;
}
