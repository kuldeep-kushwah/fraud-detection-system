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
 * Read-only mapping onto the "transactions" table, which is owned and
 * written to by Transaction Service. Admin Service never inserts or
 * updates rows here - it only reads.
 */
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
