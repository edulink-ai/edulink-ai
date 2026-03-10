package com.mate.platform.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * JWT 工具类：负责生成和解析令牌
 */
@Component
public class JwtUtils {

    //  核心机密：加密密钥（必须大于等于32个字符！不要泄露给前端和算法组）
    private static final String SECRET_KEY_STR = "EduLinkAiPlatformSuperSecretKey2026!@#";

    //  过期时间：这里设置为 24 小时 (单位：毫秒)
    private static final long EXPIRE_TIME = 24 * 60 * 60 * 1000L;

    // 将字符串密钥转换成 JWT 认可的加密 Key 对象
    private final Key key = Keys.hmacShaKeyFor(SECRET_KEY_STR.getBytes(StandardCharsets.UTF_8));

    /**
     * 生成 JWT Token (登录成功后调用)
     */
    public String generateToken(Long userId, String username, Long groupId, String roleKey) {
        // 1. 准备要塞进 Token 里的用户信息 (Payload/负载)
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", userId);
        claims.put("username", username);
        claims.put("groupId", groupId);
        claims.put("roleKey", roleKey);

        // 2. 签发 Token
        return Jwts.builder()
                .setClaims(claims)           // 塞入用户信息
                .setSubject(username)        // 设置主题（通常是用户名）
                .setIssuedAt(new Date())     // 签发时间：现在
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRE_TIME)) // 过期时间：24小时后
                .signWith(key, SignatureAlgorithm.HS256) // 专属密钥和 HS256 算法上锁
                .compact();
    }

    /**
     * 解析 JWT Token (之后写拦截器时，用来识别请求是谁发出的)
     */
    public Claims parseToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key) // 必须用同一把钥匙才能解开
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}