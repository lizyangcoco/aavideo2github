package com.ruoyi.ai.service;

import com.ruoyi.ai.data.dto.TaskCallbackDTO;

/**
 * @author lizyang
 * @date 2025-08-05
 */
public interface AvuCallbackService {


    /**
     * 处理任务回调
     *
     * @param taskCallbackDTO 任务回调请求参数
     * @return 处理结果
     */
    boolean handleTaskCallback(TaskCallbackDTO taskCallbackDTO);
}
