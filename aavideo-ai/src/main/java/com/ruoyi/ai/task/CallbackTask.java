package com.ruoyi.ai.task;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.ai.data.en.TaskStateEnum;
import com.ruoyi.ai.data.vo.TaskCreationsVO;
import com.ruoyi.ai.domain.AvuTaskEntity;
import com.ruoyi.ai.service.AvuApiBaseService;
import com.ruoyi.ai.service.AvuTaskService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.http.HttpUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * @author lizyang
 * @date 2025-08-06 查询接口状态进行任务回掉
 */
@Slf4j
@Component("callbackTask")
public class CallbackTask {

    @Autowired
    private AvuTaskService avuTaskService;
    @Autowired
    private AvuApiBaseService avuApiBaseService;
    // 最大重试次数
    @Value("${callbackTask.max.retryCount:3}")
    private String maxRetryCount;
    @Autowired
    private AvuTaskService taskService;

    private static final ThreadPoolExecutor couponThreadPool
            = new ThreadPoolExecutor(8, 15, 10L,
            TimeUnit.SECONDS, new LinkedBlockingQueue<Runnable>(Integer.MAX_VALUE));


    // 视频处理接口
    public void videoResultTask() {
        // 查询当天任务请求表中状态为 processing 的数据
        List<String> states = Collections.singletonList(TaskStateEnum.PROCESSING.getCode());

        // 获取当天开始时间和当前时间
        LocalDateTime startTime = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0);
        LocalDateTime endTime = LocalDateTime.now();
        String startTimeStr = DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", DateUtils.toDate(startTime));
        String endTimeStr = DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", DateUtils.toDate(endTime));

        List<AvuTaskEntity> taskList = avuTaskService.selectVideoResultTask(states, startTimeStr, endTimeStr);
        if (CollectionUtils.isEmpty(taskList)) {
            log.info("没有需要处理的任务={}", endTime);
            return;
        }

        // 按照1000为一个list进行处理
        List<List<AvuTaskEntity>> partitions = new ArrayList<>(
                taskList.stream()
                        .collect(Collectors.groupingBy(item -> taskList.indexOf(item) / 1000))
                        .values()
        );

        partitions.forEach(partition ->
                couponThreadPool.execute(() ->
                        partition.forEach(this::processTask)
                )
        );
    }

    /**
     * 处理单个任务
     *
     * @param task 任务实体
     */
    private void processTask(AvuTaskEntity task) {
        log.info("开始处理任务={}", task);

        // 主动查询三方处理状态
        TaskCreationsVO taskResult = avuApiBaseService.getTaskCreationsNoUpdate(task.getTaskId());
        if (ObjectUtils.isEmpty(taskResult)) {
            log.info("任务处理结果查询失败，任务ID: {}", task.getTaskId());
            return;
        }

        // 当任务状态发生变化且为成功状态时，发送回调
        if (!taskResult.getState().equals(task.getState())
                && TaskStateEnum.SUCCESS.getCode().equals(taskResult.getState())) {
            // 重试次数小于最大重试次数时才执行回调
            if (task.getRetryCount() < Integer.parseInt(maxRetryCount)) {
                String callbackUrl = task.getCallbackUrl();
                // 发送回调请求
                try {
                    // 将任务结果以JSON格式发送
                    String response = HttpUtils.sendPost(callbackUrl, JSON.toJSONString(taskResult), MediaType.APPLICATION_JSON_VALUE);
                    // 状态有变化同步本地状态
                    task.setState(taskResult.getState());
                    task.setUpdateTime(new Date());
                    task.setUpdateBy("job更新");
                    taskService.updateTask(task);
                    log.info("回调业务系统成功，返回结果：{}", response);
                } catch (Exception e) {
                    log.error("回调业务系统失败，url:{}，错误信息：{}", callbackUrl, e.getMessage());
                }
            }
        }
    }

}
