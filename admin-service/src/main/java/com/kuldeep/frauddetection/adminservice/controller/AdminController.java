package com.kuldeep.frauddetection.adminservice.controller;

import com.kuldeep.frauddetection.adminservice.entity.FraudResultEntity;
import com.kuldeep.frauddetection.adminservice.entity.TransactionEntity;
import com.kuldeep.frauddetection.adminservice.repository.FraudResultRepository;
import com.kuldeep.frauddetection.adminservice.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Read-only dashboard APIs for the fraud detection system.
 * Unlike the other services, Admin Service does not publish or consume
 * Kafka events - it reads directly from the same PostgreSQL database
 * that Transaction Service and Fraud Detection Service already write to.
 */
@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class AdminController {

    private final TransactionRepository transactionRepository;
    private final FraudResultRepository fraudResultRepository;

    @GetMapping("/transactions")
    public List<TransactionEntity> getAllTransactions() {
        return transactionRepository.findAll();
    }

    @GetMapping("/fraud-results")
    public List<FraudResultEntity> getAllFraudResults() {
        return fraudResultRepository.findAll();
    }

    @GetMapping("/health")
    public String health() {
        return "Admin Service is UP";
    }
}
