package com.ruoyi.ai.service.impl;

import com.ruoyi.ai.data.dto.EntText2AudioDTO;
import com.ruoyi.ai.data.dto.EntTiming2AudioDTO;
import com.ruoyi.ai.data.vo.EntText2AudioVO;
import com.ruoyi.ai.data.vo.EntTiming2AudioVO;
import com.ruoyi.ai.domain.AvuTaskEntity;
import com.ruoyi.ai.service.AudApiService;
import com.ruoyi.ai.service.AvuTaskService;
import com.ruoyi.util.AvuReqCheckUtils;
import com.ruoyi.util.LockStrUtils;
import com.ruoyi.util.RequestUtil;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.AvuUserUtils;
import com.ruoyi.system.service.impl.AvuUserPointServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.concurrent.TimeUnit;

/**
 * @author lizyang
 * @date 2025-08-15
 */
@Slf4j
@Service
public class AudApiServiceImpl implements AudApiService {
    @Resource
    private RequestUtil requestUtil;
    @Autowired
    private AvuTaskService taskService;
    @Value("${avu.callback.Url:https://www.futurelabsai.dev/prod-api/ent/v2/tasks/callback}")
    private String avuCallbackUrl;

    @Resource
    private AvuUserPointServiceImpl avuUserPointService;
    @Resource
    private RedissonClient redissonClient;
    @Resource
    private AvuApiServiceImpl avuApiService;

    @Override
    public EntText2AudioVO processText2Audio(EntText2AudioDTO text2AudioDTO) {
        // 创建调用任务
        AvuTaskEntity task = taskService.createTask(
                text2AudioDTO.getCallback_url(),
                AvuUserUtils.getUserId(),
                text2AudioDTO.getAvuReqConfig(),
                text2AudioDTO);

        try {
            // 调用第三方接口
            text2AudioDTO.setCallback_url(avuCallbackUrl);
            EntText2AudioVO entText2AudioVO = requestUtil.text2Audio(text2AudioDTO);

            log.info("第三方文生音频接口调用成功，任务ID: {}, 状态: {}", entText2AudioVO.getTask_id(), entText2AudioVO.getState());

            // 根据返回状态更新任务信息
            avuApiService.updateTaskBasedOnStatus(task, entText2AudioVO.getState(), entText2AudioVO.getTask_id());

            // 根据状态判断是否需要扣减积分
            if (AvuReqCheckUtils.shouldDeductPoints(entText2AudioVO.getState())) {
                // 避免并发重复扣减积分
                RLock lock = redissonClient.getLock(LockStrUtils.PROCESS_IMAGE_TO_VIDEO_LOCK + AvuUserUtils.getUserId());

                try {
                    if (!lock.tryLock(1, 3, TimeUnit.SECONDS)) {
                        //throw new ServiceException("操作过于频繁，请稍后重试");
                        throw new ServiceException("Operation too frequent, please try again later");
                    }
                    // 扣减配置。更新任务的积分扣减状态
                    BigDecimal points = avuApiService.getPoints(entText2AudioVO.getCredits(), text2AudioDTO.getAvuReqConfig().getPoints(), task);
                    task.setPointsDeducted(points);

                    taskService.updateTask(task);
                    log.info("积分扣除成功，扣除金额：{}", points);

                } finally {
                    if (lock.isHeldByCurrentThread()) {
                        lock.unlock();
                    }
                }
            }

            return entText2AudioVO;
        } catch (ServiceException e) {
            log.error("文生音频生成业务异常: {}", e.getMessage());
            if (!e.getMessage().startsWith("Point deduction failed")) {
                taskService.failTask(task, e.getMessage());
            }
            throw e;
        } catch (Exception e) {
            log.error("文生音频生成异常", e);
            taskService.failTask(task, e.getMessage());
            //throw new ServiceException("文生音频生成服务暂不可用");
            throw new ServiceException("Text-to-audio generation service is temporarily unavailable");
        }
    }

    @Override
    public EntTiming2AudioVO processTiming2Audio(EntTiming2AudioDTO timing2AudioDTO) {
        // 创建调用任务
        AvuTaskEntity task = taskService.createTask(
                timing2AudioDTO.getCallback_url(),
                AvuUserUtils.getUserId(),
                timing2AudioDTO.getAvuReqConfig(),
                timing2AudioDTO);

        try {
            // 调用第三方接口
            timing2AudioDTO.setCallback_url(avuCallbackUrl);
            EntTiming2AudioVO entTiming2AudioVO = requestUtil.timing2Audio(timing2AudioDTO);

            log.info("第三方可控文生音效接口调用成功，任务ID: {}, 状态: {}", entTiming2AudioVO.getTask_id(), entTiming2AudioVO.getState());

            // 根据返回状态更新任务信息
            avuApiService.updateTaskBasedOnStatus(task, entTiming2AudioVO.getState(), entTiming2AudioVO.getTask_id());

            // 根据状态判断是否需要扣减积分
            if (AvuReqCheckUtils.shouldDeductPoints(entTiming2AudioVO.getState())) {
                // 避免并发重复扣减积分
                RLock lock = redissonClient.getLock(LockStrUtils.PROCESS_IMAGE_TO_VIDEO_LOCK + AvuUserUtils.getUserId());

                try {
                    if (!lock.tryLock(1, 3, TimeUnit.SECONDS)) {
                        //throw new ServiceException("操作过于频繁，请稍后重试");
                        throw new ServiceException("Operation too frequent, please try again later");
                    }
                    // 扣减配置。更新任务的积分扣减状态
                    BigDecimal points = avuApiService.getPoints(entTiming2AudioVO.getCredits(), timing2AudioDTO.getAvuReqConfig().getPoints(), task);
                    task.setPointsDeducted(points);

                    taskService.updateTask(task);
                    log.info("积分扣除成功，扣除金额：{}", points);


                } finally {
                    if (lock.isHeldByCurrentThread()) {
                        lock.unlock();
                    }
                }
            }

            return entTiming2AudioVO;
        } catch (ServiceException e) {
            log.error("可控文生音效生成业务异常: {}", e.getMessage());
            if (!e.getMessage().startsWith("Point deduction failed")) {
                taskService.failTask(task, e.getMessage());
            }
            throw e;
        } catch (Exception e) {
            log.error("可控文生音效生成异常", e);
            taskService.failTask(task, e.getMessage());
            //throw new ServiceException("可控文生音效生成服务暂不可用");
            throw new ServiceException("Controllable text-to-sound effect generation service is temporarily unavailable");
        }
    }


}
