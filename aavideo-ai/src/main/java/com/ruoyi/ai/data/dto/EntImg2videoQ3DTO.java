package com.ruoyi.ai.data.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author lizyang
 * @date 2026-01-31
 */
@Data
public class EntImg2videoQ3DTO extends BaseDTO {
    // 文档链接：https://platform.vidu.com/docs/image-to-video-q3
    @NotNull(message = "模型名称不能为空，可选值：viduq3-pro、viduq2-pro-fast、viduq2-pro、viduq2-turbo、viduq1、viduq1-classic、vidu2.0")
    @ApiModelProperty(notes = "必填", value = "模型名称，可选值：viduq3-pro、viduq2-pro-fast、viduq2-pro、viduq2-turbo、viduq1、viduq1-classic、vidu2.0" +
            "- viduq3-pro：支持音画同步，支持生成分镜视频" +
            "- viduq2-pro-fast：价格触底、效果好，生成速度在q2-turbo基础上提升2-3倍" +
            "- viduq2-pro：新模型，情感表达强，动态细节丰富" +
            "- viduq2-turbo：新模型，效果好，生成快" +
            "- viduq1：画面清晰，平滑转场，运镜稳定" +
            "- viduq1-classic：画面清晰，转场、运镜更丰富" +
            "- vidu2.0：生成速度快")
    private String model;

    @NotNull(message = "首帧图像不能为空")
    @ApiModelProperty(notes = "必填", value = "首帧图像，模型将以此参数中传入的图片为首帧画面来生成视频。" +
            "注1：支持传入图片 Base64 编码或图片URL（确保可访问）；" +
            "注2：只支持输入 1 张图；" +
            "注3：图片支持 png、jpeg、jpg、webp格式；" +
            "注4：图片比例需要小于 1:4 或者 4:1 ；" +
            "注5：图片大小不超过 50 MB；" +
            "注6：请注意，base64 decode之后的字节长度需要小于10M，且编码必须包含适当的内容类型字符串")
    private List<String> images;

    @ApiModelProperty(notes = "选填", value = "文本提示词，生成视频的文本描述。注：字符长度不能超过 2000 个字符")
    private String prompt;

    @ApiModelProperty(notes = "选填", value = "视频时长，viduq3-pro 默认为 5，可选：1 - 16；viduq2-pro-fast 默认为 5，可选：1-10；viduq2-pro 默认为 5，可选：1-10；viduq2-turbo 默认为 5，可选：1-10；viduq1 默认为 5，可选：5；viduq1-classic 默认为 5，可选：5；vidu2.0 默认为 4，可选：4、8")
    private Integer duration;

    @ApiModelProperty(notes = "选填", value = "随机种子，当默认不传或者传0时，会使用随机数替代，手动设置则使用设置的种子")
    private Integer seed;

    @ApiModelProperty(notes = "选填", value = "分辨率参数，默认值依据模型和视频时长而定：" +
            "- viduq3-pro 1-16秒：默认720p，可选：360p、540p、720p、1080p、2K" +
            "- viduq2-pro-fast 1-10秒：默认 720p，可选：720p、1080p" +
            "- viduq2-pro 1-10秒：默认 720p，可选：360p、540p、720p、1080p" +
            "- viduq2-turbo 1-10秒：默认 720p，可选：360p、540p、720p、1080p" +
            "- viduq1 5秒：默认 1080p，可选：1080p" +
            "- viduq1-classic 5秒：默认 1080p，可选：1080p" +
            "- vidu2.0 4秒：默认 360p，可选：360p、720p、1080p" +
            "- vidu2.0 8秒：默认 720p，可选：720p")
    private String resolution;

    @ApiModelProperty(notes = "选填", value = "运动幅度，默认 auto，可选值：auto、small、medium、large。注：q2、q3模型该参数不生效")
    private String movement_amplitude;

    @ApiModelProperty(notes = "选填", value = "是否为生成的视频添加背景音乐，q3模型不生效。" +
            "默认：false，可选值 true 、false" +
            "- 传 true 时系统将从预设 BGM 库中自动挑选合适的音乐并添加；不传或为 false 则不添加 BGM。" +
            "- BGM不限制时长，系统根据视频时长自动适配")
    private Boolean bgm;

    @ApiModelProperty(notes = "选填", value = "是否使用音视频直出能力，默认为false，枚举值为：" +
            "- false：不需要音视频直出，输出静音视频" +
            "- true：需要音视频直出，输出带声音的视频（包括台词和音效）" +
            "注1：该参数为true时，voice_id参数才生效" +
            "注2：该参数为true时，不支持错峰模式（q3模型支持错峰）" +
            "注3:当model 为q3 时，该参数默认值为true")
    private Boolean audio = false;

    @ApiModelProperty(notes = "选填", value = "音频类型，audio为true时必填，默认为all，q3模型不生效。" +
            "- all：音效+人声" +
            "- speech_only：仅人声" +
            "- sound_effect_only：仅音效")
    private String audio_type = "all";

    @ApiModelProperty(notes = "选填", value = "音色id，q3模型不生效。用来决定视频中的声音音色，为空时系统会自动推荐")
    private String voice_id;

    @ApiModelProperty(notes = "选填", value = "透传参数，不做任何处理，仅数据传输。注：最多 1048576个字符")
    private String payload;

    @ApiModelProperty(notes = "选填", value = "错峰模式，默认为：false，可选值：\n" +
            "- true：错峰生成视频；\n" +
            "- false：即时生成视频；\n" +
            "注1：错峰模式消耗的积分更低，具体请查看产品定价\n" +
            "注2：错峰模式下提交的任务，会在48小时内生成，未能完成的任务会被自动取消，并返还该任务的积分；\n" +
            "注3：您也可以手动取消错峰任务\n" +
            "注4：除q3 外的其他音视频直出功能，都不支持错峰模式")
    private Boolean off_peak;

    @ApiModelProperty(notes = "选填", value = "是否添加水印，- true：添加水印；- false：不添加水印；" +
            "注：目前水印内容为固定，内容由AI生成，默认不加")
    private Boolean watermark;

    @ApiModelProperty(notes = "选填", value = "水印位置，表示水印出现在图片的位置，可选项为：1：左上角；2：右上角；3：右下角；4：左下角。默认为：3")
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