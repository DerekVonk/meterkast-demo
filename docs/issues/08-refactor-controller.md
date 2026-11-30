# Refactor MeterController

Size: M · Labels: refactoring, backend

The controller contains validation, parsing and error handling that is duplicated across endpoints.

Acceptance criteria
- Controller only maps HTTP to service calls
- Validation lives in one place and is consistent across endpoints
- Errors are handled centrally with a consistent error body
- Constructor injection instead of field injection
- API contract (paths, status codes, JSON fields) stays the same
