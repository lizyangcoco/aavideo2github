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
public class EntTemplate2VideoDTO extends BaseDTO {

    // 文档链接：https://platform.vidu.com/docs/template-to-video
    @NotNull(message = "场景模版参数")
    @ApiModelProperty(notes = "必填", value = "场景模版参数" +
            "不同的场景模板，对应的调用参数不同，详情见 场景示例中心")
    private String template;

    @NotNull(message = "图像" +
            "模型将以此参数中传入的图片来生成视频。" +
            "注1：支持传入图片 Base64 编码或图片URL（确保可访问）" +
            "注2：图片支持 png、jpeg、jpg、webp格式" +
            "注3：图片比例需要小于 1:4 或者 4:1 ；" +
            "注4：图片大小不超过 50 MB；" +
            "注5：请注意，base64 decode之后的字节长度需要小于10M，且编码必须包含适当的内容类型字符串，例如：data:image/png;base64,{base64_encode}")
    @ApiModelProperty(notes = "必填")
    private List<String> images;

    @ApiModelProperty(notes = "选填", value = "文本提示词" +
            "生成视频的文本描述。" +
            "注：当 template= subject_3、pubg_winner_hit时，提示词非必传")
    private String prompt;

    @ApiModelProperty(notes = "选填", value = "随机种子" +
            "当默认不传或者传0时，会使用随机数替代" +
            "手动设置则使用设置的种子")
    private Integer seed;

    @ApiModelProperty(notes = "选填", value = "比例" +
            "默认 16:9，可选值如下：16:9、9:16" +
            "* 不同 template 支持的可选值不同，详情见模版说明")
    private String aspect_ratio;

    @ApiModelProperty(notes = "选填", value = "异域公主特效专属参数" +
            "仅当 template 传 exotic_princess 时可用，可选值如下：" +
            "默认：auto, 可选：denmark,uk,africa,china,mexico,switzerland,russia,italy,korea,thailand,india,japan")
    private String area;

    @ApiModelProperty(notes = "选填", value = "与兽同行特效专属参数" +
            "仅当 template 传 beast_companion 时可用，可选值如下：" +
            "默认 auto,可选：bear,tiger,elk,snake,lion,wolf")
    private String beast;

    @ApiModelProperty(notes = "选填", value = "是否为生成的视频添加背景音乐。" +
            "默认：false，可选值 true 、false" +
            "- 传 true 时系统将从预设 BGM 库中自动挑选合适的音乐并添加；不传或为 false 则不添加 BGM。" +
            "- BGM不限制时长，系统根据视频时长自动适配")
    private Boolean bgm;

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
