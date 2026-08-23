package com.kuldeep.frauddetection.transactionservice.controller;

import com.kuldeep.frauddetection.transactionservice.dto.TransactionRequest;
import com.kuldeep.frauddetection.transactionservice.dto.TransactionResponse;
import com.kuldeep.frauddetection.transactionservice.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Entry point of the whole fraud detection pipeline.
 * A merchant / payment gateway calls this the instant a transaction happens.
 */
@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    public ResponseEntity<TransactionResponse> createTransaction(
            @Valid @RequestBody TransactionRequest request) {

        TransactionResponse response = transactionService.processTransaction(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Transaction Service is UP");
    }
}
