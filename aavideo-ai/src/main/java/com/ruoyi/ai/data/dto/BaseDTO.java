package com.ruoyi.ai.data.dto;

import com.ruoyi.ai.domain.AvuReqConfigEntity;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author lizyang
 * @date 2025-08-04
 */
@Data
public class BaseDTO {

    @ApiModelProperty(value = "路由配置参数")
    private AvuReqConfigEntity avuReqConfig;

}
