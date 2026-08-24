package com.kuldeep.frauddetection.transactionservice.repository;

import com.kuldeep.frauddetection.transactionservice.entity.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<TransactionEntity, String> {
}