package com.kuldeep.frauddetection.frauddetectionservice.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class AiAnomalyScoringService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${gemini.api-key}")
    private String apiKey;

    @Value("${gemini.api-url}")
    private String apiUrl;

    /**
     * Asks Gemini how unusual this transaction looks, 0-100.
     * If the AI call fails for any reason, we default to 0 (safe) instead
     * of crashing - a flaky AI provider should never block the pipeline.
     */
    public int getAnomalyScore(String userId, String amount, String currency, String merchantId, String location) {
        try {
            String prompt = String.format(
                    "You are a fraud detection system. Rate how unusual this transaction looks " +
                            "on a scale of 0 to 100, where 0 is completely normal and 100 is extremely suspicious. " +
                            "Reply with ONLY the number, nothing else.\n" +
                            "User: %s, Amount: %s %s, Merchant: %s, Location: %s",
                    userId, amount, currency, merchantId, location);

            Map<String, Object> requestBody = Map.of(
                    "contents", List.of(
                            Map.of("parts", List.of(Map.of("text", prompt)))
                    )
            );

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);

            String url = apiUrl + "?key=" + apiKey;
            String response = restTemplate.postForObject(url, request, String.class);

            JsonNode root = objectMapper.readTree(response);
            String text = root.path("candidates").get(0).path("content").path("parts").get(0).path("text").asText().trim();

            int score = Integer.parseInt(text.replaceAll("[^0-9]", ""));
            log.info("Gemini anomaly score: {}", score);
            return Math.min(100, Math.max(0, score));

        } catch (Exception e) {
            log.warn("AI anomaly scoring failed, defaulting to 0: {}", e.getMessage());
            return 0;
        }
    }
}