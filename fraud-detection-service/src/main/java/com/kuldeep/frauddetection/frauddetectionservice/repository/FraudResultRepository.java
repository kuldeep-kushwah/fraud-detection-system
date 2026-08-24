package com.kuldeep.frauddetection.frauddetectionservice.repository;

import com.kuldeep.frauddetection.frauddetectionservice.entity.FraudResultEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FraudResultRepository extends JpaRepository<FraudResultEntity, String> {
}