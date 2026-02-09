package com.ruoyi.ai.service.impl;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.ai.data.dto.*;
import com.ruoyi.ai.data.vo.*;
import com.ruoyi.ai.domain.AvuTaskEntity;
import com.ruoyi.ai.service.AvuApiService;
import com.ruoyi.ai.service.AvuTaskService;
import com.ruoyi.util.AvuReqCheckUtils;
import com.ruoyi.util.LockStrUtils;
import com.ruoyi.util.RequestUtil;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.AvuUserUtils;
import com.ruoyi.system.domain.dto.ConsumePoint;
import com.ruoyi.system.service.impl.AvuUserPointServiceImpl;
import lombok.extern.slf4j.Slf4j;
//import org.redisson.api.RLock;
//import org.redisson.api.RedissonClient;
import org.apache.commons.lang3.ObjectUtils;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/**
 * @author lizyang
 * @date 2025-07-31
 */
@Slf4j
@Service
public class AvuApiServiceImpl implements AvuApiService {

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

    @Override
    public EntImg2videoVO processImageToVideo(EntImg2videoDTO img2videoDTO) {
        // 创建调用任务
        AvuTaskEntity task = taskService.createTask(img2videoDTO.getCallback_url(),
                AvuUserUtils.getUserId(), img2videoDTO.getAvuReqConfig(), img2videoDTO);

        try {
            // 向三方发送请求
            img2videoDTO.setCallback_url(avuCallbackUrl);
            EntImg2videoVO result = requestUtil.img2video(img2videoDTO);
            log.info("任务信息：{}",result);
            // 更新本地任务状态
            updateTaskStatus(task, result.getState(), result.getTask_id());

            // 根据状态判断是否需要扣减积分
            if (AvuReqCheckUtils.shouldDeductPoints(result.getState())) {
                // 避免并发重复扣减积分
                RLock lock = redissonClient.getLock(LockStrUtils.PROCESS_IMAGE_TO_VIDEO_LOCK + AvuUserUtils.getUserId());

                try {
                    if (!lock.tryLock(1, 3, TimeUnit.SECONDS)) {
                        //throw new ServiceException("操作过于频繁，请稍后重试");
                        throw new ServiceException("Operation too frequent, please try again later");
                    }
                    // 扣减配置。更新任务的积分扣减状态
                    BigDecimal points = getPoints(result.getCredits(), img2videoDTO.getAvuReqConfig().getPoints(), task);
                    task.setPointsDeducted(points);

                    taskService.updateTask(task);
                    //log.info("积分扣除成功，扣除金额：{}", points);


                } finally {
                    if (lock.isHeldByCurrentThread()) {
                        lock.unlock();
                    }
                }
            }
            // 返回替换 taskId
            result.setTask_id(task.getAuTaskId());
            return result;
        } catch (ServiceException e) {
            if (!e.getMessage().startsWith("Point deduction failed")) {// 积分扣减失败
                taskService.failTask(task, e.getMessage());
            }
            // 抛出业务异常
            throw e;
        } catch (Exception e) {
            // 抛出调用异常
            handleException(task, e);
        }
        return null;
    }
    @Override
    public EntImg2videoQ3VO processImageToVideoQ3(EntImg2videoQ3DTO img2videoQ3DTO) {
        // 创建调用任务
        AvuTaskEntity task = taskService.createTask(img2videoQ3DTO.getCallback_url(),
                AvuUserUtils.getUserId(), img2videoQ3DTO.getAvuReqConfig(), img2videoQ3DTO);

        try {
            // 向三方发送请求
            img2videoQ3DTO.setCallback_url(avuCallbackUrl);
            EntImg2videoQ3VO result = requestUtil.img2videoQ3(img2videoQ3DTO);
            log.info("任务信息：{}", result);
            // 更新本地任务状态
            updateTaskStatus(task, result.getState(), result.getTask_id());

            // 根据状态判断是否需要扣减积分
            if (AvuReqCheckUtils.shouldDeductPoints(result.getState())) {
                // 避免并发重复扣减积分
                RLock lock = redissonClient.getLock(LockStrUtils.PROCESS_IMAGE_TO_VIDEO_LOCK + AvuUserUtils.getUserId());

                try {
                    if (!lock.tryLock(1, 3, TimeUnit.SECONDS)) {
                        //throw new ServiceException("操作过于频繁，请稍后重试");
                        throw new ServiceException("Operation too frequent, please try again later");
                    }
                    // 扣减配置。更新任务的积分扣减状态
                    BigDecimal points = getPoints(result.getCredits(), img2videoQ3DTO.getAvuReqConfig().getPoints(), task);
                    task.setPointsDeducted(points);

                    taskService.updateTask(task);
                    //log.info("积分扣除成功，扣除金额：{}", points);


                } finally {
                    if (lock.isHeldByCurrentThread()) {
                        lock.unlock();
                    }
                }
            }
            // 返回替换 taskId
            result.setTask_id(task.getAuTaskId());
            return result;
        } catch (ServiceException e) {
            if (!e.getMessage().startsWith("Point deduction failed")) {
                // 积分扣减失败
                taskService.failTask(task, e.getMessage());
            }
            // 抛出业务异常
            throw e;
        } catch (Exception e) {
            // 抛出调用异常
            handleException(task, e);
        }
        return null;
    }

