package com.ruoyi.common.utils;

import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * @author lizyang
 * @date 2025-08-03
 */
public class AvuUtil {


    /**
     * 序列号，用于同一毫秒内生成不同的ID
     */
    private static final AtomicInteger SERIAL = new AtomicInteger(0);

    /**
     * 加密密钥
     */
    private static final String SECRET_KEY = "AVU_VIDEO_SERVICE_KEY_2025";

    /**
     * 生成较短的任务ID
     * 格式：时间戳(13位) + 用户ID后4位 + 序列号(4位)
     *
     * @param userId 用户ID
     * @return 任务ID
     */
    public static String generateShortTaskId(Long userId) {
        // 获取当前时间戳（毫秒）
        long timestamp = System.currentTimeMillis();
        // 获取用户ID后4位
        String userIdSuffix = String.format("%04d", Math.abs(userId) % 10000);
        // 获取序列号（循环使用0000-9999）
        int serial = SERIAL.getAndIncrement() % 10000;
        if (serial < 0) {
            serial = 0;
            SERIAL.set(1);
        }
        // 格式化序列号为4位数字
        String serialStr = String.format("%04d", serial);
        // 拼接任务ID：时间戳 + 用户ID后4位 + 序列号
        return timestamp + userIdSuffix + serialStr;
    }

    /**
     * 生成较长的任务ID
     * 格式：时间戳(13位) + 用户ID(完整) + 序列号(4位)
     *
     * @param userId 用户ID
     * @return 任务ID
     */
    public static String generateTaskId(Long userId) {
        // 获取当前时间戳（毫秒）
        long timestamp = System.currentTimeMillis();
        // 获取序列号（循环使用0000-9999）
        int serial = SERIAL.getAndIncrement() % 10000;
        if (serial < 0) {
            serial = 0;
            SERIAL.set(1);
        }
        // 格式化序列号为4位数字
        String serialStr = String.format("%04d", serial);
        // 拼接任务ID：时间戳 + 用户ID + 序列号
        return timestamp + String.valueOf(userId) + serialStr;
    }

    /**
     * 生成用户的授权token。用时间戳+用户ID+随机数生成+盐 的密文，可以解密出用户ID
     *
     * @param userId 用户ID
     * @return 加密后的token
     */
    public static String generateUserToken(Long userId) {
        try {
            // 构造原始token数据：时间戳 + 用户ID
            long timestamp = System.currentTimeMillis();
            String originalData = timestamp + ":" + userId;

            // AES加密
            return encryptAES(originalData, SECRET_KEY);
        } catch (Exception e) {
            throw new RuntimeException("生成用户token失败", e);
        }
    }

    /**
     * 从token中解析出用户ID
     *
     * @param token 加密的token
     * @return 用户ID
     */
    public static Long parseUserIdFromToken(String token) {
        try {
            // AES解密
            String decryptedData = decryptAES(token, SECRET_KEY);

            // 解析出用户ID
            String[] parts = decryptedData.split(":");
            if (parts.length != 2) {
                throw new RuntimeException("无效的token格式");
            }

            return Long.valueOf(parts[1]);
        } catch (Exception e) {
            throw new RuntimeException("解析token失败", e);
        }
    }

    /**
     * AES加密
     *
     * @param content 待加密内容
     * @param key     密钥
     * @return 加密后的内容
     * @throws Exception 加密异常
     */
    private static String encryptAES(String content, String key) throws Exception {
        KeyGenerator kgen = KeyGenerator.getInstance("AES");
        SecureRandom random = SecureRandom.getInstance("SHA1PRNG");
        random.setSeed(key.getBytes(StandardCharsets.UTF_8));
        kgen.init(128, random);
        SecretKey secretKey = kgen.generateKey();
        byte[] enCodeFormat = secretKey.getEncoded();
        SecretKeySpec keySpec = new SecretKeySpec(enCodeFormat, "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, keySpec);
        byte[] byteContent = content.getBytes(StandardCharsets.UTF_8);
        byte[] result = cipher.doFinal(byteContent);
        return Base64.getEncoder().encodeToString(result);
    }

    /**
     * AES解密
     *
     * @param content 待解密内容
     * @param key     密钥
     * @return 解密后的内容
     * @throws Exception 解密异常
     */
    private static String decryptAES(String content, String key) throws Exception {
        KeyGenerator kgen = KeyGenerator.getInstance("AES");
        SecureRandom random = SecureRandom.getInstance("SHA1PRNG");
        random.setSeed(key.getBytes(StandardCharsets.UTF_8));
        kgen.init(128, random);
        SecretKey secretKey = kgen.generateKey();
        byte[] enCodeFormat = secretKey.getEncoded();
        SecretKeySpec keySpec = new SecretKeySpec(enCodeFormat, "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.DECRYPT_MODE, keySpec);
        byte[] result = cipher.doFinal(Base64.getDecoder().decode(content));
        return new String(result, StandardCharsets.UTF_8);
    }
}




