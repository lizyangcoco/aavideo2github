package com.ruoyi.ai.service;

import com.ruoyi.ai.data.dto.*;
import com.ruoyi.ai.data.vo.*;
import com.ruoyi.ai.domain.AvuTaskEntity;

/**
 * @author lizyang
 * @date 2025-07-31
 */
public interface AvuApiService {
    EntImg2videoVO processImageToVideo(EntImg2videoDTO img2videoDTO);
    EntImg2videoQ3VO processImageToVideoQ3(EntImg2videoQ3DTO img2videoQ3DTO);

    /**
     * 参考视频接口
     *
     * @param ref2videoDTO 参考视频请求参数
     * @return 参考视频响应结果
     */
    EntRef2videoVO getReference2Video(EntRef2videoDTO ref2videoDTO);

    /**
     * 首尾帧视频生成接口
     *
     * @param startEnd2VideoDTO 首尾帧视频生成请求参数
     * @return 首尾帧视频生成响应结果
     */
    EntStartEnd2VideoVO processStartEnd2Video(EntStartEnd2VideoDTO startEnd2VideoDTO);

    /**
     * 文生视频接口
     *
     * @param text2VideoDTO 文生视频请求参数
     * @return 文生视频响应结果
     */
    EntText2VideoVO processText2Video(EntText2VideoDTO text2VideoDTO);
    EntText2VideoQ3VO processText2VideoQ3(EntText2VideoQ3DTO text2VideoQ3DTO);

    /**
     * 场景模板视频生成接口
     *
     * @param template2VideoDTO 场景模板视频生成请求参数
     * @return 场景模板视频生成响应结果
     */
    EntTemplate2VideoVO processTemplate2Video(EntTemplate2VideoDTO template2VideoDTO);

    /**
     * 模板成片视频生成接口
     *
     * @param templateStoryDTO 模板成片视频生成请求参数
     * @return 模板成片视频生成响应结果
     */
    EntTemplateStoryVO processTemplateStory(EntTemplateStoryDTO templateStoryDTO);

    /**
     * 智能超清-尊享接口
     *
     * @param upscaleNewDTO 智能超清请求参数
     * @return 智能超清响应结果
     */
    UpscaleNewVO processUpscaleNew(UpscaleNewDTO upscaleNewDTO);
    /**
     * 对口型接口
     *
     * @param lipSyncDTO 对口型请求参数
     * @return 对口型响应结果
     */
    EntLipSyncVO processLipSync(EntLipSyncDTO lipSyncDTO);

    //=================================================================================================================
    void updateTaskStatus(AvuTaskEntity task, String state, String avuTaskId);
    void updateTaskBasedOnStatus(AvuTaskEntity task, String state, String avuTaskId);


    }
