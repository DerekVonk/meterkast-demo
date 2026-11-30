# Upgrade the backend to Spring Boot 3

Size: L · Labels: dependencies, backend

We are on Spring Boot 2.7, which is out of OSS support.

Acceptance criteria
- Latest Spring Boot 3.x release, Java 17 or newer
- Application starts, seeded data loads, all endpoints behave as before
- Security configuration uses the current Spring Security style (no deprecated APIs)
- `mvn verify` is green and there are no new deprecation warnings
