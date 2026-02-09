package com.ruoyi.ai.service;

import com.ruoyi.ai.data.dto.PromptRecommendationDTO;
import com.ruoyi.ai.data.vo.CreditsVO;
import com.ruoyi.ai.data.vo.PromptRecommendationVO;
import com.ruoyi.ai.data.vo.TaskCancelVO;
import com.ruoyi.ai.data.vo.TaskCreationsVO;

/**
 * @author lizyang
 * @date 2025-08-05
 */
public interface AvuApiBaseService {


    /**
     * 查询任务创建结果
     *
     * @param taskId 任务ID
     * @return 任务创建结果
     */
    TaskCreationsVO getTaskCreations(String taskId);
    TaskCreationsVO getTaskCreationsNoUpdate(String taskId);//只查询不进行回写

    /**
     * 取消任务
     *
     * @param taskId 任务ID
     * @return 取消结果
     */
    TaskCancelVO cancelTask(String taskId);

    /**
     * 查询积分
     *
     * @param showDetail 是否展示全部生效中的资源包详情
     * @return 积分信息
     */
    CreditsVO getCredits(boolean showDetail);

    /**
     * 推荐提示词
     *
     * @param promptRecommendationDTO 推荐提示词请求参数
     * @return 推荐提示词结果
     */
    PromptRecommendationVO recommendPrompts(PromptRecommendationDTO promptRecommendationDTO);
}
