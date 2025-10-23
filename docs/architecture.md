# Architecture Overview

- Spring Boot 3.3 (Java 21)
- Layers:
  - Domain (`com.example.inventory.domain`) — JPA entities
  - Repository (`com.example.inventory.repository`) — Spring Data JPA
  - Service (`com.example.inventory.service`) — business logic
  - Web (`com.example.inventory.controller`) — REST controllers, DTOs in `com.example.inventory.dto`
  - Security (`com.example.inventory.security`) — JWT auth, roles
  - Config (`com.example.inventory.config`) — CORS, ETag, logging, OpenAPI
- DB: SQL Server in prod via env vars; H2 fallback for dev/test
- Observability: Actuator, structured logs
- Docs: Swagger UI at `/swagger-ui`
