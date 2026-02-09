package com.ruoyi.ai.service;

import com.ruoyi.ai.domain.AvuReqConfigEntity;
import com.ruoyi.ai.domain.AvuTask;
import com.ruoyi.ai.domain.AvuTaskEntity;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author lizyang
 * @date 2025-08-03
 */
public interface AvuTaskService {

    /**
     * 创建任务
     *
     * @param callback_url 为业务系统的回调地址
     * @param userId       用户 id
     * @param config       请求参数
     * @return AvuTaskEntity
     */
    AvuTaskEntity createTask(String callback_url,
                             Long userId,
                             AvuReqConfigEntity config,
                             Object params
    );
    // 更新任务表
    void updateTask(AvuTaskEntity task);
    // 任务失败
    void failTask(AvuTaskEntity task, String errorMsg);
    void createTask(String taskParams, String callback_url, Long userId, AvuReqConfigEntity config);


    /**
     * 根据taskId查询
     */
    AvuTaskEntity getByTaskId(String taskId);
    AvuTaskEntity getByAuTaskId(String avTaskId);
   List<AvuTaskEntity> selectVideoResultTask(@Param("states") List<String> states
           , @Param("startTime") String startTime, @Param("endTime") String endTime);



    /**
     * 查询任务请求
     *
     * @param id 任务请求主键
     * @return 任务请求
     */
    public AvuTask selectAvuTaskById(Long id);

    /**
     * 查询任务请求列表
     *
     * @param avuTask 任务请求
     * @return 任务请求集合
     */
    public List<AvuTask> selectAvuTaskList(AvuTask avuTask);

    /**
     * 新增任务请求
     *
     * @param avuTask 任务请求
     * @return 结果
     */
    public int insertAvuTask(AvuTask avuTask);

    /**
     * 修改任务请求
     *
     * @param avuTask 任务请求
     * @return 结果
     */
    public int updateAvuTask(AvuTask avuTask);

    /**
     * 批量删除任务请求
     *
     * @param ids 需要删除的任务请求主键集合
     * @return 结果
     */
    public int deleteAvuTaskByIds(Long[] ids);

    /**
     * 删除任务请求信息
     *
     * @param id 任务请求主键
     * @return 结果
     */
    public int deleteAvuTaskById(Long id);
}
