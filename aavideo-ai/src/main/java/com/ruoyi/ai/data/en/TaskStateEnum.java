package com.ruoyi.ai.data.en;

import lombok.Getter;

/**
 * @author lizyang
 * @date 2025-08-05
 */
@Getter
public enum TaskStateEnum {

    /**
     * 创建成功
     */
    CREATED("created", "created"),

    /**
     * 任务排队中
     */
    QUEUEING("queueing", "queueing"),

    /**
     * 任务处理中
     */
    PROCESSING("processing", "processing"),

    /**
     * 任务成功
     */
    SUCCESS("success", "success"),

    /**
     * 任务失败
     */
    FAILED("failed", "failed");

    /**
     * 状态码
     */
    private final String code;

    /**
     * 描述
     */
    private final String description;

    TaskStateEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 根据状态码获取枚举
     *
     * @param code 状态码
     * @return 对应的枚举值，如果找不到则返回null
     */
    public static TaskStateEnum fromCode(String code) {
        for (TaskStateEnum state : TaskStateEnum.values()) {
            if (state.getCode().equals(code)) {
                return state;
            }
        }
        return null;
    }
}