        public BigDecimal getPoints(String avPoints,BigDecimal points, AvuTaskEntity task) throws Exception {
        // 执行积分扣减操作
        BigDecimal p1 = ObjectUtils.isEmpty(avPoints) ? points : new BigDecimal(avPoints);
        ConsumePoint consumePoint = new ConsumePoint();
        consumePoint.setCustomerId(AvuUserUtils.getUserId());
        consumePoint.setAvuPoint(p1);
        // 减积分
        consumePoint.setConsumeType(2L);
        //consumePoint.setConsumeDesc("视频生成扣费");
        consumePoint.setConsumeDesc("Video generation fee deduction");
        consumePoint.setConsumeTime(new Date());
        consumePoint.setConsumeStatus(0L);
        consumePoint.setAvuPointBefore(p1);
        //consumePoint.setConsumeReason("视频生成扣费");
        consumePoint.setConsumeReason("Video generation fee deduction");
        consumePoint.setRequestId(task.getTaskId());
        consumePoint.setSvuPoint(p1);
        consumePoint.setAvuTaskId(task.getTaskId());
        consumePoint.setSviTaskId(task.getTaskId());
        // 扣件积分
        avuUserPointService.consumePointServer(consumePoint);

        // 更新任务的积分扣减状态
        task.setPointsDeducted(p1);
        return p1;
    }


    @Override
    public EntRef2videoVO getReference2Video(EntRef2videoDTO ref2videoDTO) {
        // 创建调用任务
        AvuTaskEntity task = taskService.createTask(ref2videoDTO.getCallback_url(),
                AvuUserUtils.getUserId(), ref2videoDTO.getAvuReqConfig(), ref2videoDTO);

        try {
            // 调用第三方接口
            ref2videoDTO.setCallback_url(avuCallbackUrl);
            EntRef2videoVO entRef2videoVO = requestUtil.ref2video(ref2videoDTO);


            // 根据返回状态更新任务信息
            updateTaskBasedOnStatus(task, entRef2videoVO.getState(), entRef2videoVO.getTask_id());

            // 根据状态判断是否需要扣减积分
            if (AvuReqCheckUtils.shouldDeductPoints(entRef2videoVO.getState())) {
                // 避免并发重复扣减积分
                RLock lock = redissonClient.getLock(LockStrUtils.REFERENCE_TO_VIDEO_LOCK + AvuUserUtils.getUserId());

                try {
                    if (!lock.tryLock(1, 3, TimeUnit.SECONDS)) {
                        //throw new ServiceException("操作过于频繁，请稍后重试");
                        throw new ServiceException("Operation too frequent, please try again later");
                    }
                    // 扣减配置。更新任务的积分扣减状态
                    BigDecimal points = getPoints(entRef2videoVO.getCredits(), ref2videoDTO.getAvuReqConfig().getPoints(), task);
                    task.setPointsDeducted(points);

                    taskService.updateTask(task);

                } finally {
                    if (lock.isHeldByCurrentThread()) {
                        lock.unlock();
                    }
                }
            }
            entRef2videoVO.setTask_id(task.getTaskId());
            return entRef2videoVO;
        } catch (ServiceException e) {
            if (!e.getMessage().startsWith("Point deduction failed")) {
                taskService.failTask(task, e.getMessage());
            }
            // 抛出业务异常
            throw e;
        } catch (Exception e) {
            // 抛出调用异常
            handleException(task, e);
        }
        return null;
    }

