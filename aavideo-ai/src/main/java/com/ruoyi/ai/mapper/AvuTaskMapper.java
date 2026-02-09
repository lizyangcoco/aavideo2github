package com.ruoyi.ai.mapper;

import com.ruoyi.ai.domain.AvuTask;
import com.ruoyi.ai.domain.AvuTaskEntity;
import org.apache.ibatis.annotations.Param;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author lizyang
 * @date 2025-08-03
 */
@Mapper
public interface AvuTaskMapper {

    Long insertAvuTask(AvuTaskEntity taskEntity);
    void updateAvuTask(AvuTaskEntity taskEntity);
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
     * 删除任务请求
     *
     * @param id 任务请求主键
     * @return 结果
     */
    public int deleteAvuTaskById(Long id);

    /**
     * 批量删除任务请求
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAvuTaskByIds(Long[] ids);



}
