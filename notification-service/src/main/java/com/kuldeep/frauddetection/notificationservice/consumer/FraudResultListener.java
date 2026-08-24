package com.kuldeep.frauddetection.notificationservice.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.kuldeep.frauddetection.notificationservice.dto.FraudDecision;
import com.kuldeep.frauddetection.notificationservice.dto.FraudResult;
import com.kuldeep.frauddetection.notificationservice.service.EmailAlertService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class FraudResultListener {

    private final ObjectMapper objectMapper;
    private final EmailAlertService emailAlertService;

    @KafkaListener(topics = "fraud-results", groupId = "notification-group")
    public void consume(String message) throws Exception {
        FraudResult result = objectMapper.readValue(message, FraudResult.class);

        log.info("Received fraud result: transactionId={}, userId={}, decision={}, aiScore={}",
                result.getTransactionId(), result.getUserId(), result.getDecision(), result.getAiAnomalyScore());

        if (result.getDecision() == FraudDecision.FLAG || result.getDecision() == FraudDecision.BLOCK) {
            emailAlertService.sendFraudAlert(result);
        }
    }
}