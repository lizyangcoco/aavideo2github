package com.ruoyi.system.service.impl;

import java.math.BigDecimal;
import java.util.List;

import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.utils.AvuUtil;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.system.domain.AvuCustomerPointLog;
import com.ruoyi.system.domain.dto.ConsumePoint;
import com.ruoyi.system.mapper.AvuCustomerPointLogMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.AvuUserPointMapper;
import com.ruoyi.system.domain.AvuUserPoint;
import com.ruoyi.system.service.IAvuUserPointService;
import com.ruoyi.common.exception.ServiceException;

import static com.ruoyi.common.utils.SecurityUtils.getLoginUser;


/**
 * 用户积分账号Service业务层处理
 *
 * @author ruoyi
 * @date 2025-08-02
 */
@Service
public class AvuUserPointServiceImpl implements IAvuUserPointService
{
    @Autowired
    private AvuUserPointMapper avuUserPointMapper;
    @Autowired
    private AvuCustomerPointLogMapper avuCustomerPointLogMapper;
    @Autowired
    private static final int MAX_RETRY = 3;

    /**
     * 查询用户积分账号
     *
     * @param id 用户积分账号主键
     * @return 用户积分账号
     */
    @Override
    public AvuUserPoint selectAvuUserPointById(Long id)
    {
        return avuUserPointMapper.selectAvuUserPointById(id);
    }

    /**
     * 查询用户积分账号列表
     *
     * @param avuUserPoint 用户积分账号
     * @return 用户积分账号
     */
    @Override
    public List<AvuUserPoint> selectAvuUserPointList(AvuUserPoint avuUserPoint)
    {
        return avuUserPointMapper.selectAvuUserPointList(avuUserPoint);
    }

    /**
     * 新增用户积分账号
     *
     * @param avuUserPoint 用户积分账号
     * @return 结果
     */
    @Override
    public int insertAvuUserPoint(AvuUserPoint avuUserPoint)
    {
        avuUserPoint.setCreateTime(DateUtils.getNowDate());

        ConsumePoint consumePoint = new ConsumePoint();
        consumePoint.setCustomerId(avuUserPoint.getId());
        consumePoint.setSvuPoint(avuUserPoint.getPoint());
        consumePoint.setAvuPoint(avuUserPoint.getPoint());
        consumePoint.setConsumeReason("System user initial points");
        consumePoint.setRequestId(IdUtils.simpleUUID());
        consumePoint.setConsumeType(1L);
        consumePoint.setConsumeStatus(1L);
        consumePoint.setAvuPointAfter(avuUserPoint.getPoint());
        consumePoint.setAvuPointBefore(BigDecimal.valueOf(0L));
        createTransactionLog(consumePoint);
        return avuUserPointMapper.insertAvuUserPoint(avuUserPoint);
    }

    /**
     * 修改用户积分账号
     *
     * @param avuUserPoint 用户积分账号
     * @return 结果
     */
    @Override
    public int updateAvuUserPoint(AvuUserPoint avuUserPoint) throws InterruptedException {
        avuUserPoint.setUpdateTime(DateUtils.getNowDate());

        AvuUserPoint userPoints = avuUserPointMapper.selectAvuUserPointById(avuUserPoint.getId());

        if (userPoints == null) {
            return 0;
        }
        if (avuUserPoint.getPoint() != userPoints.getPoint()) {
            ConsumePoint consumePoint = new ConsumePoint();
            consumePoint.setCustomerId(avuUserPoint.getId());
            consumePoint.setSvuPoint(avuUserPoint.getPoint().subtract(userPoints.getPoint()));
            consumePoint.setAvuPoint(avuUserPoint.getPoint().subtract(userPoints.getPoint()));

            consumePoint.setConsumeReason("System users can modify points.");
            consumePoint.setRequestId(IdUtils.simpleUUID());
            if (consumePoint.getSvuPoint().compareTo(BigDecimal.valueOf(0L)) < 0){
                consumePoint.setConsumeType(2L);
            }
            else
                {
                 consumePoint.setConsumeType(1L);
                }
            consumePoint.setConsumeStatus(1L);
            consumePoint.setAvuPointAfter(avuUserPoint.getPoint());
            consumePoint.setAvuPointBefore(userPoints.getPoint());
            createTransactionLog(consumePoint);
        }
        return avuUserPointMapper.updateAvuUserPoint(avuUserPoint);
    }

    /**
     * 批量删除用户积分账号
     *
     * @param ids 需要删除的用户积分账号主键
     * @return 结果
     */
    @Override
    public int deleteAvuUserPointByIds(Long[] ids)
    {
        return avuUserPointMapper.deleteAvuUserPointByIds(ids);
    }

    /**
     * 删除用户积分账号信息
     *
     * @param id 用户积分账号主键
     * @return 结果
     */
    @Override
    public int deleteAvuUserPointById(Long id)
    {
        return avuUserPointMapper.deleteAvuUserPointById(id);
    }

