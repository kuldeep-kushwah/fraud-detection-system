package com.kuldeep.frauddetection.frauddetectionservice.entity;

import com.kuldeep.frauddetection.frauddetectionservice.dto.FraudDecision;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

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