package com.ruoyi.ai.service.impl;

import java.util.List;

import com.ruoyi.ai.domain.UserMessage;
import com.ruoyi.ai.mapper.UserMessageMapper;
import com.ruoyi.ai.service.IUserMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author ruoyi
 * @date 2025-12-02
 */
@Service
public class UserMessageServiceImpl implements IUserMessageService
{
    @Autowired
    private UserMessageMapper userMessageMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param name 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public UserMessage selectUserMessageByName(String name)
    {
        return userMessageMapper.selectUserMessageByName(name);
    }

    /**
     * 查询【请填写功能名称】列表
     *
     * @param userMessage 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<UserMessage> selectUserMessageList(UserMessage userMessage)
    {
        return userMessageMapper.selectUserMessageList(userMessage);
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param userMessage 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertUserMessage(UserMessage userMessage)
    {
        return userMessageMapper.insertUserMessage(userMessage);
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param userMessage 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateUserMessage(UserMessage userMessage)
    {
        return userMessageMapper.updateUserMessage(userMessage);
    }

    /**
     * 批量删除【请填写功能名称】
     *
     * @param names 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteUserMessageByNames(String[] names)
    {
        return userMessageMapper.deleteUserMessageByNames(names);
    }

    /**
     * 删除【请填写功能名称】信息
     *
     * @param name 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteUserMessageByName(String name)
    {
        return userMessageMapper.deleteUserMessageByName(name);
    }
}
