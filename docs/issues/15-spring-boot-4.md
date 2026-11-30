# Upgrade the backend from Spring Boot 3 to Spring Boot 4.2

Size: L · Labels: dependencies, backend

Follow-up to issue 04. Once the backend runs on the latest Spring Boot 3.x, move it to the current
major release, Spring Boot 4.2.

Acceptance criteria
- Spring Boot 4.2 and the Spring Framework / Spring Security versions it manages
- Follow the official Spring Boot 4 migration guide; list in the PR which of its steps applied to this codebase
- No deprecated APIs or deprecated starters left in use
- Application starts, seeded data loads, all endpoints behave as before (same paths, status codes and JSON)
- `mvn verify` is green and there are no new deprecation warnings
