package com.ruoyi.ai.data.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author lizyang
 * @date 2025-08-08
 */
@Data
@ApiModel("参考视频请求参数")
public class EntRef2videoDTO extends BaseDTO{
    @NotNull(message = "模型名称不能为空")
    @ApiModelProperty(notes = "必填", value = "模型名称，可选值：viduq1、vidu2.0、vidu1.5")
    private String model;

    @NotEmpty(message = "图像参考不能为空")
    @ApiModelProperty(notes = "必填", value = "图像参考，viduq1支持输入1～7张图片，vidu1.5和vidu2.0支持输入1～3张图片，模型将以此参数中传入的图片中的主题为参考生成具备主体一致的视频。" +
            "注1：支持传入图片 Base64 编码或图片URL（确保可访问）；" +
            "注2：图片支持 png、jpeg、jpg、webp格式；" +
            "注3：图片像素不能小于 128*128，且比例需要小于1:4或者4:1；" +
            "注4：且大小不超过50M；" +
            "注5：请注意，base64 decode之后的字节长度需要小于10M，且编码必须包含适当的内容类型字符串")
    private List<String> images;

    @NotNull(message = "文本提示词不能为空")
    @ApiModelProperty(notes = "必填", value = "文本提示词，生成视频的文本描述。注：字符长度不能超过 1500 个字符")
    private String prompt;

    @ApiModelProperty(notes = "选填", value = "视频时长参数，默认值依据模型而定：" +
            "viduq1：默认5秒，可选：5；" +
            "vidu2.0：默认4秒，可选：4；" +
            "vidu1.5: 默认4秒，可选：4、8")
    private String duration;

    @ApiModelProperty(notes = "选填", value = "随机种子，当默认不传或者传0时，会使用随机数替代，手动设置则使用设置的种子")
    private String seed;

    @ApiModelProperty(notes = "选填", value = "比例，默认 16:9，可选值如下：16:9、9:16、1:1")
    private String aspect_ratio;

    @ApiModelProperty(notes = "选填", value = "分辨率参数，默认值依据模型和视频时长而定：" +
            "viduq1 （5秒）：默认 1080p, 可选：1080p；" +
            "vidu2.0 （4秒）：默认 360p, 可选：360p、720p；" +
            "vidu1.5（4秒）：默认 360p，可选：360p、720p、1080p；" +
            "vidu1.5（8秒）：默认 720p，可选：720p")
    private String resolution;

    @ApiModelProperty(notes = "选填", value = "运动幅度，默认 auto，可选值：auto、small、medium、large")
    private String movement_amplitude;

    @ApiModelProperty(notes = "选填", value = "是否为生成的视频添加背景音乐，默认：false，可选值 true 、false。" +
            "传 true 时系统将从预设 BGM 库中自动挑选合适的音乐并添加；不传或为 false 则不添加 BGM。" +
            "BGM不限制时长，系统根据视频时长自动适配")
    private Boolean bgm;

    @ApiModelProperty(notes = "选填", value = "透传参数，不做任何处理，仅数据传输，注：最多 1048576个字符")
    private String payload;

    @ApiModelProperty(notes = "选填", value = "错峰模式，默认为：false，可选值：true：错峰生成视频；false：即时生成视频；" +
            "注1：错峰模式消耗的积分更低，具体请查看产品定价；" +
            "注2：错峰模式下提交的任务，会在48小时内生成，未能完成的任务会被自动取消，并返还该任务的积分；" +
            "注3：您也可以手动取消错峰任务")
    private Boolean off_peak;

    @ApiModelProperty(notes = "选填", value = "Callback 协议，需要您在创建任务时主动设置 callback_url，请求方法为 POST，当视频生成任务有状态变化时，Vidu 将向此地址发送包含任务最新状态的回调请求。回调请求内容结构与查询任务API的返回体一致。" +
            "回调返回的\"status\"包括以下状态：processing 任务处理中；success 任务完成（如发送失败，回调三次）；failed 任务失败（如发送失败，回调三次）")
    private String callback_url;
}
