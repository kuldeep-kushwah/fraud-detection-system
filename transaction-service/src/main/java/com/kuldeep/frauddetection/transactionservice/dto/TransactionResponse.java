package com.kuldeep.frauddetection.transactionservice.dto;

import com.kuldeep.frauddetection.transactionservice.model.TransactionStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

/**
 * What we hand back to the caller immediately after accepting a transaction.
 * Status is always PENDING at this point - the real APPROVE/FLAG/BLOCK decision
 * happens asynchronously later, downstream, in the Fraud Detection Service.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionResponse {

    private String transactionId;
    private TransactionStatus status;
    private String message;
    private Instant receivedAt;
}
