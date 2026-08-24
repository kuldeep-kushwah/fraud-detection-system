package com.kuldeep.frauddetection.transactionservice.service;

import com.kuldeep.frauddetection.transactionservice.dto.TransactionRequest;
import com.kuldeep.frauddetection.transactionservice.dto.TransactionResponse;
import com.kuldeep.frauddetection.transactionservice.entity.TransactionEntity;
import com.kuldeep.frauddetection.transactionservice.model.TransactionStatus;
import com.kuldeep.frauddetection.transactionservice.repository.TransactionRepository;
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
    private final TransactionRepository transactionRepository;

    public TransactionResponse processTransaction(TransactionRequest request) {
        log.info("Received transaction: id={}, userId={}, amount={} {}, merchant={}, location={}",
                request.getTransactionId(), request.getUserId(), request.getAmount(),
                request.getCurrency(), request.getMerchantId(), request.getLocation());

        Instant receivedAt = Instant.now();

        TransactionEntity entity = new TransactionEntity();
        entity.setTransactionId(request.getTransactionId());
        entity.setUserId(request.getUserId());
        entity.setAmount(request.getAmount());
        entity.setCurrency(request.getCurrency());
        entity.setMerchantId(request.getMerchantId());
        entity.setLocation(request.getLocation());
        entity.setTimestamp(receivedAt);
        entity.setStatus(TransactionStatus.PENDING);
        transactionRepository.save(entity);

        kafkaTemplate.send(TRANSACTION_TOPIC, request.getTransactionId(), request);

        log.info("Saved transaction {} to database and published to topic {}", request.getTransactionId(), TRANSACTION_TOPIC);

        return TransactionResponse.builder()
                .transactionId(request.getTransactionId())
                .status(TransactionStatus.PENDING)
                .message("Transaction accepted and queued for fraud analysis")
                .receivedAt(receivedAt)
                .build();
    }
}