    @Override
    public EntStartEnd2VideoVO processStartEnd2Video(EntStartEnd2VideoDTO startEnd2VideoDTO) {
        // 创建调用任务
        AvuTaskEntity task = taskService.createTask(startEnd2VideoDTO.getCallback_url(),
                AvuUserUtils.getUserId(), startEnd2VideoDTO.getAvuReqConfig(), startEnd2VideoDTO);

        try {
            // 调用第三方接口
            startEnd2VideoDTO.setCallback_url(avuCallbackUrl);
            EntStartEnd2VideoVO entStartEnd2VideoVO = requestUtil.startEnd2Video(startEnd2VideoDTO);


            // 根据返回状态更新任务信息
            updateTaskBasedOnStatus(task, entStartEnd2VideoVO.getState(), entStartEnd2VideoVO.getTask_id());

            // 根据状态判断是否需要扣减积分
            if (AvuReqCheckUtils.shouldDeductPoints(entStartEnd2VideoVO.getState())) {
                // 避免并发重复扣减积分
                RLock lock = redissonClient.getLock(LockStrUtils.START_END_TO_VIDEO_LOCK + AvuUserUtils.getUserId());

                try {
                    if (!lock.tryLock(1, 3, TimeUnit.SECONDS)) {
                        //throw new ServiceException("操作过于频繁，请稍后重试");
                        throw new ServiceException("Operation too frequent, please try again later");
                    }
                    // 扣减配置。更新任务的积分扣减状态
                    BigDecimal points = getPoints(entStartEnd2VideoVO.getCredits(), startEnd2VideoDTO.getAvuReqConfig().getPoints(), task);
                    task.setPointsDeducted(points);

                    taskService.updateTask(task);

                } finally {
                    if (lock.isHeldByCurrentThread()) {
                        lock.unlock();
                    }
                }
            }
            entStartEnd2VideoVO.setTask_id(task.getTaskId());
            return entStartEnd2VideoVO;
        } catch (ServiceException e) {
            if (!e.getMessage().startsWith("Point deduction failed")) {
                taskService.failTask(task, e.getMessage());
            }
            // 抛出业务异常
            throw e;
        } catch (Exception e) {
            // 抛出调用异常
            handleException(task, e);
        }
        return null;
    }

    @Override
    public EntText2VideoVO processText2Video(EntText2VideoDTO text2VideoDTO) {
        // 创建调用任务
        AvuTaskEntity task = taskService.createTask(text2VideoDTO.getCallback_url(),
                AvuUserUtils.getUserId(), text2VideoDTO.getAvuReqConfig(), text2VideoDTO);

        try {
            // 调用第三方接口
            text2VideoDTO.setCallback_url(avuCallbackUrl);
            EntText2VideoVO resultVO = requestUtil.text2Video(text2VideoDTO);


            // 根据返回状态更新任务信息
            updateTaskBasedOnStatus(task, resultVO.getState(), resultVO.getTask_id());

            // 根据状态判断是否需要扣减积分
            if (AvuReqCheckUtils.shouldDeductPoints(resultVO.getState())) {
                // 避免并发重复扣减积分
                RLock lock = redissonClient.getLock(LockStrUtils.PROCESS_TEXT_TO_VIDEO_LOCK + AvuUserUtils.getUserId());

                try {
                    if (!lock.tryLock(1, 3, TimeUnit.SECONDS)) {
                        //throw new ServiceException("操作过于频繁，请稍后重试");
                        throw new ServiceException("Operation too frequent, please try again later");
                    }
                    // 扣减配置。更新任务的积分扣减状态
                    BigDecimal points = getPoints(resultVO.getCredits(), text2VideoDTO.getAvuReqConfig().getPoints(), task);
                    task.setPointsDeducted(points);

                    taskService.updateTask(task);

                } finally {
                    if (lock.isHeldByCurrentThread()) {
                        lock.unlock();
                    }
                }
            }

            resultVO.setTask_id(task.getTaskId());
            return resultVO;
        } catch (ServiceException e) {
            if (!e.getMessage().startsWith("Point deduction failed")) {
                taskService.failTask(task, e.getMessage());
            }
            // 抛出业务异常
            throw e;
        } catch (Exception e) {
            // 抛出调用异常
            handleException(task, e);
        }
        return null;
    }


