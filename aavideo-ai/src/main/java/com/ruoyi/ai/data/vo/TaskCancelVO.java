package com.ruoyi.ai.data.vo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
/**
 * @author lizyang
 * @date 2025-08-05
 */
@Data
@ApiModel("任务取消结果")
public class TaskCancelVO {
    @ApiModelProperty(value = "错误码")
    private Integer code;

    @ApiModelProperty(value = "错误原因")
    private String reason;

    @ApiModelProperty(value = "错误信息")
    private String message;

    @ApiModelProperty(value = "元数据")
    private Metadata metadata;
    /**
     * 元数据
     */
    @Data
    @ApiModel("元数据")
    public static class Metadata {
        @ApiModelProperty(value = "追踪ID")
        private String trace_id;
    }

}
