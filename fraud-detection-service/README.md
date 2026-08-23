# Fraud Detection Service

Kafka consumer microservice within the AI-Powered Fraud Detection System.
Consumes transaction events published by Transaction Service and applies
Redis-based velocity checks, AI anomaly scoring, and rule-based checks to
classify each transaction as `APPROVE`, `FLAG`, or `BLOCK`.

## Tech Stack
- Java 21, Spring Boot 3.2
- Apache Kafka (Spring Kafka)
- Spring Boot Actuator

## Architecture

Transaction Service --> Kafka (transaction-events) --> Fraud Detection Service --> Kafka (fraud-results) --> Notification Service


## Status
In development. Currently consumes and processes transaction events from
Kafka. Upcoming: Redis velocity checks, AI-based anomaly scoring, rule
engine, and publishing decisions to `fraud-results`.

## Running locally
**Prerequisites:** Java 21, Docker Desktop (for Kafka)

1. Start Kafka: `docker-compose up -d` from the project root
2. Run this service: `mvn spring-boot:run` (starts on port 8082)

## Configuration
See `src/main/resources/application.yml` for Kafka connection settings.