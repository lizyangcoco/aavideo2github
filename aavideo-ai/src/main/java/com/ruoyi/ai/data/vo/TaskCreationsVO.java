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
public class TaskCreationsVO {

//    @ApiModelProperty(value = "任务ID")
//    private String id;


    @ApiModelProperty(value = "处理状态，可选值：created 创建成功, queueing 任务排队中, processing 任务处理中, success 任务成功, failed 任务失败")
    private String state;

    @ApiModelProperty(value = "错误码，具体见错误码表")
    private String err_code;

    @ApiModelProperty(value = "该任务消耗的积分数量，单位：积分")
    private Integer credits;

    @ApiModelProperty(value = "本次任务调用时传入的透传参数")
    private String payload;

    @ApiModelProperty(value = "生成物结果")
    private List<CreationResult> creations;

    /**
     * 生成物结果
     */
    @Data
    @ApiModel("生成物结果")
    public static class CreationResult {

        @ApiModelProperty(value = "生成物id，用来标识不同的生成物")
        private String id;

        @ApiModelProperty(value = "生成物URL，一个小时有效期")
        private String url;

        @ApiModelProperty(value = "生成物封面，一个小时有效期")
        private String cover_url;
    }
}
