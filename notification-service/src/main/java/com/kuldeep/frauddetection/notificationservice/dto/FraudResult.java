package com.kuldeep.frauddetection.notificationservice.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * Our own copy of the message Fraud Detection Service publishes to
 * "fraud-results" - same idea as TransactionEvent in that service: each
 * microservice keeps its own model of shared data, agreeing only on the
 * JSON shape, not shared Java classes.
 */
@Data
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
