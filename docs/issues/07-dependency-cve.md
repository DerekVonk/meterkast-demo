# Fix critical vulnerability reported by the dependency scanner

Size: S · Labels: security, dependencies

The dependency scanner reports a critical CVE in one of the backend's direct dependencies.

Acceptance criteria
- Identify the vulnerable dependency and the CVE
- Upgrade (or replace) it so the scanner no longer reports it
- Report output in the PR still works the same
