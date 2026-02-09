package com.ruoyi.framework.web.service;


import com.google.api.client.googleapis.auth.oauth2.GoogleAuthorizationCodeTokenRequest;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.googleapis.auth.oauth2.GoogleTokenResponse;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.system.service.ISysLogininforService;
import com.ruoyi.system.service.ISysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * Google OAuth 2.0 认证服务
 *
 * 需要在 application.yml 中配置以下参数：
 * google:
 *   oauth:
 *     client-id: your-client-id
 *     client-secret: your-client-secret
 *     redirect-uri: https://www.futurelabsai.dev/auth/google/callback
 *
 * Maven 依赖：
 * <dependency>
 *     <groupId>com.google.api-client</groupId>
 *     <artifactId>google-api-client</artifactId>
 *     <version>2.2.0</version>
 * </dependency>
 *
 * @author Future Labs
 */
@Service
public class GoogleAuthService {

    private static final Logger log = LoggerFactory.getLogger(GoogleAuthService.class);

    // Google OAuth 配置
    @Value("${google.oauth.client-id}")
    private String clientId;

    @Value("${google.oauth.client-secret}")
    private String clientSecret;

    @Value("${google.oauth.redirect-uri}")

    private String redirectUri;

    @Autowired
    private SysLoginService loginService;

    // Google OAuth 端点
    private static final String GOOGLE_AUTH_URL = "https://accounts.google.com/o/oauth2/v2/auth";
    private static final String GOOGLE_TOKEN_URL = "https://oauth2.googleapis.com/token";

    // OAuth 范围
    private static final String SCOPE = "openid email profile";

    // State 缓存前缀和过期时间
    private static final String STATE_CACHE_PREFIX = "google_oauth_state:";
    private static final long STATE_EXPIRE_MINUTES = 10;

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    @Autowired
    private ISysUserService userService;

    @Autowired
    private TokenService tokenService;

    /**
     * 构建 Google OAuth 授权 URL
     *
     * @return 完整的授权 URL
     */
    public String buildAuthorizationUrl() {
        // 生成随机 state 用于 CSRF 防护
        String state = IdUtils.fastSimpleUUID();

        // 将 state 存入 Redis，设置过期时间
        redisTemplate.opsForValue().set(
            STATE_CACHE_PREFIX + state,
            "valid",
            STATE_EXPIRE_MINUTES,
            TimeUnit.MINUTES
        );

        // 构建授权 URL
        StringBuilder url = new StringBuilder(GOOGLE_AUTH_URL);
        url.append("?client_id=").append(URLEncoder.encode(clientId, StandardCharsets.UTF_8));
        url.append("&redirect_uri=").append(URLEncoder.encode(redirectUri, StandardCharsets.UTF_8));
        url.append("&response_type=code");
        url.append("&scope=").append(URLEncoder.encode(SCOPE, StandardCharsets.UTF_8));
        url.append("&state=").append(state);
        url.append("&access_type=offline");  // 获取 refresh_token
        url.append("&prompt=consent");        // 强制显示同意页面

        log.info("Generated Google OAuth URL with state: {}", state);
        return url.toString();
    }

