package com.kuldeep.frauddetection.adminservice.repository;

import com.kuldeep.frauddetection.adminservice.entity.FraudResultEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FraudResultRepository extends JpaRepository<FraudResultEntity, String> {
}
