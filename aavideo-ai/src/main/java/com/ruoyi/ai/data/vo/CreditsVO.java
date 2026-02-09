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
@ApiModel("积分查询结果")
public class CreditsVO {
    @ApiModelProperty(value = "剩余可用积分总数")
    private List<RemainingCredit> remains;

    @ApiModelProperty(value = "资源包详情")
    private List<PackageInfo> packages;

    /**
     * 剩余积分信息
     */
    @Data
    @ApiModel("剩余积分信息")
    public static class RemainingCredit {
        @ApiModelProperty(value = "资源包类型，可选值：test 测试资源包、metered 积分资源包、concurrent 并发资源包")
        private String type;

        @ApiModelProperty(value = "该类型资源包剩余的总积分")
        private Integer credit_remain;

        @ApiModelProperty(value = "可用并发数上限")
        private Integer concurrency_limit;

        @ApiModelProperty(value = "当前已使用并发数")
        private Integer current_concurrency;

        @ApiModelProperty(value = "当前排队任务数")
        private Integer queue_count;
    }

    /**
     * 资源包信息
     */
    @Data
    @ApiModel("资源包信息")
    public static class PackageInfo {
        @ApiModelProperty(value = "资源包 id")
        private String id;

        @ApiModelProperty(value = "资源包名称")
        private String name;

        @ApiModelProperty(value = "资源包类型，可选值：test 测试资源包、metered 积分资源包、concurrent 并发资源包")
        private String type;

        @ApiModelProperty(value = "并发数")
        private Integer concurrency;

        @ApiModelProperty(value = "积分总量")
        private Integer credit_amount;

        @ApiModelProperty(value = "积分余量")
        private Integer credit_remain;

        @ApiModelProperty(value = "订单创建时间")
        private String created_at;

        @ApiModelProperty(value = "购买时间")
        private String purchase_at;

        @ApiModelProperty(value = "生效时间")
        private String valid_from;

        @ApiModelProperty(value = "失效时间")
        private String valid_to;
    }
}
