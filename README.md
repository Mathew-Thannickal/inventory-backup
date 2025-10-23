# Inventory Management API & Dashboard

A Spring Boot 3.3 application that provides a REST API and a simple web dashboard for inventory, products, orders, customers, and stock. Includes JWT auth, OpenAPI docs, and Docker packaging.

## Quick start

- Java 21 and Maven required.
- Copy `.env.example` to `.env` and adjust values.

```bash
mvn clean verify
java -jar target/inventory-0.0.1-SNAPSHOT.jar
```

Or with environment variables inline:

```bash
SERVER_PORT=8080 \
SPRING_DATASOURCE_URL="jdbc:h2:mem:inventory;MODE=MSSQLServer;DB_CLOSE_DELAY=-1" \
SPRING_DATASOURCE_USERNAME=sa \
SPRING_DATASOURCE_PASSWORD= \
java -jar target/inventory-0.0.1-SNAPSHOT.jar
```

## Environment variables

- `SERVER_PORT` (default `8080`)
- `SPRING_DATASOURCE_URL` (default H2 in-memory)
- `SPRING_DATASOURCE_USERNAME` (default `sa`)
- `SPRING_DATASOURCE_PASSWORD` (default empty)
- `CORS_ALLOWED_ORIGINS` (default `http://localhost:8888,https://*.webflow.io`)
- `JWT_SECRET` (set in prod; at least 32 chars)
- `JWT_EXPIRY_SECONDS` (default `3600`)

## Run

- Local dev (H2): `mvn spring-boot:run`
- Jar: `java -jar target/inventory-0.0.1-SNAPSHOT.jar`
- Docker: see below.

## Test

```bash
mvn -q -DskipITs=false clean verify
```

- Unit and slice tests run via Surefire.
- Integration tests named `*IT.java` run via Failsafe.

## API Docs

- OpenAPI JSON: `/v3/api-docs`
- Swagger UI: `/swagger-ui`

## Webflow usage

- Ensure CORS allows your Webflow site.
- Lightweight endpoints:
  - `GET /api/products/public`
  - `GET /api/products/{id}`
  - `GET /api/reports/summary`

Example fetch:

```javascript
fetch('/api/products/public')
  .then(r => r.json())
  .then(console.log)
```

## Docker

Build image and run:

```bash
docker build -t inventory:local .
docker run --rm -p 8080:8080 \
  -e SERVER_PORT=8080 \
  -e SPRING_DATASOURCE_URL="jdbc:h2:mem:inventory;MODE=MSSQLServer;DB_CLOSE_DELAY=-1" \
  inventory:local
```

For SQL Server, see `docker-compose.yml`.

## CI/CD

GitHub Actions workflow builds, tests, and publishes Docker image to GHCR on push to `main` when configured.