    private BigDecimal calculateNewBalance(BigDecimal current, BigDecimal amount, Long txType) {
        if (txType == 1L) return current.add(amount) ;  // 加积分
        if (txType == 2L) return current.subtract(amount) ;  // 减积分

        throw new IllegalArgumentException("Invalid txType");
    }
    private void initUserPoints(Long userId) {
        AvuUserPoint newAccount = new AvuUserPoint();
        newAccount.setUserId(userId);
        newAccount.setCreateTime(DateUtils.getNowDate());
        newAccount.setUpdateTime(DateUtils.getNowDate());
        newAccount.setId(userId);
        newAccount.setDelFlag("0");
        String token = IdUtils.simpleUUID();
        newAccount.setToken(token);
        newAccount.setPoint(BigDecimal.valueOf(0L));
        avuUserPointMapper.insertAvuUserPoint(newAccount);
    }

    /**
     * 优化后的积分消耗方法
     * @param consumePoint 积分消耗参数
     * @return 操作结果
     * @throws InterruptedException 线程中断异常
     */
    @Override
    public synchronized int consumePointServer(ConsumePoint consumePoint) {
        // 1. 幂等性检查
        if (isRequestProcessed(consumePoint.getRequestId())) {
            return 0;
        }

        // 2. 创建交易记录
        createTransactionLog(consumePoint);

        // 3. 执行积分变更
        for (int retry = 0; retry < MAX_RETRY; retry++) {
            try {
                if (processPointTransaction(consumePoint)) {
                    return 0;
                }
            } catch (ServiceException e) {
                if (retry == MAX_RETRY - 1) {

                    throw e;
                }
                //Thread.sleep(50L * (1 << retry));
            }
        }
        //throw new ServiceException("积分消耗失败",60000);
        throw new ServiceException("Point deduction failed", 60000);
    }

    @Override
    public String resetToken(AvuUserPoint consumePoint) {
        LoginUser loginUser = getLoginUser();
        String token = AvuUtil.generateUserToken(loginUser.getUserId());
        consumePoint.setToken(token);
        int i = avuUserPointMapper.resetToken(token,loginUser.getUserId());
        if (i>0){
            return token;
        }
        return null;

    }



    private boolean isRequestProcessed(String requestId) {
        return avuCustomerPointLogMapper.selectAvuCustomerPointLogByRequestId(requestId) != null;
    }

    private void createTransactionLog(ConsumePoint consumePoint) {
        AvuCustomerPointLog log = new AvuCustomerPointLog();
        log.setAvuTaskId(consumePoint.getAvuTaskId());
        log.setSviTaskId(consumePoint.getSviTaskId());
        log.setAvuPoint(consumePoint.getSvuPoint());
        log.setSvuPoint(consumePoint.getSvuPoint());
        log.setCreateTime(DateUtils.getNowDate());
        log.setUpdateTime(DateUtils.getNowDate());
        log.setCustomerId(consumePoint.getCustomerId());
        log.setRequestId(consumePoint.getRequestId());
        log.setStatus(consumePoint.getConsumeStatus());
        log.setRemark(consumePoint.getConsumeReason());
        log.setAvuPointAfter(consumePoint.getAvuPointAfter());
        log.setAvuPointBefore(consumePoint.getAvuPointBefore());
        log.setType(consumePoint.getConsumeType());
        log.setReason(consumePoint.getConsumeReason());
        avuCustomerPointLogMapper.insertAvuCustomerPointLog(log);
    }

    private boolean processPointTransaction(ConsumePoint consumePoint) {
        AvuUserPoint userPoints = avuUserPointMapper.selectAvuUserPointById(consumePoint.getCustomerId());
        if (userPoints == null) {
            initUserPoints(consumePoint.getCustomerId());
            return false;
        }
        BigDecimal oldBalance = userPoints.getPoint();
        BigDecimal newBalance = calculateNewBalance(oldBalance, consumePoint.getAvuPoint(), consumePoint.getConsumeType());
        if (newBalance.compareTo(BigDecimal.valueOf(0L))< 0) {
            throw new ServiceException("积分不足",60001);
        }
        userPoints.setPoint(newBalance);
        int updated = avuUserPointMapper.updateAvuUserPoint(
                userPoints
        );

        if (updated > 0) {
            updateTransactionStatus(consumePoint.getRequestId(),oldBalance,newBalance);
            return true;
        }
        return false;
    }

    private void updateTransactionStatus(String requestId, BigDecimal oldBalance, BigDecimal newBalance) {
        AvuCustomerPointLog log = new AvuCustomerPointLog();
        log.setRequestId(requestId);
        log.setStatus(1L);
        log.setUpdateTime(DateUtils.getNowDate());
        log.setAvuPointBefore(oldBalance);
        log.setAvuPointAfter(newBalance);
        avuCustomerPointLogMapper.updateAvuCustomerPointLogByRequestId(log);
    }


}
