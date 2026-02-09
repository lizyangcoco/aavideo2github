package com.ruoyi.ai.data.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author lizyang
 * @date 2025-08-05
 */
@Data
@ApiModel("推荐提示词结果")
public class PromptRecommendationVO {
    @ApiModelProperty(value = "Vidu 生成的任务ID")
    private String task_id;

    @ApiModelProperty(value = "本次调用的图像参数")
    private List<String> images;

    @ApiModelProperty(value = "本次调用的推荐提示词的数量参数")
    private Integer count;

    @ApiModelProperty(value = "提示词推荐结果")
    private List<PromptResult> prompts;

    @ApiModelProperty(value = "任务创建时间")
    private String created_at;

    /**
     * 提示词结果
     */
    @Data
    @ApiModel("提示词结果")
    public static class PromptResult {
        @ApiModelProperty(value = "类型，template(特效）、img2video（图生视频）")
        private String type;

        @ApiModelProperty(value = "推荐的提示词文本，适用于给用户展示")
        private String content;

        @ApiModelProperty(value = "实际调用的提示词文本，仅当type=template时返回")
        private String prompt;

        @ApiModelProperty(value = "推荐提示词所关联的模板枚举值，仅当type=template时返回")
        private String template;

        @ApiModelProperty(value = "推荐输出分辨率，仅当type=template时返回")
        private String resolution;
    }
}
