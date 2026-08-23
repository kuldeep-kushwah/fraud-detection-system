package com.kuldeep.frauddetection.frauddetectionservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Duration;

@Slf4j
@Service
@RequiredArgsConstructor
public class RuleEngineService {

    private static final BigDecimal HIGH_AMOUNT_THRESHOLD = new BigDecimal("10000");
    private static final Duration LOCATION_MEMORY = Duration.ofHours(24);

    private final StringRedisTemplate redisTemplate;

    /**
     * Rule 1: any single transaction over the threshold gets flagged,
     * regardless of velocity or AI score - a simple, explicit business rule.
     */
    public boolean isHighAmount(BigDecimal amount) {
        boolean breach = amount.compareTo(HIGH_AMOUNT_THRESHOLD) > 0;
        if (breach) {
            log.info("Rule check: amount {} exceeds threshold {}", amount, HIGH_AMOUNT_THRESHOLD);
        }
        return breach;
    }

    /**
     * Rule 2: location mismatch. We remember each user's last known
     * transaction location in Redis. If this transaction's location is
     * different from their last one, that's a red flag - simplified
     * version of "impossible travel" detection (a real system would also
     * factor in how much time passed and the actual distance between the
     * two locations).
     */
    public boolean isLocationMismatch(String userId, String currentLocation) {
        String key = "lastLocation:" + userId;
        String lastLocation = redisTemplate.opsForValue().get(key);

        boolean mismatch = lastLocation != null && !lastLocation.equals(currentLocation);
        if (mismatch) {
            log.info("Rule check: location mismatch for userId={} - last={}, current={}", userId, lastLocation, currentLocation);
        }

        redisTemplate.opsForValue().set(key, currentLocation, LOCATION_MEMORY);
        return mismatch;
    }
}