# Test Guide: Backend API Runtime (Curl)

## Objective
Validate runtime behavior of implemented MVP endpoints.

## 1) Start Full Stack
```bash
docker compose up --build
```

Backend base URL:
```bash
http://localhost:8080
```

## 2) Health Check
```bash
curl -i http://localhost:8080/actuator/health
```
Expected: HTTP 200 with `{"status":"UP"}` (or equivalent).

## 3) Public Ping Endpoint
```bash
curl -i http://localhost:8080/api/public/ping
```
Expected: HTTP 200 with status payload.

## 4) Create Case (Happy Path)
```bash
curl -i -X POST http://localhost:8080/api/cases \
  -H "Content-Type: application/json" \
  -d "{\"title\":\"Claim #A100\",\"customerId\":\"CUST-001\",\"priority\":\"HIGH\"}"
```
Expected: HTTP 200/201 with JSON object including generated `id`.

## 5) List Cases
```bash
curl -i http://localhost:8080/api/cases
```
Expected: HTTP 200 and array containing created case.

## 6) Update Case Status
Replace `<CASE_ID>` with actual UUID from create response:
```bash
curl -i -X PATCH http://localhost:8080/api/cases/<CASE_ID>/status \
  -H "Content-Type: application/json" \
  -d "{\"status\":\"IN_REVIEW\"}"
```
Expected: HTTP 200 and updated status.

## 7) Edge Cases

### 7.1 Invalid UUID
```bash
curl -i -X PATCH http://localhost:8080/api/cases/not-a-uuid/status \
  -H "Content-Type: application/json" \
  -d "{\"status\":\"IN_REVIEW\"}"
```
Expected: 4xx error.

### 7.2 Missing Required Fields on Create
```bash
curl -i -X POST http://localhost:8080/api/cases \
  -H "Content-Type: application/json" \
  -d "{\"title\":\"\"}"
```
Expected: 4xx validation error (if validation enabled at controller binding).

## 8) Security Check (Protected Routes)
Call a non-public, non-whitelisted endpoint without token and confirm rejection:
```bash
curl -i http://localhost:8080/api/secure/example
```
Expected: 401/403 (depending on route availability/security config).

## 9) Success Criteria
- Happy path endpoints work
- Invalid requests return appropriate 4xx
- Security behavior aligns with configuration
- No backend crashes in logs
