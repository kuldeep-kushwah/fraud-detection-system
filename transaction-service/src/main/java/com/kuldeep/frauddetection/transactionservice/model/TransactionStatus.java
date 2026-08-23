package com.kuldeep.frauddetection.transactionservice.model;

/**
 * Lifecycle of a transaction as it moves through the fraud pipeline.
 * PENDING  -> Transaction Service accepted it, published to Kafka, decision not made yet.
 * APPROVE  -> Fraud Detection Service scored it as safe.
 * FLAG     -> Suspicious - allowed but the user gets alerted (Notification Service).
 * BLOCK    -> Rejected outright (velocity abuse, high AI anomaly score, rule violation).
 */
public enum TransactionStatus {
    PENDING,
    APPROVE,
    FLAG,
    BLOCK
}
