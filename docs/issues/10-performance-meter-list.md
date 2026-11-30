# GET /api/meters gets slow as the number of meters grows

Size: M · Labels: performance, backend

Response time of the meter overview grows with the number of meters and readings.

Acceptance criteria
- Find and explain the cause in the PR
- The number of database queries for the overview no longer grows with the number of meters
- Response JSON stays the same
