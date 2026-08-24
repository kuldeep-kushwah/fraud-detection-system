# Admin Service

Read-only REST API microservice within the AI-Powered Fraud Detection System.
Exposes dashboard-style endpoints over the transaction and fraud-decision
data persisted by Transaction Service and Fraud Detection Service.

## Tech Stack
- Java 21, Spring Boot 3.2
- Spring Data JPA
- PostgreSQL
- Spring Boot Actuator

## Architecture
```
PostgreSQL (transactions, fraud_results) <-- Admin Service --> REST clients
```

Admin Service does not participate in the Kafka event pipeline. It connects
directly to the same PostgreSQL database that Transaction Service and Fraud
Detection Service write to, and exposes that data through a read-only REST
API.

## Endpoints
| Method | Path                        | Description                  |
|--------|-----------------------------|-------------------------------|
| GET    | /api/v1/admin/transactions  | List all transactions         |
| GET    | /api/v1/admin/fraud-results | List all fraud decisions      |
| GET    | /api/v1/admin/health        | Service health check          |

## Status
In development. Currently exposes read-only endpoints over existing data.

## Running locally
**Prerequisites:** Java 21, Docker Desktop (for PostgreSQL)

1. Start infrastructure: `docker-compose up -d` from the project root
2. Run this service: `mvn spring-boot:run` (starts on port 8084)

## Configuration
See `src/main/resources/application.yml` for database connection settings.
