package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.AvuUserPoint;
import org.apache.ibatis.annotations.Param;

/**
 * 用户积分账号Mapper接口
 *
 * @author ruoyi
 * @date 2025-08-02
 */
public interface AvuUserPointMapper
{
    /**
     * 查询用户积分账号
     *
     * @param id 用户积分账号主键
     * @return 用户积分账号
     */
    public AvuUserPoint selectAvuUserPointById(Long id);

    /**
     * 查询用户积分账号列表
     *
     * @param avuUserPoint 用户积分账号
     * @return 用户积分账号集合
     */
    public List<AvuUserPoint> selectAvuUserPointList(AvuUserPoint avuUserPoint);

    /**
     * 新增用户积分账号
     *
     * @param avuUserPoint 用户积分账号
     * @return 结果
     */
    public int insertAvuUserPoint(AvuUserPoint avuUserPoint);

    /**
     * 修改用户积分账号
     *
     * @param avuUserPoint 用户积分账号
     * @return 结果
     */
    public int updateAvuUserPoint(AvuUserPoint avuUserPoint);

    /**
     * 删除用户积分账号
     *
     * @param id 用户积分账号主键
     * @return 结果
     */
    public int deleteAvuUserPointById(Long id);

    /**
     * 批量删除用户积分账号
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAvuUserPointByIds(Long[] ids);


    int updateAvuUserPointBalance(Long id, Long point);

    int resetToken(@Param("token") String token,@Param("userId")  Long userId);

}
