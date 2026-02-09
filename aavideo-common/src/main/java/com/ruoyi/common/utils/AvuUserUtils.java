package com.ruoyi.common.utils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
/**
 * @author lizyang 获取avu用户信息
 * @date 2025-08-04
 */
public class AvuUserUtils {

    private static final String USER_ID_ATTRIBUTE = "CURRENT_USER_ID";

    public static void setUserId(Long userId) {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes != null) {
            HttpServletRequest request = attributes.getRequest();
            request.setAttribute(USER_ID_ATTRIBUTE, userId);
        }
    }

    public static Long getUserId() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes != null) {
            HttpServletRequest request = attributes.getRequest();
            return (Long) request.getAttribute(USER_ID_ATTRIBUTE);
        }
        return null;
    }
}
