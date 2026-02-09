package com.ruoyi.ai.controller;

import com.ruoyi.ai.data.dto.TaskCallbackDTO;
import com.ruoyi.ai.service.AvuCallbackService;
import com.ruoyi.common.core.domain.AjaxResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

/**
 * @author lizyang
 * @date 2025-08-05 avu向本地任务状态接口
 */
@RestController
@RequestMapping("/ent/v2")
@Slf4j
public class AvuCallbackController {


    @Autowired
    private AvuCallbackService avuCallbackService;


    /**
     * 处理avu系统任务状态回调，
     * 并向本地任务状态表回写数据，确保任务状态一致
     * 再向客户系统回调任务状态
     * POST callback url
     *
     * @param taskCallbackDTO 任务回调请求参数
     * @return 处理结果
     */
    @PostMapping("/tasks/callback")
    public AjaxResult handleTaskCallback(@Valid @RequestBody TaskCallbackDTO taskCallbackDTO) {
        try {
            log.info("开始处理avu系统任务状态回调，任务ID: {}", taskCallbackDTO.getId());
            boolean result = avuCallbackService.handleTaskCallback(taskCallbackDTO);
            if (result) {
                //return AjaxResult.successEn("回调处理成功");
                return AjaxResult.successEn("Callback processed successfully");
            } else {
                log.warn("avu系统任务状态回调处理失败，任务ID: {}", taskCallbackDTO.getId());
                //return AjaxResult.error("回调处理失败");
                return AjaxResult.error("Callback processing failed");
            }
        } catch (Exception e) {
            log.error("处理avu系统任务状态回调时发生异常，任务ID: {}", taskCallbackDTO.getId(), e);
            //return AjaxResult.error("处理任务回调失败: " + e.getMessage());
            return AjaxResult.error("Failed to process task callback: " + e.getMessage());
        }
    }

    @PostMapping("/tasks/callback/v2")
    public AjaxResult handleTaskCallbackv2(@Valid @RequestBody TaskCallbackDTO taskCallbackDTO) {
        // 模拟业务系统回掉
        log.info("模拟业务系统回掉接受数据={}", taskCallbackDTO.getId());
        //return AjaxResult.successEn("回调处理成功");
        return AjaxResult.successEn("Callback processed successfully");
    }


}
