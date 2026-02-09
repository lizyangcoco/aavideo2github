package com.ruoyi.ai.data.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author lizyang
 * @date 2025-08-13
 */
@Data
public class EntTemplateStoryDTO extends BaseDTO {
    // 文档链接：https://platform.vidu.com/docs/template-story
    @NotNull(message = "模板成片参数")
    @ApiModelProperty(notes = "必填", value = "模板成片参数" +
            "可选值：love_story、workday_feels")
    private String story;

    @NotNull(message = "图像" +
            "模型将以此参数中传入的图片来生成视频。" +
            "注1：支持传入图片 Base64 编码或图片URL（确保可访问）；" +
            "注2：图片支持 png、jpeg、jpg、webp格式；" +
            "注3：目前仅支持上传比例为 9:16 的图片；" +
            "注4：图片大小不超过 50 MB；" +
            "注5：请注意，base64 decode之后的字节长度需要小于10M，且编码必须包含适当的内容类型字符串，例如：data:image/png;base64,{base64_encode}")
    @ApiModelProperty(notes = "必填")
    private List<String> images;

    @ApiModelProperty(notes = "选填", value = "透传参数" +
            "不做任何处理，仅数据传输" +
            "注：最多 1048576个字符")
    private String payload;

    @ApiModelProperty(notes = "选填", value = "Callback 协议" +
            "需要您在创建任务时主动设置 callback_url，请求方法为 POST，当视频生成任务有状态变化时，Vidu 将向此地址发送包含任务最新状态的回调请求。回调请求内容结构与查询任务API的返回体一致" +
            "回调返回的\"status\"包括以下状态：" +
            "- processing 任务处理中" +
            "- success 任务完成（如发送失败，回调三次）" +
            "- failed 任务失败（如发送失败，回调三次）")
    private String callback_url;
}
