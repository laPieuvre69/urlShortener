# URL Shortener - Full project (Docker Compose)

This repository contains a minimal URL Shortener:
- Backend: Java 17 + Spring Boot 3 + H2 (development)
- Frontend: React + TypeScript + Vite (served with nginx after build)
- Deploy locally with Docker Compose

## Build & run

```bash
# from repository root
docker compose up --build
```
Create a .env.local in /frontend 
inside -> VITE_API_BASE=http://localhost:8080


Frontend: http://localhost:5173

Backend API: http://localhost:8080

H2 Console (DB): http://localhost:8080/h2-console

### Frontend usage

-Open http://localhost:5173
-Enter a long URL in the form and click “Raccourcir”
-The short URL will appear; click it to redirect

#### Backend architecture (Hexagonal)
| Layer            | Package                         | Purpose                                                                |
| ---------------- | ------------------------------- | ---------------------------------------------------------------------- |
| Domain Model     | `domain.model`                  | `UrlMapping`: represents URL and shortCode                             |
| Domain Service   | `domain.service`                | `ShortCodeGenerator`: generates unique short codes                     |
| Application      | `application`                   | `UrlService`: main business logic, create/resolve URLs, increment hits |
| Inbound Adapter  | `adapters.inbound.rest`         | `UrlController`: exposes REST endpoints                                |
| Outbound Adapter | `adapters.outbound.persistence` | `JpaUrlRepository`: persists UrlMapping in H2 (or any DB)              |

Why Hexagonal?

Separates business logic from frameworks and infrastructure

Makes it easy to replace DB (H2 → PostgreSQL) or expose another interface

Encourages clear dependencies: outer layers depend on inner layers only

##### Tests
Unit tests:

-ShortCodeGeneratorTest: validates short code generation, exception for invalid length
-UrlServiceTest: tests URL creation, collision handling, hits increment

Integration tests:

-UrlControllerIntegrationTest: end-to-end test for creating a short URL and redirect via REST API

Run tests:
-mvn test

Quick Test:
```bash
curl -X POST http://localhost:8080/api/urls \
  -H "Content-Type: application/json" \
  -d '{"longUrl":"https://example.org"}'
```
###### Future improvements

Frontend:

-Better error handling, validation, and E2E tests (Cypress/Playwright)

Backend:

-Replace H2 with PostgreSQL + migrations
-Full error handling and edge case coverage
-Metrics, logging, monitoring, and rate-limiting