    @Override
    public EntText2VideoQ3VO processText2VideoQ3(EntText2VideoQ3DTO text2VideoQ3DTO) {
        // 创建调用任务
        AvuTaskEntity task = taskService.createTask(text2VideoQ3DTO.getCallback_url(),
                AvuUserUtils.getUserId(), text2VideoQ3DTO.getAvuReqConfig(), text2VideoQ3DTO);

        try {
            // 调用第三方接口
            text2VideoQ3DTO.setCallback_url(avuCallbackUrl);
            EntText2VideoQ3VO resultVO = requestUtil.text2VideoQ3(text2VideoQ3DTO);


            // 根据返回状态更新任务信息
            updateTaskBasedOnStatus(task, resultVO.getState(), resultVO.getTask_id());

            // 根据状态判断是否需要扣减积分
            if (AvuReqCheckUtils.shouldDeductPoints(resultVO.getState())) {
                // 避免并发重复扣减积分
                RLock lock = redissonClient.getLock(LockStrUtils.PROCESS_TEXT_TO_VIDEO_LOCK + AvuUserUtils.getUserId());

                try {
                    if (!lock.tryLock(1, 3, TimeUnit.SECONDS)) {
                        //throw new ServiceException("操作过于频繁，请稍后重试");
                        throw new ServiceException("Operation too frequent, please try again later");
                    }
                    // 扣减配置。更新任务的积分扣减状态
                    BigDecimal points = getPoints(resultVO.getCredits(), text2VideoQ3DTO.getAvuReqConfig().getPoints(), task);
                    task.setPointsDeducted(points);

                    taskService.updateTask(task);

                } finally {
                    if (lock.isHeldByCurrentThread()) {
                        lock.unlock();
                    }
                }
            }

            resultVO.setTask_id(task.getTaskId());
            return resultVO;
        } catch (ServiceException e) {
            if (!e.getMessage().startsWith("Point deduction failed")) {
                taskService.failTask(task, e.getMessage());
            }
            // 抛出业务异常
            throw e;
        } catch (Exception e) {
            // 抛出调用异常
            handleException(task, e);
        }
        return null;
    }


//    private void handleException(AvuTaskEntity task, Exception e) {
//        String message = "服务暂不可用";
//        String reason = "服务暂不可用";
//        Integer code = null;
//
//        if (e instanceof org.springframework.web.client.HttpClientErrorException.BadRequest) {
//            String responseBody = ((org.springframework.web.client.HttpClientErrorException.BadRequest) e).getResponseBodyAsString();
//            try {
//                JSONObject errorResponse = JSON.parseObject(responseBody);
//                message = errorResponse.getString("message");
//                reason = errorResponse.getString("reason");
//                code = errorResponse.getInteger("code");
//            } catch (Exception parseException) {
//                log.error("解析错误响应失败", parseException);
//            }
//        }
//
//        taskService.failTask(task, reason);
//        throw new ServiceException(reason, code);
//    }
    private void handleException(AvuTaskEntity task, Exception e) {
        String message = "Service unavailable";
        String reason = "Service unavailable";
        Integer code = null;

        if (e instanceof org.springframework.web.client.HttpClientErrorException.BadRequest) {
            String responseBody = ((org.springframework.web.client.HttpClientErrorException.BadRequest) e).getResponseBodyAsString();
            try {
                JSONObject errorResponse = JSON.parseObject(responseBody);
                message = errorResponse.getString("message");
                reason = errorResponse.getString("reason");
                code = errorResponse.getInteger("code");
            } catch (Exception parseException) {
                log.error("Failed to parse error response", parseException);
            }
        }

        taskService.failTask(task, reason);
        throw new ServiceException(reason, code);
    }


    @Override
    public EntTemplate2VideoVO processTemplate2Video(EntTemplate2VideoDTO template2VideoDTO) {
        // 创建调用任务
        AvuTaskEntity task = taskService.createTask(template2VideoDTO.getCallback_url(),
                AvuUserUtils.getUserId(), template2VideoDTO.getAvuReqConfig(), template2VideoDTO);

        try {
            // 调用第三方接口
            template2VideoDTO.setCallback_url(avuCallbackUrl);
            EntTemplate2VideoVO entTemplate2VideoVO = requestUtil.template2Video(template2VideoDTO);


            // 根据返回状态更新任务信息
            updateTaskBasedOnStatus(task, entTemplate2VideoVO.getState(), entTemplate2VideoVO.getTask_id());

            // 根据状态判断是否需要扣减积分
            if (AvuReqCheckUtils.shouldDeductPoints(entTemplate2VideoVO.getState())) {
                // 避免并发重复扣减积分
                RLock lock = redissonClient.getLock(LockStrUtils.TEMPLATE_TO_VIDEO_LOCK + AvuUserUtils.getUserId());

                try {
                    if (!lock.tryLock(1, 3, TimeUnit.SECONDS)) {
                        //throw new ServiceException("操作过于频繁，请稍后重试");
                        throw new ServiceException("Operation too frequent, please try again later");
                    }
                    // 扣减配置。更新任务的积分扣减状态
                    BigDecimal points = getPoints(entTemplate2VideoVO.getCredits(), template2VideoDTO.getAvuReqConfig().getPoints(), task);
                    task.setPointsDeducted(points);

                    taskService.updateTask(task);

                } finally {
                    if (lock.isHeldByCurrentThread()) {
                        lock.unlock();
                    }
                }
            }

            return entTemplate2VideoVO;
        } catch (ServiceException e) {
            if (!e.getMessage().startsWith("Point deduction failed")) {
                taskService.failTask(task, e.getMessage());
            }
            // 抛出业务异常
            throw e;
        } catch (Exception e) {
            // 抛出调用异常
            handleException(task, e);
        }
        return null;
    }

