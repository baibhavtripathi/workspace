# CortexFlow Microservices (Target-State Skeleton)

This folder contains the separated microservices variant requested after MVP.

## Services
- `api-gateway-service`
- `identity-access-service`
- `case-service`
- `workflow-service`
- `ai-orchestration-service`
- `notification-service`

## Shared Infra (planned)
- Postgres
- Redis
- Kafka
- Camunda
- Observability stack

## Quick Start (initial skeleton)
Each service currently includes a minimal Spring Boot bootstrap and health endpoint design template.
Further phases will add:
- inter-service contracts
- Kafka events
- auth propagation
- centralized config
- CI/CD templates per service
