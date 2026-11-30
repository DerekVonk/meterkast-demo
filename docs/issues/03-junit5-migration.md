# Migrate remaining JUnit 4 tests to JUnit 5

Size: S · Labels: tests, dependencies, backend

Acceptance criteria
- No `org.junit.Test` / `org.junit.Assert` imports remain
- `junit` and `junit-vintage-engine` are removed from the POM
- Same number of tests run before and after
