# Notification Service

Kafka consumer microservice within the AI-Powered Fraud Detection System.
Consumes fraud decisions published by Fraud Detection Service and sends
email alerts for transactions decided as `FLAG` or `BLOCK`.

## Tech Stack
- Java 21, Spring Boot 3.2
- Apache Kafka (Spring Kafka)
- Spring Boot Mail (JavaMailSender)
- Spring Boot Actuator

## Architecture
```
Fraud Detection Service --> Kafka (fraud-results) --> Notification Service --> Email alert
```

## Status
In development. Currently consumes and logs fraud decisions from Kafka.
Upcoming: send an actual email alert for FLAG/BLOCK decisions via Gmail SMTP.

## Running locally
**Prerequisites:** Java 21, Docker Desktop (for Kafka)

1. Start Kafka: `docker-compose up -d` from the project root
2. Run this service: `mvn spring-boot:run` (starts on port 8083)

## Configuration
See `src/main/resources/application.yml` for Kafka connection settings.
