package com.ruoyi.ai.data.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author lizyang
 * @date 2025-08-13
 */
@Data
public class EntTemplate2VideoVO {
    @ApiModelProperty(value = "Vidu 生成的任务ID")
    private String task_id;// 实际为 av_task_id

    @ApiModelProperty(value = "处理状态" + "可选值："
            + "created 创建成功"
            + "queueing 任务排队中"
            + "processing 任务处理中"
            + "success 任务成功"
            + "failed 任务失败")
    private String state;

    @ApiModelProperty(value = "本次调用的场景参数")
    private String template;

    @ApiModelProperty(value = "本次调用的提示词参数")
    private String prompt;

    @ApiModelProperty(value = "本次调用的图像参数")
    private List<String> images;

    @ApiModelProperty(value = "本次调用的随机种子参数")
    private Integer seed;

    @ApiModelProperty(value = "本次调用的 比例 参数")
    private String aspect_ratio;

    @ApiModelProperty(value = "异域公主特效专属参数")
    private String area;

    @ApiModelProperty(value = "与兽同行特效专属参数")
    private String beast;

    @ApiModelProperty(value = "本次调用的背景音乐参数")
    private Boolean bgm;

    @ApiModelProperty(value = "本次调用时传入的透传参数")
    private String payload;

    @ApiModelProperty(value = "本次调用使用的积分数")
    private String credits;

    @ApiModelProperty(value = "任务创建时间")
    private String created_at;
}
