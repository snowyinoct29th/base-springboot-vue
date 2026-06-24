package com.app.module.auth;

import com.app.common.Constants;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/**
 * JWT工具 — 签发/解析/存Redis（支持主动踢下线）
 */
@Component
public class TokenService {

    private final SecretKey key;
    private final long expiration;
    private final RedisTemplate<String, Object> redisTemplate;

    public TokenService(@Value("${app.jwt.secret}") String secret,
                        @Value("${app.jwt.expiration}") long expiration,
                        RedisTemplate<String, Object> redisTemplate) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expiration = expiration;
        this.redisTemplate = redisTemplate;
    }

    public String createToken(Long userId, String username) {
        String token = Jwts.builder()
                .subject(userId.toString())
                .claim("username", username)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(key)
                .compact();
        // 存Redis，用于踢下线和续期判断
        redisTemplate.opsForValue().set(
                Constants.TOKEN_PREFIX + userId,
                token,
                Constants.TOKEN_EXPIRE_SECONDS,
                TimeUnit.SECONDS);
        return token;
    }

    public Claims parseToken(String token) {
        return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
    }

    public boolean isTokenValid(String token, Long userId) {
        Object cached = redisTemplate.opsForValue().get(Constants.TOKEN_PREFIX + userId);
        return token.equals(cached);
    }

    public void removeToken(Long userId) {
        redisTemplate.delete(Constants.TOKEN_PREFIX + userId);
    }
}