    @Override
    public EntTemplateStoryVO processTemplateStory(EntTemplateStoryDTO templateStoryDTO) {
        // 创建调用任务
        AvuTaskEntity task = taskService.createTask(templateStoryDTO.getCallback_url(),
                AvuUserUtils.getUserId(), templateStoryDTO.getAvuReqConfig(), templateStoryDTO);

        try {
            // 调用第三方接口
            templateStoryDTO.setCallback_url(avuCallbackUrl);
            EntTemplateStoryVO entTemplateStoryVO = requestUtil.templateStory(templateStoryDTO);

            // 根据返回状态更新任务信息
            updateTaskBasedOnStatus(task, entTemplateStoryVO.getState(), entTemplateStoryVO.getTask_id());

            // 根据状态判断是否需要扣减积分
            if (AvuReqCheckUtils.shouldDeductPoints(entTemplateStoryVO.getState())) {
                // 避免并发重复扣减积分
                RLock lock = redissonClient.getLock(LockStrUtils.TEMPLATE_STORY_LOCK + AvuUserUtils.getUserId());

                try {
                    if (!lock.tryLock(1, 3, TimeUnit.SECONDS)) {
                        //throw new ServiceException("操作过于频繁，请稍后重试");
                        throw new ServiceException("Operation too frequent, please try again later");
                    }
                    // 扣减配置。更新任务的积分扣减状态
                    BigDecimal points = getPoints(entTemplateStoryVO.getCredits(), templateStoryDTO.getAvuReqConfig().getPoints(), task);
                    task.setPointsDeducted(points);

                    taskService.updateTask(task);

                } finally {
                    if (lock.isHeldByCurrentThread()) {
                        lock.unlock();
                    }
                }
            }

            return entTemplateStoryVO;
        } catch (ServiceException e) {
            if (!e.getMessage().startsWith("Point deduction failed")) {
                taskService.failTask(task, e.getMessage());
            }
            // 抛出业务异常
            throw e;
        } catch (Exception e) {
            // 抛出调用异常
            handleException(task, e);
        }
        return null;
    }

    @Override
    public UpscaleNewVO processUpscaleNew(UpscaleNewDTO upscaleNewDTO) {
        // 创建调用任务
        AvuTaskEntity task = taskService.createTask(upscaleNewDTO.getCallback_url(),
                AvuUserUtils.getUserId(), upscaleNewDTO.getAvuReqConfig(), upscaleNewDTO);

        try {
            // 调用第三方接口
            upscaleNewDTO.setCallback_url(avuCallbackUrl);
            UpscaleNewVO reqResponse = requestUtil.upscaleNew(upscaleNewDTO);

            // 根据返回状态更新任务信息
            updateTaskBasedOnStatus(task, reqResponse.getState(), reqResponse.getTask_id());

            // 根据状态判断是否需要扣减积分
            if (AvuReqCheckUtils.shouldDeductPoints(reqResponse.getState())) {
                // 避免并发重复扣减积分
                RLock lock = redissonClient.getLock(LockStrUtils.PROCESS_IMAGE_TO_VIDEO_LOCK + AvuUserUtils.getUserId());

                try {
                    if (!lock.tryLock(1, 3, TimeUnit.SECONDS)) {
                        //throw new ServiceException("操作过于频繁，请稍后重试");
                        throw new ServiceException("Operation too frequent, please try again later");
                    }
                    // 扣减配置。更新任务的积分扣减状态
                    BigDecimal points = getPoints(reqResponse.getCredits(), upscaleNewDTO.getAvuReqConfig().getPoints(), task);
                    task.setPointsDeducted(points);
                    reqResponse.setCredits(String.valueOf(points));

                    taskService.updateTask(task);
                } finally {
                    if (lock.isHeldByCurrentThread()) {
                        lock.unlock();
                    }
                }
            }

            return reqResponse;
        } catch (ServiceException e) {
            if (!e.getMessage().startsWith("Point deduction failed")) {
                taskService.failTask(task, e.getMessage());
            }
            // 抛出业务异常
            throw e;
        } catch (Exception e) {
            // 抛出调用异常
            handleException(task, e);
        }
        return null;
    }

