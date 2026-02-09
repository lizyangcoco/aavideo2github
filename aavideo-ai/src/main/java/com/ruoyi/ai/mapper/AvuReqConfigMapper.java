package com.ruoyi.ai.mapper;

import com.ruoyi.ai.domain.AvuReqConfigEntity;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author lizyang
 * @date 2025-08-04
 */
@Mapper
public interface AvuReqConfigMapper {

    /**
     * 查询三方请求接口配置
     *
     * @param id 三方请求接口配置主键
     * @return 三方请求接口配置
     */
    public AvuReqConfigEntity selectAvuReqConfigById(Long id);

    /**
     * 根据路由查询有效的三方请求接口配置
     *
     * @param route 系统用户请求路由
     * @return 三方请求接口配置
     */
    public AvuReqConfigEntity selectAvuReqConfigByRoute(String route);

    /**
     * 查询三方请求接口配置列表
     *
     * @param avuReqConfig 三方请求接口配置
     * @return 三方请求接口配置集合
     */
    public List<AvuReqConfigEntity> selectAvuReqConfigList(AvuReqConfigEntity avuReqConfig);

    /**
     * 新增三方请求接口配置
     *
     * @param avuReqConfig 三方请求接口配置
     * @return 结果
     */
    public int insertAvuReqConfig(AvuReqConfigEntity avuReqConfig);

    /**
     * 修改三方请求接口配置
     *
     * @param avuReqConfig 三方请求接口配置
     * @return 结果
     */
    public int updateAvuReqConfig(AvuReqConfigEntity avuReqConfig);

    /**
     * 删除三方请求接口配置
     *
     * @param id 三方请求接口配置主键
     * @return 结果
     */
    public int deleteAvuReqConfigById(Long id);

    /**
     * 批量删除三方请求接口配置
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAvuReqConfigByIds(Long[] ids);
}
