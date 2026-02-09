package com.ruoyi.ai.data.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author lizyang
 * @date 2025-08-15
 */
@Data
public class EntText2AudioDTO extends BaseDTO{
    @NotNull(message = "模型名称不能为空")
    @ApiModelProperty(value = "模型名称\n" +
            "可选值：audio1.0")
    private String model;

    @NotNull(message = "文本提示词不能为空")
    @ApiModelProperty(value = "文本提示词\n" +
            "用于生成音频的描述。字符长度不能超过 1500 个字符")
    private String prompt;

    @ApiModelProperty(value = "音频时长\n" +
            "默认 10，可选范围：2～10 秒内")
    private Float duration;

    @ApiModelProperty(value = "随机种子\n" +
            "随机种子，若不传或传0则自动生成随机数，传固定值生成确定性结果")
    private Integer seed;

    @ApiModelProperty(value = "Callback 协议\n" +
            "需要您在创建任务时主动设置 callback_url，请求方法为 POST，当视频生成任务有状态变化时，Vidu 将向此地址发送包含任务最新状态的回调请求。回调请求内容结构与查询任务API的返回体一致\n" +
            "回调返回的\"status\"包括以下状态：\n" +
            "        - processing 任务处理中\n" +
            "- success 任务完成（如发送失败，回调三次）\n" +
            "        - failed 任务失败（如发送失败，回调三次）\n" +
            "Vidu采用回调签名算法进行认证，详情见：回调签名算法")
    private String callback_url;
}
