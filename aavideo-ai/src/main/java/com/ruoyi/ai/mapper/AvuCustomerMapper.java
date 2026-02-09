package com.ruoyi.ai.mapper;

import java.util.List;
import com.ruoyi.ai.domain.AvuCustomer;
import com.ruoyi.ai.domain.AvuUserPointVo;

/**
 * 客户用户Mapper接口
 *
 * @author ruoyi
 * @date 2025-07-31
 */
public interface AvuCustomerMapper
{
    /**
     * 查询客户用户
     *
     * @param id 客户用户主键
     * @return 客户用户
     */
    public AvuCustomer selectAvuCustomerById(Long id);

    /**
     * 查询客户用户列表
     *
     * @param avuCustomer 客户用户
     * @return 客户用户集合
     */
    public List<AvuCustomer> selectAvuCustomerList(AvuCustomer avuCustomer);

    /**
     * 新增客户用户
     *
     * @param avuCustomer 客户用户
     * @return 结果
     */
    public int insertAvuCustomer(AvuCustomer avuCustomer);

    /**
     * 修改客户用户
     *
     * @param avuCustomer 客户用户
     * @return 结果
     */
    public int updateAvuCustomer(AvuCustomer avuCustomer);

    /**
     * 删除客户用户
     *
     * @param id 客户用户主键
     * @return 结果
     */
    public int deleteAvuCustomerById(Long id);

    /**
     * 批量删除客户用户
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAvuCustomerByIds(Long[] ids);

    AvuUserPointVo selectAvuUserPanelGroupInfoById(Long id);
}
