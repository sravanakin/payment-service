# Payment Processing API | Enterprise-oriented reference project

**Original non-confidential demonstration. NOT production-certified or safe for real funds.**

## Architecture
Java 17, Spring Boot 3.3.5, REST, Spring Security OAuth2 JWT resource server, Spring Data JPA, PostgreSQL, Flyway, Docker, JUnit/Mockito/MockMvc, Actuator.

- `POST /api/payments` requires `payments.write` JWT scope, `Idempotency-Key` header, JSON `{"amount":1500.00,"currency":"INR"}`.
- `GET /api/payments/{id}` requires `payments.read` scope.
- `POST /api/payments/{id}/refund` requires `payments.write` scope.
- All operations simulate internal payment records. Refund changes status only.
- The service uses transactions, a unique idempotency constraint, optimistic locking for refunds, input validation, and sanitized API responses.
- Idempotency requests with the same key and payload replay the record sequentially; conflicting payload returns 409. Concurrent initial requests can return 409, not an automatic replay.

## Run locally
1. Install Java 17, Maven, Docker.
2. Set `DB_PASSWORD` securely and run `docker compose up -d`.
3. Set `DB_PASSWORD`, `JWT_ISSUER_URI` (your actual OAuth2/OIDC issuer), and run `mvn spring-boot:run`.
4. Configure an issuer with `payments.read` and `payments.write` scopes and supply a valid Bearer token.
5. `mvn test` uses H2 test DB and Spring Security test JWT; no external issuer is required.
6. `mvn package` builds the jar. `docker build -t payment-service .` builds the image after packaging.

## Before any real production deployment
- Integrate an actual payment service provider and implement authorization/capture/refund state machines.
- Add provider webhooks with signature validation, replay defense and reconciliation.
- Introduce persistent idempotency state machine and deterministic concurrency-safe replay.
- Add separate immutable financial ledger, outbox, and event-driven settlement/reconciliation.
- Add request correlation, audit trail, alerting, OpenTelemetry, secrets management, key rotation, TLS, rate limits and network policies.
- Add PostgreSQL Testcontainers tests, performance/load tests, security tests, disaster recovery and compliance review.
- Verify database migrations against target PostgreSQL and integrate with your real identity provider.

## Reference docs
https://docs.spring.io/spring-framework/reference/data-access/transaction/declarative.html
https://docs.spring.io/spring-boot/reference/actuator/index.html
https://docs.spring.io/spring-boot/reference/testing/testcontainers.html
