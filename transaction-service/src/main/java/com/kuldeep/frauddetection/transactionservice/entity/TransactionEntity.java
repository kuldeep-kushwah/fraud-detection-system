package com.kuldeep.frauddetection.transactionservice.entity;

import com.kuldeep.frauddetection.transactionservice.model.TransactionStatus;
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
@Table(name = "transactions")
public class TransactionEntity {

    @Id
    private String transactionId;

    private String userId;
    private BigDecimal amount;
    private String currency;
    private String merchantId;
    private String location;
    private Instant timestamp;

    @Enumerated(EnumType.STRING)
    private TransactionStatus status;
}