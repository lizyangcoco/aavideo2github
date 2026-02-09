package com.ruoyi.ai.service.impl;

import com.ruoyi.ai.data.dto.PromptRecommendationDTO;
import com.ruoyi.ai.data.vo.CreditsVO;
import com.ruoyi.ai.data.vo.PromptRecommendationVO;
import com.ruoyi.ai.data.vo.TaskCancelVO;
import com.ruoyi.ai.data.vo.TaskCreationsVO;
import com.ruoyi.ai.domain.AvuTaskEntity;
import com.ruoyi.ai.service.AvuApiBaseService;
import com.ruoyi.ai.service.AvuTaskService;
import com.ruoyi.util.RequestUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * @author lizyang
 * @date 2025-08-05
 */
@Service
@Slf4j
public class AvuApiBaseServiceImpl implements AvuApiBaseService {

    @Autowired
    private RequestUtil requestUtil;
    @Autowired
    private AvuTaskService taskService;

    @Override
    public TaskCreationsVO getTaskCreations(String taskId) {
        AvuTaskEntity avuTask = taskService.getByTaskId(taskId);
        //Optional.ofNullable(avuTask).orElseThrow(() -> new RuntimeException("任务不存在"));
        Optional.ofNullable(avuTask).orElseThrow(() -> new RuntimeException("Task does not exist"));
        if (ObjectUtils.isEmpty(avuTask.getAuTaskId())) {
            //throw new RuntimeException("任务不存在");
            throw new RuntimeException("Task does not exist");
        }
        // 换avTaskId查询
        TaskCreationsVO taskCreationsVO = requestUtil.getTaskCreations(avuTask.getAuTaskId());

        // 更新本地任务状态
        if (taskCreationsVO != null) {
            if (ObjectUtils.notEqual(taskCreationsVO.getState(), avuTask.getState())) {
                // 状态有变化同步本地状态
                avuTask.setState(taskCreationsVO.getState());
                taskService.updateTask(avuTask);
            }
        }
        return taskCreationsVO;
    }

    @Override
    public TaskCreationsVO getTaskCreationsNoUpdate(String taskId) {
        AvuTaskEntity avuTask = taskService.getByTaskId(taskId);
        //Optional.ofNullable(avuTask).orElseThrow(() -> new RuntimeException("任务不存在"));
        Optional.ofNullable(avuTask).orElseThrow(() -> new RuntimeException("Task does not exist"));
        // 换avTaskId查询
        return requestUtil.getTaskCreations(avuTask.getAuTaskId());
    }

    @Override
    public TaskCancelVO cancelTask(String taskId) {
        AvuTaskEntity avuTask = taskService.getByTaskId(taskId);
        //Optional.ofNullable(avuTask).orElseThrow(() -> new RuntimeException("任务不存在"));
        Optional.ofNullable(avuTask).orElseThrow(() -> new RuntimeException("Task does not exist"));
        // 取消任务请求
        TaskCancelVO taskCancelVO = requestUtil.cancelTask(avuTask.getAuTaskId());

        if (taskCancelVO != null) {
            // 如果取消成功，更新本地任务状态
            if (taskCancelVO.getCode() == null) {
                // 成功示例是返回空对象，更新本地状态为取消
                avuTask.setState("cancelled");
                taskService.updateTask(avuTask);
                log.info("本地任务状态已更新为已取消，任务ID: {}", taskId);
            } else {
                // 取消任务失败
                log.warn("任务取消失败，任务ID: {}, 错误码: {}, 错误信息: {}",
                        taskId, taskCancelVO.getCode(), taskCancelVO.getMessage());
            }
        }

        return taskCancelVO;
    }

    @Override
    public CreditsVO getCredits(boolean showDetail) {
        try {
            CreditsVO creditsVO = requestUtil.getCredits(showDetail);
            log.info("积分查询成功，是否显示详情: {}", showDetail);
            return creditsVO;
        } catch (Exception e) {
            log.error("积分查询失败，是否显示详情: {}", showDetail, e);
            //throw new RuntimeException("积分查询失败", e);
            throw new RuntimeException("Credit query failed", e);
        }
    }

    @Override
    public PromptRecommendationVO recommendPrompts(PromptRecommendationDTO promptRecommendationDTO) {
        try {
            PromptRecommendationVO promptRecommendationVO = requestUtil.recommendPrompts(promptRecommendationDTO);
            log.info("推荐提示词请求成功");
            return promptRecommendationVO;
        } catch (Exception e) {
            log.error("推荐提示词请求失败", e);
            //throw new RuntimeException("推荐提示词请求失败", e);
            throw new RuntimeException("Failed to request recommended prompts", e);
        }
    }

}
