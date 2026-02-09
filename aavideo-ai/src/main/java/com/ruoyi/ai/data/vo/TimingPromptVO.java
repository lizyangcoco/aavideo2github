package com.ruoyi.ai.data.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author lizyang
 * @date 2025-08-15
 */
@Data
public class TimingPromptVO {
    @ApiModelProperty(value = "起始时间")
    private Float from;

    @ApiModelProperty(value = "结束时间")
    private Float to;

    @ApiModelProperty(value = "音效描述提示词")
    private String prompt;
}
