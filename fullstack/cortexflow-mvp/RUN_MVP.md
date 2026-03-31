# Run Guide: CortexFlow MVP (Full Stack via Docker Compose)

## Prerequisites
- Docker Desktop (latest)
- Docker Compose (bundled with Docker Desktop)
- Ports free on local machine:
  - 5432 (Postgres)
  - 6379 (Redis)
  - 2181 (Zookeeper)
  - 9092 (Kafka)
  - 8080 (Backend)
  - 5173 (Frontend)

## 1) Start Full Stack
From project root (`cortexflow-mvp`):

```bash
docker compose up --build
```

This starts:
- Postgres
- Redis
- Zookeeper
- Kafka
- Spring Boot backend
- React frontend (Vite dev server)

## 2) Access Services
- Frontend: http://localhost:5173
- Backend API: http://localhost:8080
- Health endpoint: http://localhost:8080/actuator/health
- Swagger UI: http://localhost:8080/swagger-ui/index.html

## 3) Stop Stack
```bash
docker compose down
```

To also remove volumes:
```bash
docker compose down -v
```

## 4) Rebuild Clean
If dependencies/configs changed:
```bash
docker compose down -v
docker compose up --build
```

## 5) Useful Logs
Backend logs:
```bash
docker compose logs -f backend
```

Frontend logs:
```bash
docker compose logs -f frontend
```

Database logs:
```bash
docker compose logs -f postgres
