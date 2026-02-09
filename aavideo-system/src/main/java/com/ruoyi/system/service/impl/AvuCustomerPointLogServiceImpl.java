package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.AvuCustomerPointLogMapper;
import com.ruoyi.system.domain.AvuCustomerPointLog;
import com.ruoyi.system.service.IAvuCustomerPointLogService;

/**
 * 客户积分日志Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-08-03
 */
@Service
public class AvuCustomerPointLogServiceImpl implements IAvuCustomerPointLogService 
{
    @Autowired
    private AvuCustomerPointLogMapper avuCustomerPointLogMapper;

    /**
     * 查询客户积分日志
     * 
     * @param id 客户积分日志主键
     * @return 客户积分日志
     */
    @Override
    public AvuCustomerPointLog selectAvuCustomerPointLogById(Long id)
    {
        return avuCustomerPointLogMapper.selectAvuCustomerPointLogById(id);
    }

    /**
     * 查询客户积分日志列表
     * 
     * @param avuCustomerPointLog 客户积分日志
     * @return 客户积分日志
     */
    @Override
    public List<AvuCustomerPointLog> selectAvuCustomerPointLogList(AvuCustomerPointLog avuCustomerPointLog)
    {
        return avuCustomerPointLogMapper.selectAvuCustomerPointLogList(avuCustomerPointLog);
    }

    /**
     * 新增客户积分日志
     * 
     * @param avuCustomerPointLog 客户积分日志
     * @return 结果
     */
    @Override
    public int insertAvuCustomerPointLog(AvuCustomerPointLog avuCustomerPointLog)
    {
        avuCustomerPointLog.setCreateTime(DateUtils.getNowDate());
        return avuCustomerPointLogMapper.insertAvuCustomerPointLog(avuCustomerPointLog);
    }

    /**
     * 修改客户积分日志
     * 
     * @param avuCustomerPointLog 客户积分日志
     * @return 结果
     */
    @Override
    public int updateAvuCustomerPointLog(AvuCustomerPointLog avuCustomerPointLog)
    {
        return avuCustomerPointLogMapper.updateAvuCustomerPointLog(avuCustomerPointLog);
    }

    /**
     * 批量删除客户积分日志
     * 
     * @param ids 需要删除的客户积分日志主键
     * @return 结果
     */
    @Override
    public int deleteAvuCustomerPointLogByIds(Long[] ids)
    {
        return avuCustomerPointLogMapper.deleteAvuCustomerPointLogByIds(ids);
    }

    /**
     * 删除客户积分日志信息
     * 
     * @param id 客户积分日志主键
     * @return 结果
     */
    @Override
    public int deleteAvuCustomerPointLogById(Long id)
    {
        return avuCustomerPointLogMapper.deleteAvuCustomerPointLogById(id);
    }
}
