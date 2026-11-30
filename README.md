# Meterkast demo

A small meter-readings application (Spring Boot + Angular) used to demonstrate
**AI-assisted development with a self-hosted model** — the Red Hat
[Private AI Code Assistant](https://github.com/rh-ai-quickstart/private-coding-assistant)
quickstart on OpenShift AI, with OpenCode in OpenShift Dev Spaces.

The codebase is intentionally outdated and has known gaps: missing tests, old
dependencies and code that needs refactoring. Each gap is written up as an issue
in [`docs/issues`](docs/issues). A demo run picks one issue, lets the assistant
work on it, and ends with a pull request a developer reviews.

## What it does

- 25 seeded electricity meters (EAN-18) in Zaandijk with quarter-hour readings
  on four days in 2026, including both daylight-saving transition days
- `GET /api/meters` — overview with reading counts
- `GET /api/meters/search?postcode=1540AB` — search by postcode
- `GET /api/meters/{ean}` — one meter
- `GET /api/meters/{ean}/usage?date=2026-10-25` — daily usage and completeness
- `GET /api/meters/{ean}/report?date=2026-10-25` — plain-text daily report

## Stack (deliberately old)

| Part | Version |
|---|---|
| Java | 11 |
| Spring Boot | 2.7 (javax, `WebSecurityConfigurerAdapter`) |
| Tests | JUnit 4 + 5 mixed |
| Angular | 14 (NgModules), RxJS 7.5, Node 16 |

## Run locally

```bash
# backend (needs JDK 11+ and Maven)
cd backend && mvn spring-boot:run

# frontend (Node 16, e.g. `nvm use`)
cd frontend && npm install && npm start
# open http://localhost:4200
```

H2 console: http://localhost:8080/h2-console (JDBC URL `jdbc:h2:mem:meterkast`, user `sa`).

## Demo workflow

```bash
scripts/init-baseline.sh             # once: git init + 'baseline' tag
scripts/create-issues.sh             # once, after pushing to GitHub
scripts/reset.sh run/04-boot3-qwen   # before every run: back to baseline on a fresh branch
```

1. Reset to baseline on a new branch named after the issue and model.
2. Give the assistant the issue text as the prompt.
3. Let it work; you review, test and open the PR.
4. CI decides whether the result is green. Record the run in [`docs/results.md`](docs/results.md) (on `main`).

## Issues

| # | Issue | Size |
|---|---|---|
| 01 | Unit tests for UsageCalculator | S |
| 02 | Integration tests for the REST API | M |
| 03 | JUnit 4 → 5 | S |
| 04 | Spring Boot 3 upgrade | L |
| 05 | Modernise to Java 21 | M |
| 06 | Angular upgrade | L |
| 07 | Dependency CVE | S |
| 08 | Refactor MeterController | M |
| 09 | Security review of search | S |
| 10 | Slow meter overview | M |
| 11 | OpenAPI spec | S |
| 12 | Container images + OpenShift manifests | M |
| 13 | Frontend unit tests | M |
| 14 | RxJS deprecations | S |
| 15 | Spring Boot 3 → 4.2 (after 04) | L |
