package com.kuldeep.frauddetection.adminservice.repository;

import com.kuldeep.frauddetection.adminservice.entity.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<TransactionEntity, String> {
}
