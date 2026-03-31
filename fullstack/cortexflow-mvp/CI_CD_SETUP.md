# CI/CD Setup Guide (CortexFlow MVP)

## Overview
This project includes a baseline GitHub Actions workflow at:

- `.github/workflows/ci.yml`

It runs:
1) Backend Maven build (`mvn clean verify`)
2) Frontend npm build (`npm ci && npm run build`)

---

## 1) Branch Strategy
Recommended:
- `main` as protected branch
- feature branches for changes
- PR required for merge

Enable on GitHub repository:
- Require pull request reviews
- Require status checks to pass before merging
- Block force pushes to `main`

---

## 2) GitHub Actions Enablement
1. Push repository to GitHub.
2. Ensure Actions are enabled in repo settings.
3. Commit/push workflow file:
   - `cortexflow-mvp/.github/workflows/ci.yml`
4. Open PR and verify both jobs pass.

---

## 3) Optional SonarQube Integration
Add a job to run Sonar scan with secrets:
- `SONAR_TOKEN`
- `SONAR_HOST_URL`

You can append to CI workflow:

```yaml
- name: Sonar Scan
  run: mvn -B verify sonar:sonar -Dsonar.host.url=${{ secrets.SONAR_HOST_URL }} -Dsonar.token=${{ secrets.SONAR_TOKEN }}
```

---

## 4) Optional Docker Publish
Add workflow steps to:
- build backend image
- build frontend image
- push to GHCR or Docker Hub on main branch tags/releases

---

## 5) Jenkins Enterprise Promotion (Optional)
Use Jenkins for multi-env promotion:
- Dev -> QA -> UAT -> Prod
- Add manual approval gates
- Add rollback stage and smoke tests per environment

Suggested stages:
1. Checkout
2. Build & test
3. Security scan
4. Package artifacts
5. Deploy to target environment
6. Smoke test + health checks

---

## 6) Secrets & Security
Store these as GitHub Secrets/Jenkins credentials:
- DB connection secrets
- API keys (if AI provider is used later)
- SONAR token
- Container registry credentials

Never commit secrets to repository.

---

## 7) Validation Checklist
- PR triggers CI automatically
- Backend and frontend jobs pass
- Build logs are accessible
- Failing checks block merge
- Protected branch policy enforced
