package com.ruoyi.ai.controller;

import com.ruoyi.ai.data.dto.*;
import com.ruoyi.ai.data.vo.*;
import com.ruoyi.ai.domain.AvuReqConfigEntity;
import com.ruoyi.ai.mapper.AvuReqConfigMapper;
import com.ruoyi.ai.service.AvuApiBaseService;
import com.ruoyi.ai.service.AvuApiService;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.exception.ServiceException;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;

/**
 * @author lizyang
 * @date 2025-07-31 16:05
 * @Description: 创建视频任务-访问接口
 */
@RestController
@RequestMapping("/ai/avu")
@Slf4j
public class AvuApiController {


    @Autowired
    private AvuApiService avuApiService;
    @Autowired
    private AvuReqConfigMapper avuReqConfigMapper;
    @Autowired
    private AvuApiBaseService avuApiBaseService;

    /**
     * 图生视频接口 (Image to Video AI)
     * <p>
     * 接口调用流程：
     * 1. 创建调用任务：在本地任务表中插入新任务记录，生成本地task_id及其他相关信息
     * 2. 调用第三方接口：成功后根据本地task_id更新au_task_id字段
     * 3. 扣除用户积分：扣除当前用户积分，成功则返回结果，失败则返回错误信息
     * 4. 补偿机制：
     * -根据 au_callback_url 回掉主动回掉 callback_url 任务状态
     * - 提供根据 task_id 轮询 au_task_id 任务状态，状态有变化时主动回掉 callback_url
     * - 提供根据 task_id 查询任务结果的接口
     *
     * @param img2videoQ3DTO 图片转视频请求参数
     * @return AjaxResult 处理结果
     */
    @ApiOperation(value = "图片转视频", notes = "异步生成视频接口")
    @PostMapping("/image2video")// fixme 原接口升级支持Q3能力
    public AjaxResult image2video(@RequestBody @Validated EntImg2videoQ3DTO img2videoQ3DTO, HttpServletRequest request) {
        String routePath = getCurrentRoutePath(request);
        log.debug("接收图片转视频请求, 路径: {}", routePath);

        AvuReqConfigEntity reqConfig = getRouteConfig(routePath);
        img2videoQ3DTO.setAvuReqConfig(reqConfig);

        EntImg2videoQ3VO result = avuApiService.processImageToVideoQ3(img2videoQ3DTO);
        return AjaxResult.successEn(result);
    }

    @ApiOperation("参考视频")
    @PostMapping("/reference2video")
    public AjaxResult reference2Video(@RequestBody @Validated EntRef2videoDTO ref2videoDTO, HttpServletRequest request) {
        String routePath = getCurrentRoutePath(request);
        log.debug("接收参考视频请求, 路径: {}", routePath);

        AvuReqConfigEntity reqConfig = getRouteConfig(routePath);
        ref2videoDTO.setAvuReqConfig(reqConfig);

        EntRef2videoVO result = avuApiService.getReference2Video(ref2videoDTO);
        return AjaxResult.successEn(result);
    }

    @ApiOperation("首尾帧视频")
    @PostMapping("/start-end2video")
    public AjaxResult startEnd2Video(@RequestBody @Validated EntStartEnd2VideoDTO startEnd2VideoDTO, HttpServletRequest request) {
        String routePath = getCurrentRoutePath(request);
        log.debug("接收首尾帧视频请求, 路径: {}", routePath);

        // 获取并设置路由配置
        AvuReqConfigEntity reqConfig = getRouteConfig(routePath);
        startEnd2VideoDTO.setAvuReqConfig(reqConfig);

        EntStartEnd2VideoVO result = avuApiService.processStartEnd2Video(startEnd2VideoDTO);
        return AjaxResult.successEn(result);
    }


    @ApiOperation("文生视频")
    @PostMapping("/text2video")// fixme 原接口升级支持Q3能力
    public AjaxResult text2Video(@RequestBody @Validated EntText2VideoQ3DTO videoQ3DTO, HttpServletRequest request) {
        String routePath = getCurrentRoutePath(request);
        log.debug("接收文生视频请求, 路径: {}", routePath);

        // 获取并设置路由配置
        AvuReqConfigEntity reqConfig = getRouteConfig(routePath);
        videoQ3DTO.setAvuReqConfig(reqConfig);

        EntText2VideoQ3VO entText2VideoQ3VO = avuApiService.processText2VideoQ3(videoQ3DTO);
        return AjaxResult.successEn(entText2VideoQ3VO);
    }

    @ApiOperation("场景模板")
    @PostMapping("/template2video")
    public AjaxResult template2Video(@RequestBody @Validated EntTemplate2VideoDTO template2VideoDTO, HttpServletRequest request) {
        String routePath = getCurrentRoutePath(request);
        log.debug("接收场景模板视频请求, 路径: {}", routePath);

        // 获取并设置路由配置
        AvuReqConfigEntity reqConfig = getRouteConfig(routePath);
        template2VideoDTO.setAvuReqConfig(reqConfig);

        EntTemplate2VideoVO result = avuApiService.processTemplate2Video(template2VideoDTO);
        return AjaxResult.successEn(result);
    }


