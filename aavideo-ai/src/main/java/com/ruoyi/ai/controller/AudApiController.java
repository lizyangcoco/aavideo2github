package com.ruoyi.ai.controller;

import com.ruoyi.ai.data.dto.EntText2AudioDTO;
import com.ruoyi.ai.data.dto.EntTiming2AudioDTO;
import com.ruoyi.ai.data.vo.EntText2AudioVO;
import com.ruoyi.ai.data.vo.EntTiming2AudioVO;
import com.ruoyi.ai.domain.AvuReqConfigEntity;
import com.ruoyi.ai.service.impl.AudApiServiceImpl;
import com.ruoyi.common.core.domain.AjaxResult;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;

/**
 * @author lizyang
 * @date 2025-08-15
 * * @Description: 创建音频任务-访问接口
 */

@RestController
@RequestMapping("/ai/aud")
@Slf4j
public class AudApiController extends BaseController {


    @Autowired
    private AudApiServiceImpl audApiService;

    @ApiOperation("文生音频")
    @PostMapping("/v2/text2audio")
    public AjaxResult text2Audio(@RequestBody @Validated EntText2AudioDTO text2AudioDTO, HttpServletRequest request) {
        String routePath = getCurrentRoutePath(request);
        log.info("开始处理文生音频请求, 路由路径: {}, 请求参数: {}", routePath, text2AudioDTO);

        // 获取并设置路由配置
        AvuReqConfigEntity reqConfig = getRouteConfig(routePath);
        text2AudioDTO.setAvuReqConfig(reqConfig);

        EntText2AudioVO result = audApiService.processText2Audio(text2AudioDTO);
        return AjaxResult.successEn(result);
    }

    @ApiOperation("可控文生音效")
    @PostMapping("/v2/timing2audio")
    public AjaxResult timing2Audio(@RequestBody @Validated EntTiming2AudioDTO timing2AudioDTO, HttpServletRequest request) {
        String routePath = getCurrentRoutePath(request);
        log.info("开始处理可控文生音效请求, 路由路径: {}, 请求参数: {}", routePath, timing2AudioDTO);

        // 获取并设置路由配置
        AvuReqConfigEntity reqConfig = getRouteConfig(routePath);
        timing2AudioDTO.setAvuReqConfig(reqConfig);

        EntTiming2AudioVO result = audApiService.processTiming2Audio(timing2AudioDTO);
        return AjaxResult.successEn(result);
    }

}