    @Override
    public EntLipSyncVO processLipSync(EntLipSyncDTO lipSyncDTO) {
        // 创建调用任务
        AvuTaskEntity task = taskService.createTask(lipSyncDTO.getCallback_url(),
                AvuUserUtils.getUserId(), lipSyncDTO.getAvuReqConfig(), lipSyncDTO);

        try {
            // 调用第三方接口
            lipSyncDTO.setCallback_url(avuCallbackUrl);
            EntLipSyncVO entLipSyncVO = requestUtil.lipSync(lipSyncDTO);

            // 根据返回状态更新任务信息
            updateTaskBasedOnStatus(task, entLipSyncVO.getState(), entLipSyncVO.getTask_id());

            // 根据状态判断是否需要扣减积分
            if (AvuReqCheckUtils.shouldDeductPoints(entLipSyncVO.getState())) {
                // 避免并发重复扣减积分
                RLock lock = redissonClient.getLock(LockStrUtils.PROCESS_IMAGE_TO_VIDEO_LOCK + AvuUserUtils.getUserId());

                try {
                    if (!lock.tryLock(1, 3, TimeUnit.SECONDS)) {
                        //throw new ServiceException("操作过于频繁，请稍后重试");
                        throw new ServiceException("Operation too frequent, please try again later");
                    }

                    // 扣减配置。更新任务的积分扣减状态
                    BigDecimal points = getPoints(String.valueOf(lipSyncDTO.getAvuReqConfig().getAvPoints()), lipSyncDTO.getAvuReqConfig().getPoints(), task);
                    task.setPointsDeducted(points);
                    entLipSyncVO.setCredits(String.valueOf(points));

                    taskService.updateTask(task);

                } finally {
                    if (lock.isHeldByCurrentThread()) {
                        lock.unlock();
                    }
                }
            }

            return entLipSyncVO;
        } catch (ServiceException e) {
            if (!e.getMessage().startsWith("Point deduction failed")) {
                taskService.failTask(task, e.getMessage());
            }
            // 抛出业务异常
            throw e;
        } catch (Exception e) {
            // 抛出调用异常
            handleException(task, e);
        }
        return null;
    }


    //==========================================================


    /**
     * 根据返回状态更新任务信息
     *
     * @param task      任务实体
     * @param avuTaskId 返回结果
     */
    @Transactional(propagation = Propagation.REQUIRED)
    public void updateTaskStatus(AvuTaskEntity task, String state, String avuTaskId) {
        updateTaskBasedOnStatus(task, state, avuTaskId);
    }

    @Transactional(propagation = Propagation.REQUIRED)
    public void updateTaskBasedOnStatus(AvuTaskEntity task, String state, String avuTaskId) {
        task.setAuTaskId(avuTaskId);
        task.setUpdateTime(new Date());
        //created 创建成功, queueing 任务排队中, processing 任务处理中, success 任务成功, failed 任务失败
        switch (state) {
            case "created":
                // 任务创建成功
                task.setState(state);
                break;
            case "queueing":
                // fixme 任务排队中，不进行更新，直接返回
            case "processing":
            case "success":
                task.setState(state);
                break;
            case "failed":
                task.setState(state);
                //task.setErrorMsg("调用任务失败");
                task.setErrorMsg("Task call failed");
                break;
            default:// 未知状态
                log.warn("未知的任务状态: {}", state);
                task.setState(state);
                //task.setErrorMsg("未知的任务状态: " + state);
                task.setErrorMsg("Unknown task status: " + state);
                break;
        }
        taskService.updateTask(task);
        log.info("任务状态已更新，本地任务ID: {}, 第三方任务ID: {}, 状态码: {}", task.getTaskId(), task.getAuTaskId(), task.getState());
    }


}
