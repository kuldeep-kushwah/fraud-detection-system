package com.kuldeep.frauddetection.frauddetectionservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Slf4j
@Service
@RequiredArgsConstructor
public class VelocityCheckService {

    private static final int MAX_TRANSACTIONS_PER_WINDOW = 5;
    private static final Duration WINDOW = Duration.ofMinutes(1);

    private final StringRedisTemplate redisTemplate;

    public boolean isVelocityBreach(String userId) {
        String key = "velocity:" + userId;

        Long count = redisTemplate.opsForValue().increment(key);

        if (count != null && count == 1L) {
            redisTemplate.expire(key, WINDOW);
        }

        log.info("Velocity count for userId={} in current 60s window: {}", userId, count);
        return count != null && count > MAX_TRANSACTIONS_PER_WINDOW;
    }
}