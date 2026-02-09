package com.ruoyi.ai.service.impl;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.ai.data.dto.TaskCallbackDTO;
import com.ruoyi.ai.domain.AvuTaskEntity;
import com.ruoyi.ai.service.AvuCallbackService;
import com.ruoyi.ai.service.AvuTaskService;
import com.ruoyi.common.utils.http.HttpUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.Optional;

/**
 * @author lizyang
 * @date 2025-08-05
 */
@Slf4j
@Service
public class AvuCallbackServiceImpl implements AvuCallbackService {
    @Autowired
    private AvuTaskService taskService;


    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean handleTaskCallback(TaskCallbackDTO callback) {
        String avuTaskId = callback.getId();
        // avuTaskId
        AvuTaskEntity avuTask = taskService.getByAuTaskId(avuTaskId);
        //Optional.ofNullable(avuTask).orElseThrow(() -> new RuntimeException("任务不存在"));
        Optional.ofNullable(avuTask).orElseThrow(() -> new RuntimeException("Task does not exist"));
        // 第一步、更新任务表状态
        avuTask.setState(callback.getState());
        avuTask.setErrorCode(callback.getErr_code());
        avuTask.setUpdateBy("三方系统回写");
        avuTask.setUpdateTime(new Date());


        // 第二步、向业务系统回调
        String callbackUrl = avuTask.getCallbackUrl();
        // 模拟系统回掉。http://127.0.0.1:30919/ent/v2/tasks/callback/v2
        // fixme正常修改后改为业务系统地址
        //callbackUrl = "http://127.0.0.1:30919/ent/v2/tasks/callback/v2";
        log.info("向业务系统回掉callbackUrl={}", callbackUrl);
        if (StringUtils.isNotBlank(callbackUrl)) {
            // 发送回调请求
            try {
                // json格式发送
                String response = HttpUtils.sendPost(callbackUrl, JSON.toJSONString(callbackUrl), MediaType.APPLICATION_JSON_VALUE);
                log.info("回调业务系统成功，返回结果：{}", response);
                return true;
            } catch (Exception e) {
                avuTask.setErrorMsg(e.getMessage());
                log.error("回调业务系统失败，url:{}，错误信息：{}", callbackUrl, e.getMessage());
                return false;
            }
        } else {
            avuTask.setErrorMsg("回调业务系统失败，callbackUrl为空");

            log.warn("回调业务系统失败，callbackUrl为空");
        }
        taskService.updateTask(avuTask);
        return false;
    }


}
