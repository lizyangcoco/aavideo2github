package com.ruoyi.web.controller.system;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.framework.web.service.GoogleAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Google OAuth 2.0 认证控制器
 *
 * 前端接口对接说明：
 * 1. GET /auth/google/url - 获取 Google OAuth 授权 URL
 * 2. POST /auth/google/callback - 处理 Google OAuth 回调，换取 token
 *
 * @author Future Labs
 */
@RestController
@RequestMapping("/auth/google")
public class GoogleAuthController {

    @Autowired
    private GoogleAuthService googleAuthService;

    /**
     * 获取 Google OAuth 授权 URL
     *
     * 前端调用此接口获取授权 URL，然后重定向用户到 Google 登录页面
     *
     * @return 包含 authUrl 的响应
     *
     * 响应示例：
     * {
     *   "code": 200,
     *   "msg": "操作成功",
     *   "data": {
     *     "authUrl": "https://accounts.google.com/o/oauth2/v2/auth?client_id=xxx&redirect_uri=xxx&response_type=code&scope=openid%20email%20profile&state=xxx"
     *   }
     * }
     */
    @GetMapping("/url")
    public AjaxResult getGoogleAuthUrl() {
        try {
            String authUrl = googleAuthService.buildAuthorizationUrl();
            return AjaxResult.success(Map.of("authUrl", authUrl));
        } catch (Exception e) {
            return AjaxResult.error("获取 Google 授权 URL 失败: " + e.getMessage());
        }
    }

    /**
     * 处理 Google OAuth 回调
     *
     * Google 授权后会重定向到前端回调页面，前端获取 URL 中的 code 和 state 参数，
     * 然后调用此接口换取 token 和用户信息
     *
     * @param requestBody 包含 code 和 state 的请求体
     * @return 包含 token 和用户信息的响应
     *
     * 请求示例：
     * {
     *   "code": "4/0AX4XfWh...",  // Google 返回的授权码
     *   "state": "abc123..."       // 用于 CSRF 验证的状态码
     * }
     *
     * 响应示例：
     * {
     *   "code": 200,
     *   "msg": "操作成功",
     *   "data": {
     *     "token": "eyJhbGciOiJIUzUxMiJ9...",
     *     "user": {
     *       "userId": 123,
     *       "userName": "google_user_123",
     *       "nickName": "张三",
     *       "email": "zhangsan@gmail.com",
     *       "avatar": "https://lh3.googleusercontent.com/...",
     *       "phonenumber": null
     *     }
     *   }
     * }
     */
    @PostMapping("/callback")
    public AjaxResult handleGoogleCallback(@RequestBody Map<String, String> requestBody) {
        String code = requestBody.get("code");
        String state = requestBody.get("state");

        if (code == null || code.isEmpty()) {
            return AjaxResult.error("授权码不能为空");
        }

        try {
            Map<String, Object> result = googleAuthService.handleCallback(code, state);
            return AjaxResult.success(result);
        } catch (Exception e) {
            return AjaxResult.error("Google 登录失败: " + e.getMessage());
        }
    }
}
