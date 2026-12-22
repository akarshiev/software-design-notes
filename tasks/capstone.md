# Capstone: course enrollment

Use any programming language to implement a course catalog, seat limits, enrollment, cancellation, pricing, and notifications.

## Acceptance criteria

- A student cannot have two active enrollments in the same course.
- Concurrent requests for the last seat cannot exceed capacity. Explain the persistence mechanism that enforces this.
- Notification failures do not erase a successful enrollment. Specify retries and duplicate-delivery handling.
- Support regular and scholarship pricing using integer minor currency units.
- Document cancellation states and refund rules.

## Deliverables

Provide code, execution instructions, tests, CRC cards, class and sequence diagrams, a 4+1 sketch, two ADRs, and three measurable quality scenarios. Justify at least two patterns through concrete requirements and explain one pattern you chose to omit.

Check duplicate enrollment, full courses, repeated requests, concurrent requests, notification failure, and cancellation. Record ten review findings ordered by risk.
