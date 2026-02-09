package com.ruoyi.ai.data.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author lizyang
 * @date 2026-01-31
 */
@Data
public class EntText2VideoQ3DTO extends BaseDTO {
    // 文档链接：https://platform.vidu.com/docs/text-to-video-q3
    @NotNull(message = "模型名称不能为空，可选值：viduq3-pro、viduq2、viduq1")
    @ApiModelProperty(notes = "必填", value = "模型名称，可选值：viduq3-pro、viduq2、viduq1" +
            "- viduq3-pro：支持音画同步，支持视频分镜" +
            "- viduq2：最新模型、情绪表达强，细节更丰富" +
            "- viduq1：画面清晰，平滑转场，运镜稳定")
    private String model;

    @ApiModelProperty(notes = "选填", value = "风格，默认 general，可选值：general、anime" +
            "general：通用风格，可以通过提示词来控制风格" +
            "anime：动漫风格，仅在动漫风格表现突出，可以通过不同的动漫风格提示词来控制" +
            "注：使用q2、q3模型时该参数不生效")
    private String style;

    @NotNull(message = "文本提示词不能为空")
    @ApiModelProperty(notes = "必填", value = "文本提示词，生成视频的文本描述。注：字符长度不能超过 2000 个字符")
    private String prompt;

    @ApiModelProperty(notes = "选填", value = "视频时长参数，默认值依据模型而定：" +
            "- viduq3-pro：默认5s，可选：1 - 16" +
            "- viduq2：默认5s，可选：1 - 10" +
            "- viduq1：默认5秒，可选：5")
    private Integer duration;

    @ApiModelProperty(notes = "选填", value = "随机种子，当默认不传或者传0时，会使用随机数替代，手动设置则使用设置的种子")
    private Integer seed;

    @ApiModelProperty(notes = "选填", value = "比例，默认 16:9，可选值：16:9、9:16、3:4、4:3、1:1。注：3:4和4:3仅支持q2、q3模型")
    private String aspect_ratio;

    @ApiModelProperty(notes = "选填", value = "分辨率参数，默认值依据模型和视频时长而定：" +
            "- viduq3-pro（1-16秒）：默认720p，可选：360p、540p、720p、1080p" +
            "- viduq2（1-10秒）：默认720p，可选：360p、540p、720p、1080p" +
            "- viduq1 （5秒）：默认 1080p，可选：1080p")
    private String resolution;

    @ApiModelProperty(notes = "选填", value = "运动幅度，默认 auto，可选值：auto、small、medium、large。注：使用q2、q3模型时该参数不生效")
    private String movement_amplitude;

    @ApiModelProperty(notes = "选填", value = "是否为生成的视频添加背景音乐。该参数在q3模型中不生效。" +
            "默认：false，可选值 true 、false" +
            "传 true 时系统将从预设 BGM 库中自动挑选合适的音乐并添加；不传或为 false 则不添加 BGM。" +
            "BGM不限制时长，系统根据视频时长自动适配")
    private Boolean bgm = false;

    @ApiModelProperty(notes = "选填", value = "是否使用音视频直出能力，默认为true，枚举值为：" +
            "- false：不需要音视频直出，输出静音视频" +
            "- true：需要音画同步，输出声音的视频（包括台词和音效）" +
            "注1：仅q3模型支持该参数")
    private Boolean audio = true;

    @ApiModelProperty(notes = "选填", value = "透传参数，不做任何处理，仅数据传输。注：最多 1048576个字符")
    private String payload;

    @ApiModelProperty(notes = "选填", value = "错峰模式，默认为：false，可选值：" +
            "- true：错峰生成视频；" +
            "- false：即时生成视频；" +
            "注1：错峰模式消耗的积分更低，具体请查看产品定价" +
            "注2：错峰模式下提交的任务，会在48小时内生成，未能完成的任务会被自动取消，并返还该任务的积分；" +
            "注3：您也可以手动取消错峰任务")
    private Boolean off_peak;

    @ApiModelProperty(notes = "选填", value = "是否添加水印，- true：添加水印；- false：不添加水印；" +
            "注1：目前水印内容为固定，内容由AI生成，默认不加" +
            "注2：您可以通过watermarked_url参数查询获取带水印的视频内容，详情见查询任务接口")
    private Boolean watermark;

    @ApiModelProperty(notes = "选填", value = "水印位置，表示水印出现在图片的位置，可选项为：1：右下角；2：左下角；3：右上角；4：左上角。默认为：1")
    private Integer wm_position;

    @ApiModelProperty(notes = "选填", value = "水印内容，此处为图片URL，不传时，使用默认水印：内容由AI生成")
    private String wm_url;

    @ApiModelProperty(notes = "选填", value = "元数据标识，json格式字符串，透传字段，您可以自定义格式或使用示例格式。该参数为空时，默认使用vidu生成的元数据标识")
    private String meta_data;

    @ApiModelProperty(notes = "选填", value = "Callback 协议，需要您在创建任务时主动设置 callback_url，请求方法为 POST，当视频生成任务有状态变化时，Vidu 将向此地址发送包含任务最新状态的回调请求。回调请求内容结构与查询任务API的返回体一致" +
            "回调返回的\"status\"包括以下状态：" +
            "- processing 任务处理中" +
            "- success 任务完成（如发送失败，回调三次）" +
            "- failed 任务失败（如发送失败，回调三次）")
    private String callback_url;
}
