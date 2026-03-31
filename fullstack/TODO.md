# TODO - CortexFlow Delivery Plan

## Phase 1 - Foundation
- [ ] Create `cortexflow-mvp/` project structure
- [ ] Create `cortexflow-microservices/` project structure
- [ ] Add root documentation and architecture overview

## Phase 2 - MVP (Deployable Modular Monolith)
- [ ] Build Spring Boot backend (modular monolith) with:
  - [ ] Cases module
  - [ ] Workflow tasks module
  - [ ] AI assessment module (stub/provider abstraction)
  - [ ] Notification module
  - [ ] Auth-ready security skeleton
  - [ ] PostgreSQL + Flyway
  - [ ] Redis integration
  - [ ] Kafka producer/consumer skeleton
  - [ ] Camunda starter integration endpoints
  - [ ] OpenAPI + actuator health endpoints
- [ ] Build React frontend with stunning UI/UX:
  - [ ] Dashboard
  - [ ] Cases list/details
  - [ ] Task inbox
  - [ ] AI insights
  - [ ] Admin
  - [ ] Dark mode + responsive design
- [ ] Add deployable artifacts:
  - [ ] Dockerfiles
  - [ ] docker-compose
  - [ ] GitHub Actions
  - [ ] Jenkinsfile
  - [ ] SonarQube config
  - [ ] Kubernetes manifests

## Phase 3 - Microservices Variant (Separate Folder)
- [ ] Implement microservices baseline:
  - [ ] API gateway service
  - [ ] Identity/auth service skeleton
  - [ ] Case service
  - [ ] Workflow service
  - [ ] AI orchestration service
  - [ ] Notification service
- [ ] Add shared contracts/libraries
- [ ] Add infra orchestration (compose + k8s baseline)
- [ ] Add frontend shell integration for microservices

## Phase 4 - Validation and Finish
- [ ] Verify project structure and key files for both variants
- [ ] Ensure docs include run/deploy instructions
- [ ] Final delivery summary
