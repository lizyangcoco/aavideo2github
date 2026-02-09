package com.ruoyi.ai.service.impl;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.ai.data.en.TaskStateEnum;
import com.ruoyi.ai.domain.AvuReqConfigEntity;
import com.ruoyi.ai.domain.AvuTask;
import com.ruoyi.ai.domain.AvuTaskEntity;
import com.ruoyi.ai.mapper.AvuTaskMapper;
import com.ruoyi.ai.service.AvuTaskService;
import com.ruoyi.common.utils.AvuUtil;
import com.ruoyi.common.utils.DateUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

/**
 * @author lizyang
 * @date 2025-08-03
 */
@Slf4j
@Service
public class AvuTaskServiceImpl implements AvuTaskService {
    @Autowired
    private AvuTaskMapper taskMapper;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public AvuTaskEntity createTask(String callback_url, Long userId, AvuReqConfigEntity config, Object params) {
        AvuTaskEntity task = new AvuTaskEntity();
        task.setUserId(userId);
        // 生成任务ID
        String taskId = AvuUtil.generateShortTaskId(userId);
        task.setTaskId(taskId);
        // 创建成功
        task.setState(TaskStateEnum.CREATED.getCode());
        task.setReqRoute(config.getRoute());
        task.setReqParams(JSON.toJSONString(params));
        //task.setPointsDeducted(config.getPoints());
        task.setRetryCount(0);
        task.setCallbackUrl(callback_url);
        task.setDelFlag(0);
        taskMapper.insertAvuTask(task);
        return task;
    }

    @Override
    public void updateTask(AvuTaskEntity task) {
        taskMapper.updateAvuTask(task);
    }

    @Override
    public void failTask(AvuTaskEntity task, String errorMsg) {
        task.setState(TaskStateEnum.FAILED.getCode());
        task.setErrorMsg(errorMsg);
        task.setUpdateTime(new Date());
        updateTask(task);
    }

    @Override
    public void createTask(String taskParams, String callback_url, Long userId, AvuReqConfigEntity config) {

    }

    @Override
    public AvuTaskEntity getByTaskId(String taskId) {
        return taskMapper.getByTaskId(taskId);
    }

    @Override
    public AvuTaskEntity getByAuTaskId(String avTaskId) {
        return taskMapper.getByAuTaskId(avTaskId);
    }

    @Override
    public List<AvuTaskEntity> selectVideoResultTask(List<String> states, String startTime, String endTime) {
        return taskMapper.selectVideoResultTask(states, startTime, endTime);
    }

    @Autowired
    private AvuTaskMapper avuTaskMapper;

    /**
     * 查询任务请求
     *
     * @param id 任务请求主键
     * @return 任务请求
     */
    @Override
    public AvuTask selectAvuTaskById(Long id)
    {
        return avuTaskMapper.selectAvuTaskById(id);
    }

    /**
     * 查询任务请求列表
     *
     * @param avuTask 任务请求
     * @return 任务请求
     */
    @Override
    public List<AvuTask> selectAvuTaskList(AvuTask avuTask)
    {
        return avuTaskMapper.selectAvuTaskList(avuTask);
    }

    /**
     * 新增任务请求
     *
     * @param avuTask 任务请求
     * @return 结果
     */
    @Override
    public int insertAvuTask(AvuTask avuTask)
    {
        avuTask.setCreateTime(DateUtils.getNowDate());
        return avuTaskMapper.insertAvuTask(avuTask);
    }

    /**
     * 修改任务请求
     *
     * @param avuTask 任务请求
     * @return 结果
     */
    @Override
    public int updateAvuTask(AvuTask avuTask)
    {
        avuTask.setUpdateTime(DateUtils.getNowDate());
        return avuTaskMapper.updateAvuTask(avuTask);
    }

    /**
     * 批量删除任务请求
     *
     * @param ids 需要删除的任务请求主键
     * @return 结果
     */
    @Override
    public int deleteAvuTaskByIds(Long[] ids)
    {
        return avuTaskMapper.deleteAvuTaskByIds(ids);
    }

    /**
     * 删除任务请求信息
     *
     * @param id 任务请求主键
     * @return 结果
     */
    @Override
    public int deleteAvuTaskById(Long id)
    {
        return avuTaskMapper.deleteAvuTaskById(id);
    }

}
