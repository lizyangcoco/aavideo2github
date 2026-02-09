package com.ruoyi.ai.service;

import java.util.List;
import com.ruoyi.ai.domain.UserMessage;

/**
 * 【请填写功能名称】Service接口
 *
 * @author ruoyi
 * @date 2025-12-02
 */
public interface IUserMessageService
{
    /**
     * 查询【请填写功能名称】
     *
     * @param name 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public UserMessage selectUserMessageByName(String name);

    /**
     * 查询【请填写功能名称】列表
     *
     * @param userMessage 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<UserMessage> selectUserMessageList(UserMessage userMessage);

    /**
     * 新增【请填写功能名称】
     *
     * @param userMessage 【请填写功能名称】
     * @return 结果
     */
    public int insertUserMessage(UserMessage userMessage);

    /**
     * 修改【请填写功能名称】
     *
     * @param userMessage 【请填写功能名称】
     * @return 结果
     */
    public int updateUserMessage(UserMessage userMessage);

    /**
     * 批量删除【请填写功能名称】
     *
     * @param names 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteUserMessageByNames(String[] names);

    /**
     * 删除【请填写功能名称】信息
     *
     * @param name 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteUserMessageByName(String name);
}
