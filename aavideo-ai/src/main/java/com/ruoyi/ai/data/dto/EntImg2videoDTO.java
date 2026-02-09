package com.ruoyi.ai.data.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author lizyang
 * @date 2025-07-31
 */
@Data
public class EntImg2videoDTO extends BaseDTO {

    // 文档链接：https://platform.vidu.com/docs/image-to-video
    @NotNull(message = "模型名称 可选值：viduq1 、vidu2.0、vidu1.5")
    @ApiModelProperty(notes = "必填")
    private String model;

    @NotNull(message = "首帧图像" +
            "模型将以此参数中传入的图片为首帧画面来生成视频。" +
            "注1：支持传入图片 Base64 编码或图片URL（确保可访问）；" +
            "注2：只支持输入 1 张图；" +
            "注3：图片支持 png、jpeg、jpg、webp格式；" +
            "注4：图片比例需要小于 1:4 或者 4:1 ；" +
            "注5：图片大小不超过 50 MB；" +
            "注6：请注意，base64 decode之后的字节长度需要小于10M，且编码必须包含适当的内容类型字符串，例如：")
    @ApiModelProperty(notes = "必填")
    private List<String> images;

    @ApiModelProperty(notes = "选填", value = "文本提示词" +
            "生成视频的文本描述。" +
            "注：字符长度不能超过 1500 个字符")
    private String prompt;

    @ApiModelProperty(notes = "选填", value = "可选：视频时长" +
            "viduq1 默认为 5，可选：5" +
            "vidu2.0 默认为 4，可选：4、8" +
            "vidu1.5 默认为 4，可选：4、8")
    private String duration;

    @ApiModelProperty(notes = "选填", value = "随机种子" +
            "当默认不传或者传0时，会使用随机数替代" +
            "手动设置则使用设置的种子")
    private String seed;

    @ApiModelProperty(notes = "选填", value = "分辨率参数，默认值依据模型和视频时长而定：" +
            "- viduq1 5秒：默认 1080p，可选：1080p" +
            "- vidu2.0 4秒：默认 360p，可选：360p、720p、1080p" +
            "- vidu2.0 8秒：默认 720p，可选：720p" +
            "- vidu1.5 4秒：默认 360p，可选：360p、720p、1080p" +
            "- vidu1.5 8秒：默认 720p，可选：720p")
    private String resolution;

    @ApiModelProperty(notes = "选填", value = "运动幅度" +
            "默认 auto，可选值：auto、small、medium、large")
    private String movement_amplitude;

    @ApiModelProperty(notes = "选填", value = "是否为生成的视频添加背景音乐。" +
            "默认：false，可选值 true 、false" +
            "- 传 true 时系统将从预设 BGM 库中自动挑选合适的音乐并添加；不传或为 false 则不添加 BGM。" +
            "- BGM不限制时长，系统根据视频时长自动适配")
    private Boolean bgm;

    @ApiModelProperty(notes = "选填", value = "透传参数" +
            "不做任何处理，仅数据传输" +
            "注：最多 1048576个字符")
    private String payload;

    @ApiModelProperty(notes = "错峰模式，默认为：false，可选值：\n" +
            "- true：错峰生成视频；\n" +
            "- false：即时生成视频；\n" +
            "注1：错峰模式消耗的积分更低，具体请查看产品定价\n" +
            "注2：错峰模式下提交的任务，会在48小时内生成，未能完成的任务会被自动取消，并返还该任务的积分；\n" +
            "注3：您也可以手动取消错峰任务")
    private Boolean off_peak;

    @ApiModelProperty(notes = "选填", value = "Callback 协议" +
            "需要您在创建任务时主动设置 callback_url，请求方法为 POST，当视频生成任务有状态变化时，Vidu 将向此地址发送包含任务最新状态的回调请求。回调请求内容结构与查询任务API的返回体一致" +
            "回调返回的\"status\"包括以下状态：" +
            "- processing 任务处理中" +
            "- success 任务完成（如发送失败，回调三次）" +
            "- failed 任务失败（如发送失败，回调三次）")
    private String callback_url;
}
