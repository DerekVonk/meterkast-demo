# Add integration tests for the meter REST API

Size: M · Labels: tests, backend

`MeterController` has no tests at all.

Acceptance criteria
- Integration tests for every endpoint under `/api/meters`, including error responses (400/404)
- Tests use the seeded demo data or their own test data, and do not depend on test order
- `mvn verify` is green
