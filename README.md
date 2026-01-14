# WhatsApp Webhook API (Assignment)

A production-style backend service built using Spring Boot that ingests WhatsApp-like webhook messages exactly once, validates HMAC signatures, stores messages in SQLite, and exposes analytical and operational endpoints.

---

## Tech Stack
- Java (Spring Boot)
- SQLite
- Docker & Docker Compose
- Micrometer + Prometheus
- Maven

---

## How to Run (Docker)

```bash
docker compose up -d --build

## The API will be available at:
http://localhost:8000

## Environment Variables
Variable - Description
WEBHOOK_SECRET - Secret used for HMAC-SHA256 verification
DATABASE_URL - SQLite JDBC URL

##Example (used in docker-compose):
WEBHOOK_SECRET=testsecret
DATABASE_URL=jdbc:sqlite:/data/app.db

##Endpoints
Health
   GET /health/live
   GET /health/ready
Webhook
   POST /webhook
       Requires X-Signature header (HMAC-SHA256)
Messages
   GET /messages
       Supports pagination and filters
Stats
   GET /stats
Metrics
   GET /actuator/prometheus

## Design Decisions
Idempotency enforced via message_id primary key in SQLite.
HMAC verification implemented using raw request payload and shared secret.
SQLite chosen for simplicity and portability.
Readiness probe fails if DB or secret is missing.
Structured JSON logs emitted per request.

## Setup Used
IntelliJ IDEA
Docker Desktop
ChatGPT (for guidance)


```bat
git add .
bat
Copy code
git commit -m "Initial submission: WhatsApp webhook API"
