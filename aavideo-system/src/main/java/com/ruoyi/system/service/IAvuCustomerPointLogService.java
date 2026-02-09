package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.AvuCustomerPointLog;

/**
 * 客户积分日志Service接口
 * 
 * @author ruoyi
 * @date 2025-08-03
 */
public interface IAvuCustomerPointLogService 
{
    /**
     * 查询客户积分日志
     * 
     * @param id 客户积分日志主键
     * @return 客户积分日志
     */
    public AvuCustomerPointLog selectAvuCustomerPointLogById(Long id);

    /**
     * 查询客户积分日志列表
     * 
     * @param avuCustomerPointLog 客户积分日志
     * @return 客户积分日志集合
     */
    public List<AvuCustomerPointLog> selectAvuCustomerPointLogList(AvuCustomerPointLog avuCustomerPointLog);

    /**
     * 新增客户积分日志
     * 
     * @param avuCustomerPointLog 客户积分日志
     * @return 结果
     */
    public int insertAvuCustomerPointLog(AvuCustomerPointLog avuCustomerPointLog);

    /**
     * 修改客户积分日志
     * 
     * @param avuCustomerPointLog 客户积分日志
     * @return 结果
     */
    public int updateAvuCustomerPointLog(AvuCustomerPointLog avuCustomerPointLog);

    /**
     * 批量删除客户积分日志
     * 
     * @param ids 需要删除的客户积分日志主键集合
     * @return 结果
     */
    public int deleteAvuCustomerPointLogByIds(Long[] ids);

    /**
     * 删除客户积分日志信息
     * 
     * @param id 客户积分日志主键
     * @return 结果
     */
    public int deleteAvuCustomerPointLogById(Long id);
}
