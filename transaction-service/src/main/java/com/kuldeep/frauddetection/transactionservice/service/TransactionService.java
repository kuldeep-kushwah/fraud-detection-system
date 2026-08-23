package com.kuldeep.frauddetection.transactionservice.service;

import com.kuldeep.frauddetection.transactionservice.dto.TransactionRequest;
import com.kuldeep.frauddetection.transactionservice.dto.TransactionResponse;
import com.kuldeep.frauddetection.transactionservice.model.TransactionStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionService {

    private static final String TRANSACTION_TOPIC = "transaction-events";

    private final KafkaTemplate<String, TransactionRequest> kafkaTemplate;

    public TransactionResponse processTransaction(TransactionRequest request) {
        log.info("Received transaction: id={}, userId={}, amount={} {}, merchant={}, location={}",
                request.getTransactionId(), request.getUserId(), request.getAmount(),
                request.getCurrency(), request.getMerchantId(), request.getLocation());

        kafkaTemplate.send(TRANSACTION_TOPIC, request.getTransactionId(), request);

        log.info("Published transaction {} to topic {}", request.getTransactionId(), TRANSACTION_TOPIC);

        return TransactionResponse.builder()
                .transactionId(request.getTransactionId())
                .status(TransactionStatus.PENDING)
                .message("Transaction accepted and queued for fraud analysis")
                .receivedAt(Instant.now())
                .build();
    }
}