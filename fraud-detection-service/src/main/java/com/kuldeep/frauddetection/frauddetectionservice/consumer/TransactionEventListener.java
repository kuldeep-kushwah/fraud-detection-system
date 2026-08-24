package com.kuldeep.frauddetection.frauddetectionservice.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.kuldeep.frauddetection.frauddetectionservice.dto.FraudDecision;
import com.kuldeep.frauddetection.frauddetectionservice.dto.FraudResult;
import com.kuldeep.frauddetection.frauddetectionservice.dto.TransactionEvent;
import com.kuldeep.frauddetection.frauddetectionservice.entity.FraudResultEntity;
import com.kuldeep.frauddetection.frauddetectionservice.repository.FraudResultRepository;
import com.kuldeep.frauddetection.frauddetectionservice.service.AiAnomalyScoringService;
import com.kuldeep.frauddetection.frauddetectionservice.service.RuleEngineService;
import com.kuldeep.frauddetection.frauddetectionservice.service.VelocityCheckService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Slf4j
@Component
@RequiredArgsConstructor
public class TransactionEventListener {

    private static final String FRAUD_RESULTS_TOPIC = "fraud-results";
    private static final int HIGH_AI_SCORE_THRESHOLD = 70;
    private static final int CRITICAL_AI_SCORE_THRESHOLD = 90;

    private final ObjectMapper objectMapper;
    private final VelocityCheckService velocityCheckService;
    private final AiAnomalyScoringService aiAnomalyScoringService;
    private final RuleEngineService ruleEngineService;
    private final KafkaTemplate<String, FraudResult> kafkaTemplate;
    private final FraudResultRepository fraudResultRepository;

    @KafkaListener(topics = "transaction-events", groupId = "fraud-detection-group")
    public void consume(String message) throws Exception {
        TransactionEvent event = objectMapper.readValue(message, TransactionEvent.class);

        log.info("Processing transaction: id={}, userId={}, amount={} {}",
                event.getTransactionId(), event.getUserId(), event.getAmount(), event.getCurrency());

        boolean velocityBreach = velocityCheckService.isVelocityBreach(event.getUserId());

        int anomalyScore = aiAnomalyScoringService.getAnomalyScore(
                event.getUserId(), event.getAmount().toString(), event.getCurrency(),
                event.getMerchantId(), event.getLocation());

        boolean highAmount = ruleEngineService.isHighAmount(event.getAmount());
        boolean locationMismatch = ruleEngineService.isLocationMismatch(event.getUserId(), event.getLocation());

        FraudDecision decision = decide(velocityBreach, anomalyScore, highAmount, locationMismatch);

        log.info("Transaction {} -> velocityBreach={}, aiScore={}, highAmount={}, locationMismatch={}, DECISION={}",
                event.getTransactionId(), velocityBreach, anomalyScore, highAmount, locationMismatch, decision);

        Instant scoredAt = Instant.now();

        FraudResult result = FraudResult.builder()
                .transactionId(event.getTransactionId())
                .userId(event.getUserId())
                .amount(event.getAmount())
                .decision(decision)
                .velocityBreach(velocityBreach)
                .aiAnomalyScore(anomalyScore)
                .locationMismatch(locationMismatch)
                .highAmount(highAmount)
                .scoredAt(scoredAt)
                .build();

        FraudResultEntity entity = new FraudResultEntity();
        entity.setTransactionId(result.getTransactionId());
        entity.setUserId(result.getUserId());
        entity.setAmount(result.getAmount());
        entity.setDecision(result.getDecision());
        entity.setVelocityBreach(result.isVelocityBreach());
        entity.setAiAnomalyScore(result.getAiAnomalyScore());
        entity.setLocationMismatch(result.isLocationMismatch());
        entity.setHighAmount(result.isHighAmount());
        entity.setScoredAt(result.getScoredAt());
        fraudResultRepository.save(entity);

        kafkaTemplate.send(FRAUD_RESULTS_TOPIC, event.getTransactionId(), result);
        log.info("Saved fraud result for transaction {} to database and published to topic {}",
                event.getTransactionId(), FRAUD_RESULTS_TOPIC);
    }

    private FraudDecision decide(boolean velocityBreach, int anomalyScore, boolean highAmount, boolean locationMismatch) {
        if (velocityBreach || anomalyScore >= CRITICAL_AI_SCORE_THRESHOLD) {
            return FraudDecision.BLOCK;
        }
        if (anomalyScore >= HIGH_AI_SCORE_THRESHOLD || highAmount || locationMismatch) {
            return FraudDecision.FLAG;
        }
        return FraudDecision.APPROVE;
    }
}