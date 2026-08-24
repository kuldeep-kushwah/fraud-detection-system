package com.kuldeep.frauddetection.notificationservice.service;

import com.kuldeep.frauddetection.notificationservice.dto.FraudResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailAlertService {

    private final JavaMailSender mailSender;

    @Value("${alert.email.to}")
    private String alertRecipient;

    public void sendFraudAlert(FraudResult result) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(alertRecipient);
        message.setSubject("Fraud Alert: " + result.getDecision() + " - Transaction " + result.getTransactionId());
        message.setText(buildBody(result));

        try {
            mailSender.send(message);
            log.info("Email alert sent for transactionId={}", result.getTransactionId());
        } catch (Exception e) {
            log.error("Failed to send email alert for transactionId={}: {}", result.getTransactionId(), e.getMessage());
        }
    }

    private String buildBody(FraudResult result) {
        return "Transaction ID: " + result.getTransactionId() + "\n" +
                "User ID: " + result.getUserId() + "\n" +
                "Amount: " + result.getAmount() + "\n" +
                "Decision: " + result.getDecision() + "\n" +
                "AI Anomaly Score: " + result.getAiAnomalyScore() + "\n" +
                "Velocity Breach: " + result.isVelocityBreach() + "\n" +
                "Location Mismatch: " + result.isLocationMismatch() + "\n" +
                "High Amount: " + result.isHighAmount() + "\n" +
                "Scored At: " + result.getScoredAt();
    }
}