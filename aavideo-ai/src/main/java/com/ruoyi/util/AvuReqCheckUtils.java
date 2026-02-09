package com.ruoyi.util;

import com.ruoyi.ai.data.en.TaskStateEnum;
import com.ruoyi.ai.domain.AvuTaskEntity;

import java.math.BigDecimal;

/**
 * @author lizyang 请求校验参数
 * @date 2025-08-09
 */
public class AvuReqCheckUtils {


    /**
     * 检查任务是否已经扣减过积分
     *
     * @param task 任务实体
     * @return 如果已扣减过积分返回true，否则返回false
     */
    public static boolean hasPointsDeducted(AvuTaskEntity task) {
        return task != null && task.getPointsDeducted() != null
                && task.getPointsDeducted().compareTo(BigDecimal.ZERO) > 0;
    }

    /**
     * 检查任务状态是否为需要扣减积分的状态
     *
     * @param state 任务状态
     * @return 如果状态为CREATED或SUCCESS返回true，否则返回false
     */
    public static boolean shouldDeductPoints(String state) {
        return TaskStateEnum.CREATED.getCode().equals(state) || TaskStateEnum.SUCCESS.getCode().equals(state);
    }
}
