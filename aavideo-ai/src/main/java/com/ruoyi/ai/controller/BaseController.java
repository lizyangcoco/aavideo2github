package com.ruoyi.ai.controller;

import com.ruoyi.ai.domain.AvuReqConfigEntity;
import com.ruoyi.ai.mapper.AvuReqConfigMapper;
import com.ruoyi.common.exception.ServiceException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;

import javax.servlet.http.HttpServletRequest;

/**
 * @author lizyang
 * @date 2025-08-15
 */
@Slf4j
public class BaseController {
    @Autowired
    private AvuReqConfigMapper avuReqConfigMapper;

    /**
     * 获取当前请求的路由路径
     *
     * @param request HTTP请求
     * @return 路由路径
     */
    protected String getCurrentRoutePath(HttpServletRequest request) {
        String requestURI = request.getRequestURI();
        String contextPath = request.getContextPath();
        return requestURI.substring(contextPath.length());
    }

    /**
     * 根据路由路径获取配置信息
     * fixme 这部分逻辑应该放到缓存中处理
     *
     * @param routePath 路由路径
     * @return 路由配置实体
     */
    protected AvuReqConfigEntity getRouteConfig(String routePath) {
        AvuReqConfigEntity reqConfig = avuReqConfigMapper.selectAvuReqConfigByRoute(routePath);
        if (reqConfig == null) {
            log.warn("未找到路由路径 {} 对应的接口配置", routePath);
            //throw new ServiceException("暂无接口配置");
            throw new ServiceException("No interface configuration found");
        }
        log.info("获取到接口配置: {}[ID:{}], 模型: {}, 图片数量: {}", reqConfig.getName(), reqConfig.getId(), reqConfig.getAvRoute(), reqConfig.getPoints());
        return reqConfig;
    }
}
