package com.kuldeep.frauddetection.frauddetectionservice.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.kuldeep.frauddetection.frauddetectionservice.dto.TransactionEvent;
import com.kuldeep.frauddetection.frauddetectionservice.service.AiAnomalyScoringService;
import com.kuldeep.frauddetection.frauddetectionservice.service.VelocityCheckService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class TransactionEventListener {

    private final ObjectMapper objectMapper;
    private final VelocityCheckService velocityCheckService;
    private final AiAnomalyScoringService aiAnomalyScoringService;

    @KafkaListener(topics = "transaction-events", groupId = "fraud-detection-group")
    public void consume(String message) throws Exception {
        TransactionEvent event = objectMapper.readValue(message, TransactionEvent.class);

        log.info("Processing transaction: id={}, userId={}, amount={} {}",
                event.getTransactionId(), event.getUserId(), event.getAmount(), event.getCurrency());

        boolean velocityBreach = velocityCheckService.isVelocityBreach(event.getUserId());

        int anomalyScore = aiAnomalyScoringService.getAnomalyScore(
                event.getUserId(),
                event.getAmount().toString(),
                event.getCurrency(),
                event.getMerchantId(),
                event.getLocation());

        log.info("Transaction {} -> velocityBreach={}, aiAnomalyScore={}",
                event.getTransactionId(), velocityBreach, anomalyScore);

        if (velocityBreach) {
            log.warn(">>> VELOCITY BREACH for userId={} - transaction {} FLAGGED", event.getUserId(), event.getTransactionId());
        }
        if (anomalyScore >= 70) {
            log.warn(">>> HIGH AI ANOMALY SCORE ({}) for transaction {} FLAGGED", anomalyScore, event.getTransactionId());
        }
    }
}