package com.ruoyi.ai.service.impl;

import java.util.List;

import com.ruoyi.ai.domain.AvuUserPointVo;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.ai.mapper.AvuCustomerMapper;
import com.ruoyi.ai.domain.AvuCustomer;
import com.ruoyi.ai.service.IAvuCustomerService;

/**
 * 客户用户Service业务层处理
 *
 * @author ruoyi
 * @date 2025-07-31
 */
@Service
public class AvuCustomerServiceImpl implements IAvuCustomerService
{
    @Autowired
    private AvuCustomerMapper avuCustomerMapper;

    /**
     * 查询客户用户
     *
     * @param id 客户用户主键
     * @return 客户用户
     */
    @Override
    public AvuCustomer selectAvuCustomerById(Long id)
    {
        return avuCustomerMapper.selectAvuCustomerById(id);
    }

    /**
     * 查询客户用户列表
     *
     * @param avuCustomer 客户用户
     * @return 客户用户
     */
    @Override
    public List<AvuCustomer> selectAvuCustomerList(AvuCustomer avuCustomer)
    {
        return avuCustomerMapper.selectAvuCustomerList(avuCustomer);
    }

    /**
     * 新增客户用户
     *
     * @param avuCustomer 客户用户
     * @return 结果
     */
    @Override
    public int insertAvuCustomer(AvuCustomer avuCustomer)
    {
        avuCustomer.setCreateTime(DateUtils.getNowDate());
        return avuCustomerMapper.insertAvuCustomer(avuCustomer);
    }

    /**
     * 修改客户用户
     *
     * @param avuCustomer 客户用户
     * @return 结果
     */
    @Override
    public int updateAvuCustomer(AvuCustomer avuCustomer)
    {
        avuCustomer.setUpdateTime(DateUtils.getNowDate());
        return avuCustomerMapper.updateAvuCustomer(avuCustomer);
    }

    /**
     * 批量删除客户用户
     *
     * @param ids 需要删除的客户用户主键
     * @return 结果
     */
    @Override
    public int deleteAvuCustomerByIds(Long[] ids)
    {
        return avuCustomerMapper.deleteAvuCustomerByIds(ids);
    }

    /**
     * 删除客户用户信息
     *
     * @param id 客户用户主键
     * @return 结果
     */
    @Override
    public int deleteAvuCustomerById(Long id)
    {
        return avuCustomerMapper.deleteAvuCustomerById(id);
    }

    @Override
    public AvuUserPointVo selectAvuUserPanelGroupInfoById(Long id) {


        return avuCustomerMapper.selectAvuUserPanelGroupInfoById(id);
    }


}
