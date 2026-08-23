package com.kuldeep.frauddetection.frauddetectionservice.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@Builder
public class FraudResult {
    private String transactionId;
    private String userId;
    private BigDecimal amount;
    private FraudDecision decision;
    private boolean velocityBreach;
    private int aiAnomalyScore;
    private boolean locationMismatch;
    private boolean highAmount;
    private Instant scoredAt;
}