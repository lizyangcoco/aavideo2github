package com.ruoyi.ai.data.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author lizyang
 * @date 2025-08-15
 */
@Data
public class EntLipSyncDTO
        extends BaseDTO {

    @NotNull(message = "原视频URL不能为空")
    @ApiModelProperty(value = "原视频 URL（需要确保可访问）\n" +
            "模型将以此参数中传入的视频为画面来匹配口型的视频\n" +
            "注1：视频仅支持格式：mp4、mov、avi；\n" +
            "注2：支持1 - 600秒，建议时长在10秒到120秒；\n" +
            "注3：文件大小不超过5G；\n" +
            "注4 ：视频本身要求编码格式为 H.264 格式，若不是，可通过下述方法转换。请参见 编码格式转换；\n" +
            "注5：视频内容免涉肖像权，否则会被下架或销毁\n" +
            "注6：对于视频素材的规范性要求：\n" +
            "        - 人脸画面：要求真人出镜（如果是卡通人物，需要人物五官和真人比例相近），画面中的人脸说话时，建议正对镜头，水平转动不超过45度，俯仰不超过15度；人脸尽量不遮挡，面部光线稳定；\n" +
            "        - 说话音频：对音频无限制。")
    private String video_url;

    @ApiModelProperty(value = "音频文件url\n" +
            "对口型视频中使用的文字、音色，以音频文件的内容为准\n" +
            "注1：支持格式：wav、mp3、wma、m4a、aac、ogg\n" +
            "注2 ：音频时长大于1s，小于600s\n" +
            "注3：大小要求：不超过100MB")
    private String audio_url;

    @ApiModelProperty(value = "对口型视频生成时使用的文本内容\n" +
            "注1：文字内容不少于4个字符，不超过2000字符（2-1000个汉字或4-2000个英文）。\n" +
            "注2：与audio_url同时有值时，以audio_url中的内容生成")
    private String text;

    @ApiModelProperty(value = "语速，默认为1.0\n" +
            "- 1.0为正常语速，范围[0.5-1.5]，值为0.5时播报语速最慢，值为1.5时播报语速最快；\n" +
            "- 仅文字生成时生效")
    private Float speed;

    @ApiModelProperty(value = "音色ID\n" +
            "- 系统提供多种音色可供选择，具体音色效果、音色ID、音色语种对应关系见文档：音色列表\n" +
            "- 仅文字生成时生效")
    private String character_id;

    @ApiModelProperty(value = "音量大小\n" +
            "- 范围 0 - 10，默认为0，代表正常音量，值越大音量越高\n" +
            "- 男声1 - 20、女声1 - 23 间的音色不支持音量调节，具体见文档：音色列表\n" +
            "- 仅文字生成时生效")
    private Integer volume;

    @ApiModelProperty(value = "语种\n" +
            "- 多语种音色在生成时必须选择对应语种；\n" +
            "- 可选语种见文档：音色列表\n" +
            "- 仅文字生成时生效")
    private String language;

    @ApiModelProperty(value = "Callback 协议\n" +
            "需要您在创建任务时主动设置 callback_url，请求方法为 POST，当视频生成任务有状态变化时，Vidu 将向此地址发送包含任务最新状态的回调请求。回调请求内容结构与查询任务API的返回体一致\n" +
            "回调返回的\"status\"包括以下状态：\n" +
            "        - processing任务处理中\n" +
            "- success任务完成（如发送失败，回调3次）\n" +
            "        - failed任务失败（如发送失败，回调3次）\n" +
            "Vidu采用回调签名算法进行认证，详情见：回调签名算法")
    private String callback_url;
}
