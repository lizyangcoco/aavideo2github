package com.ruoyi.ai.data.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.List;

/**
 * @author lizyang
 * @date 2025-08-05
 */
@Data
@ApiModel("推荐提示词请求")
public class PromptRecommendationDTO {
    @NotEmpty(message = "图片不能为空")
    @ApiModelProperty(value = "输入图片，当前仅支持一张图片，支持传入 Base64 编码或图片 URL")
    private List<String> images;

    @NotEmpty(message = "推荐提示词类型不能为空")
    @ApiModelProperty(value = "推荐提示词类型，可选枚举值：template(特效）、img2video（图生视频）")
    private List<String> type;

    @ApiModelProperty(value = "目标分辨率，默认：360p，可选枚举值：360p，720p")
    private String resolution;

    @ApiModelProperty(value = "返回推荐提示词的数量，默认值为 5，支持范围：1~10")
    private Integer count;
}
