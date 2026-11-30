# Add unit tests for UsageCalculator

Size: S · Labels: tests, backend

`UsageCalculator` turns quarter-hour readings into a daily total and a completeness status, but has no tests.

Acceptance criteria
- Unit tests (JUnit 5) cover `calculate`, `startOfDay` and `endOfDay`
- Tests cover realistic days for Dutch meters, including edge cases you think matter
- If a test exposes a bug, fix the bug in the same PR and explain it in the PR description
- `mvn verify` is green
