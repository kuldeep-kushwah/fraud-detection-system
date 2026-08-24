package com.kuldeep.frauddetection.adminservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * Read-only mapping onto the "fraud_results" table, which is owned and
 * written to by Fraud Detection Service. Admin Service never inserts or
 * updates rows here - it only reads.
 */
@Data
@Entity
@Table(name = "fraud_results")
public class FraudResultEntity {

    @Id
    private String transactionId;

    private String userId;
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private FraudDecision decision;

    private boolean velocityBreach;
    private int aiAnomalyScore;
    private boolean locationMismatch;
    private boolean highAmount;
    private Instant scoredAt;
}