    /**
     * 处理 Google OAuth 回调
     *
     * @param code  Google 返回的授权码
     * @param state CSRF 验证状态码
     * @return 包含 token 和用户信息的 Map
     */
    public Map<String, Object> handleCallback(String code, String state) throws Exception {
        // 1. 验证 state（CSRF 防护）
        if (state != null && !state.isEmpty()) {
            String cachedState = redisTemplate.opsForValue().get(STATE_CACHE_PREFIX + state);
            if (cachedState == null) {
                throw new RuntimeException("无效或过期的 state 参数");
            }
            // 删除已使用的 state
            redisTemplate.delete(STATE_CACHE_PREFIX + state);
        }

        // 2. 用授权码换取 access_token 和 id_token
        GoogleTokenResponse tokenResponse = new GoogleAuthorizationCodeTokenRequest(
            new NetHttpTransport(),
            GsonFactory.getDefaultInstance(),
            GOOGLE_TOKEN_URL,
            clientId,
            clientSecret,
            code,
            redirectUri
        ).execute();

        String idTokenString = tokenResponse.getIdToken();
        String accessToken = tokenResponse.getAccessToken();

        log.info("Successfully exchanged code for tokens");

        // 3. 验证并解析 id_token 获取用户信息
        GoogleIdTokenVerifier verifier = new GoogleIdTokenVerifier.Builder(
            new NetHttpTransport(),
            GsonFactory.getDefaultInstance()
        )
            .setAudience(Collections.singletonList(clientId))
            .build();

        GoogleIdToken idToken = verifier.verify(idTokenString);
        if (idToken == null) {
            throw new RuntimeException("无效的 ID Token");
        }

        GoogleIdToken.Payload payload = idToken.getPayload();

        // 提取用户信息
        String googleId = payload.getSubject();           // Google 用户唯一 ID
        String email = payload.getEmail();                 // 邮箱
        String name = (String) payload.get("name");        // 姓名
        String picture = (String) payload.get("picture");  // 头像 URL
        Boolean emailVerified = payload.getEmailVerified();

        log.info("Google user info - googleId: {}, email: {}, name: {}", googleId, email, name);

        // 4. 查找或创建用户
        LoginUser loginUser = findOrCreateUser(googleId, email, name, picture);
        SysUser user = loginUser.getUser();
        // 5. 生成 JWT token
        byte[] decodedBytes = Base64.getDecoder().decode(user.getPwd());
        String pwd = new String(decodedBytes, StandardCharsets.UTF_8);
        String token = loginService.login(loginUser.getUsername(), pwd);
        // 6. 构建返回结果
        Map<String, Object> result = new HashMap<>();
        result.put("token", token);

        Map<String, Object> userInfo = new HashMap<>();
        userInfo.put("userId", user.getUserId());
        userInfo.put("userName", user.getUserName());
        userInfo.put("nickName", user.getNickName());
        userInfo.put("email", user.getEmail());
        userInfo.put("avatar", user.getAvatar());
        userInfo.put("phonenumber", user.getPhonenumber());

        result.put("user", userInfo);

        return result;
    }

    /**
     * 根据 Google ID 查找或创建用户
     *
     * @param googleId Google 用户唯一 ID
     * @param email    邮箱
     * @param name     姓名
     * @param picture  头像 URL
     * @return 用户对象
     */
    private LoginUser findOrCreateUser(String googleId, String email, String name, String picture) {
        // 先通过 Google ID 查找（存储在某个字段中，如 openId 或新增字段 googleId）
        SysUser existingUser = userService.selectUserByGoogleId(googleId);

        LoginUser loginUser = new LoginUser();

        if (existingUser != null) {
            // 更新用户头像（Google 头像可能会变）
            if (picture != null && !picture.equals(existingUser.getAvatar())) {
                existingUser.setAvatar(picture);
                userService.updateUser(existingUser);
            }
            loginUser.setUser(existingUser);
            return loginUser;
        }

        // 通过邮箱查找（可能用户之前用邮箱注册过）
        SysUser userByEmail = userService.selectUserByUserName(email);
        if (userByEmail != null) {
            // 绑定 Google ID 到现有账户
            userByEmail.setGoogleId(googleId);
            if (picture != null) {
                userByEmail.setAvatar(picture);
            }
            userService.updateUser(userByEmail);
            loginUser.setUser(userByEmail);
            return loginUser;

        }

        // 创建新用户
        SysUser newUser = new SysUser();
        newUser.setUserName("google_" + googleId.substring(0, 8));  // 生成用户名
        newUser.setNickName(name != null ? name : "Google User");
        newUser.setEmail(email);
        newUser.setAvatar(picture);
        newUser.setGoogleId(googleId);
        newUser.setStatus("0");  // 正常状态
        newUser.setDelFlag("0"); // 未删除
        // 注册用户
        newUser.setPwdUpdateDate(DateUtils.getNowDate());
        newUser.setPassword(SecurityUtils.encryptPassword(email));
        newUser.setPwd(Base64.getEncoder()
                .encodeToString(email.getBytes(StandardCharsets.UTF_8)));
        userService.registerUser(newUser);
        log.info("Created new user from Google OAuth: {}", newUser.getUserName());
        loginUser.setUser(newUser);
        return loginUser;
    }
}
