package com.kuldeep.frauddetection.frauddetectionservice.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

@Data
public class TransactionEvent {
    private String transactionId;
    private String userId;
    private BigDecimal amount;
    private String currency;
    private String merchantId;
    private String location;
    private Instant timestamp;
}