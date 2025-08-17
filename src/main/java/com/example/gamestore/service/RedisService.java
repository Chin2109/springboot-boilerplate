package com.example.gamestore.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RedisService {
    private final RedisTemplate<String, Object> redisTemplate;

    //kiem tra jit co trong blacklist khong
    public boolean isTokenRevoked(String jit) {
        String key = "blacklist:jit:" + jit;
        return redisTemplate.hasKey(key);
    }

    //dua jit vao blacklist
    public void revokeToken(String jit, long ttlMillis) {
        String key = "blacklist:jit:" + jit;
        long ttlSeconds = ttlMillis / 1000;

        redisTemplate.opsForValue().set(key, "true", ttlSeconds, java.util.concurrent.TimeUnit.SECONDS);
    }
}
