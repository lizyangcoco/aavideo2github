package com.ruoyi.ai.data.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author lizyang
 * @date 2025-08-15
 */
@Data
public class EntTiming2AudioVO {

    @ApiModelProperty(value = "Vidu生成的任务ID")
    private String task_id;

    @ApiModelProperty(value = "处理状态 可选值：\n" +
            "        -created 创建成功\n" +
            "-queueing 任务排队中\n" +
            "-processing 任务处理中\n" +
            "-success 任务成功\n" +
            "-failed 任务失败")
    private String state;

    @ApiModelProperty(value = "本次调用的模型名称")
    private String model;

    @ApiModelProperty(value = "本次调用的视频时长参数")
    private Integer duration;

    @ApiModelProperty(value = "本次调用中定义的多个音频事件参数")
    private List<TimingPromptVO> timing_prompts;

    @ApiModelProperty(value = "本次调用的随机种子参数")
    private Integer seed;

    @ApiModelProperty(value = "本次调用使用的积分数")
    private String credits;

    @ApiModelProperty(value = "任务创建时间")
    private String created_at;

}
