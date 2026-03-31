# Test Guide: PostgreSQL + Flyway Validation

## Objective
Validate that:
1) Postgres container is healthy  
2) Flyway migration runs automatically on backend startup  
3) `cases` table exists and is queryable  

## 1) Start Stack
```bash
docker compose up --build
```

## 2) Verify Postgres Health
```bash
docker compose ps
```
Expected: `postgres` should be `healthy`.

## 3) Verify Flyway Execution in Backend Logs
```bash
docker compose logs -f backend
```

Expected log patterns:
- `Flyway Community Edition ...`
- `Successfully validated ... migration`
- `Current version of schema ...`
- `Schema "public" is up to date` or `Migrating schema ...`

## 4) Connect to Postgres and Verify Table
Open psql shell:
```bash
docker exec -it cortexflow-postgres psql -U cortexflow -d cortexflow
```

Inside psql:
```sql
\dt
SELECT * FROM flyway_schema_history ORDER BY installed_rank;
SELECT column_name, data_type FROM information_schema.columns WHERE table_name='cases';
SELECT COUNT(*) FROM cases;
```

Expected:
- `cases` table present
- `flyway_schema_history` contains `V1__init.sql`
- queries execute without error

Exit:
```sql
\q
```

## 5) Negative Test (optional)
1. Stop stack.
2. Temporarily break migration SQL.
3. Start backend and confirm Flyway startup failure.
4. Restore migration and confirm recovery.

## 6) Success Criteria
- Postgres healthy
- Flyway migration applied
- `cases` table available
- No startup schema errors in backend
