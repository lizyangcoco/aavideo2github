package com.ruoyi.ai.data.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.Size;

/**
 * @author lizyang
 * @date 2025-08-13
 */
@Data
public class UpscaleNewDTO
        extends BaseDTO {
    @ApiModelProperty(value = "待超清优化的视频访问 URL，要求：" +
            "- URL 必须可以访问\n" +
            "- 支持的视频封装格式：MP4、FLV、HLS、MXF、MOV、TS、WEBM、MKV\n" +
            "- 支持的视频编码标准：H.264、H.264 intra、H.265、AV1、H.266、MV-HEVC、MPEG2、VP8、VP9\n" +
            "- 视频时长不超过 300 秒\n" +
            "- 视频帧率应低于 60 FPS")
    private String video_url;

    @ApiModelProperty(value = "Vidu 视频生成任务的唯一 ID\n" +
            "- 需通过查询任务接口获取，仅支持对平台生成的视频进行超清处理。\n" +
            "- 注：若同时传入 video_creation_id 和 video_url，系统默认优先使用 video_creation_id，忽略 video_url。")
    private String video_creation_id;

    @ApiModelProperty(value = "目标输出分辨率，默认值为 1080p。\n" +
            "- 可选值包括：1080p、2K、4K、8K。\n" +
            "- 设置的清晰度必须高于原视频分辨率，否则任务将返回失败。")
    private String upscale_resolution;

    @Size(max = 1048576, message = "透传参数最多1048576个字符")
    @ApiModelProperty(value = "透传参数\n" +
            "不做任何处理，仅数据传输\n" +
            "注：最多 1048576个字符")
    private String payload;

    @ApiModelProperty(value = "Callback 协议\n" +
            "需要您在创建任务时主动设置 callback_url，请求方法为 POST，当视频生成任务有状态变化时，Vidu 将向此地址发送包含任务最新状态的回调请求。回调请求内容结构与查询任务API的返回体一致\n" +
            "回调返回的\"status\"包括以下状态：\n" +
            "- processing 任务处理中\n" +
            "- success 任务完成（如发送失败，回调三次）\n" +
            "- failed 任务失败（如发送失败，回调三次）")
    private String callback_url;
}