    @ApiOperation("模板成片")
    @PostMapping("/template-story")
    public AjaxResult templateStory(@RequestBody @Validated EntTemplateStoryDTO templateStoryDTO, HttpServletRequest request) {
        String routePath = getCurrentRoutePath(request);
        log.debug("接收模板成片请求, 路径: {}", routePath);

        // 获取并设置路由配置
        AvuReqConfigEntity reqConfig = getRouteConfig(routePath);
        templateStoryDTO.setAvuReqConfig(reqConfig);

        EntTemplateStoryVO result = avuApiService.processTemplateStory(templateStoryDTO);
        return AjaxResult.successEn(result);
    }

    @ApiOperation("智能超清-尊享")
    @PostMapping("/upscale-new")
    public AjaxResult upscaleNew(@RequestBody @Valid UpscaleNewDTO upscaleNewDTO, HttpServletRequest request) {
        String routePath = getCurrentRoutePath(request);
        log.info("开始处理智能超清-尊享请求, 路由路径: {}, 请求参数: {}", routePath, upscaleNewDTO);

        // 获取并设置路由配置
        AvuReqConfigEntity reqConfig = getRouteConfig(routePath);
        upscaleNewDTO.setAvuReqConfig(reqConfig);

        UpscaleNewVO result = avuApiService.processUpscaleNew(upscaleNewDTO);
        return AjaxResult.successEn(result);
    }

    @ApiOperation("对口型")
    @PostMapping("/lip-sync")
    public AjaxResult lipSync(@RequestBody @Validated EntLipSyncDTO lipSyncDTO, HttpServletRequest request) {
        String routePath = getCurrentRoutePath(request);
        // 获取并设置路由配置
        AvuReqConfigEntity reqConfig = getRouteConfig(routePath);
        lipSyncDTO.setAvuReqConfig(reqConfig);

        EntLipSyncVO result = avuApiService.processLipSync(lipSyncDTO);
        return AjaxResult.successEn(result);
    }


    /**
     * 主动查询任务结果
     * GET <a href="https://api.vidu.cn/ent/v2/tasks/">...</a>{id}/creations
     *
     * @param taskId 任务id，由创建任务接口创建成功返回
     * @return 任务创建结果
     */
    @GetMapping("/tasks/{id}/creations")
    public AjaxResult getTaskCreations(@PathVariable("id") @NotBlank(message = "任务ID不能为空") String taskId) {
        TaskCreationsVO taskCreationVO = avuApiBaseService.getTaskCreations(taskId);
        return AjaxResult.successEn(taskCreationVO);
    }

    /**
     * 取消任务
     * POST <a href="https://api.vidu.cn/ent/v2/tasks/">...</a>{id}/cancel
     *
     * @param taskId 任务id，由创建任务接口创建成功返回
     * @return 取消结果
     */
    @PostMapping("/tasks/{id}/cancel")
    public AjaxResult cancelTask(@PathVariable("id") @NotBlank(message = "任务ID不能为空") String taskId) {
        TaskCancelVO taskCancelVO = avuApiBaseService.cancelTask(taskId);
        return AjaxResult.successEn(taskCancelVO);
    }

    /**
     * 推荐提示词
     * POST <a href="https://api.vidu.cn/ent/v2/img2video-prompt-recommendation">...</a>
     *
     * @param promptRecommendationDTO 推荐提示词请求参数
     * @return 推荐提示词结果
     */
    @PostMapping("/img2video-prompt-recommendation")
    public AjaxResult recommendPrompts(@Valid @RequestBody PromptRecommendationDTO promptRecommendationDTO) {
        // todo 创建本地任务
        PromptRecommendationVO promptRecommendationVO = avuApiBaseService.recommendPrompts(promptRecommendationDTO);
        return AjaxResult.successEn(promptRecommendationVO);
    }

    // ======================================================================

    /**
     * 获取当前请求的路由路径
     *
     * @param request HTTP请求
     * @return 路由路径
     */
    private String getCurrentRoutePath(HttpServletRequest request) {
        String requestURI = request.getRequestURI();
        String contextPath = request.getContextPath();
        return requestURI.substring(contextPath.length());
    }


    /**
     * 根据路由路径获取配置信息
     * fixme 这部分逻辑应该放到缓存中处理
     *
     * @param routePath 路由路径
     * @return 路由配置实体
     */
    private AvuReqConfigEntity getRouteConfig(String routePath) {
        AvuReqConfigEntity reqConfig = avuReqConfigMapper.selectAvuReqConfigByRoute(routePath);
        if (reqConfig == null) {
            log.warn("未找到路由路径 {} 对应的接口配置", routePath);
            //throw new ServiceException("暂无接口配置");
            throw new ServiceException("No interface configuration found");
        }
        return reqConfig;
    }




}
