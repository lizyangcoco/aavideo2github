package com.ruoyi.framework.interceptor;

import java.lang.reflect.Method;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.utils.AvuUserUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.ServletUtils;
import com.ruoyi.common.utils.AvuUtil;

/**
 * 拦截器(防重复提交、拦截权限
 *
 * @author ruoyi
 */
@Component
@Slf4j
public abstract class RepeatSubmitInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        // 获取请求的URL
        String requestURL = request.getRequestURL().toString();
        // 获取查询参数（如果有的话）
        String queryString = request.getQueryString();

        // 获取Authorization头
        String authorizationHeader = request.getHeader("Authorization");
        String token = null;

        // 解析token
        if (authorizationHeader != null && authorizationHeader.startsWith("Token ")) {
            // 去掉 "Token " 前缀
            token = authorizationHeader.substring(6);
        }

        log.info("Request URL: {}", requestURL);
        log.info("Authorization Token: {}", token);
        if (ObjectUtils.isEmpty(token)) {
            throw new RuntimeException("无效的token格式");
        }
        // 解析token中的userId
        Long userId = AvuUtil.parseUserIdFromToken(token);
        if (ObjectUtils.isEmpty(userId)){
            throw new RuntimeException("无效的token格式");
        }
        // 解析出的userId设置上下文中
        AvuUserUtils.setUserId(userId);


        if (handler instanceof HandlerMethod) {
            HandlerMethod handlerMethod = (HandlerMethod) handler;
            Method method = handlerMethod.getMethod();
            RepeatSubmit annotation = method.getAnnotation(RepeatSubmit.class);
            if (annotation != null) {
                if (this.isRepeatSubmit(request, annotation)) {
                    AjaxResult ajaxResult = AjaxResult.error(annotation.message());
                    ServletUtils.renderString(response, JSON.toJSONString(ajaxResult));
                    return false;
                }
            }
            return true;
        } else {
            return true;
        }

    }
    /**
     * 验证是否重复提交由子类实现具体的防重复提交的规则
     *
     * @param request    请求信息
     * @param annotation 防重复注解参数
     * @return 结果
     * @throws Exception
     */
    public abstract boolean isRepeatSubmit(HttpServletRequest request, RepeatSubmit annotation);
}
