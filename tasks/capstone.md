# Capstone project. Course enrollment

A training center offers courses with limited seats. Students can choose a course, enroll, and cancel later. Build the workflow in a language of your choice. Use one course with two seats as your first test case.

## Expected behavior

1. Ali enrolls and one seat remains. A second attempt by Ali leaves the seat count unchanged and creates no additional active enrollment.
2. Dilorom and Madina request the last seat concurrently. Only one succeeds. Explain which persistence operation prevents both requests from claiming it.
3. A confirmed student cancels and a seat becomes available. Define whether and how that student can re-enroll, then check your rule.
4. A notification failure leaves a confirmed enrollment in place. Define when to retry and how to avoid sending the same message twice.
5. Support regular and scholarship pricing with integer minor currency units. Demonstrate both prices and your cancellation refund policy with concrete amounts.

## Deliverables

- Code, execution instructions, and tests covering the cases above.
- CRC cards, a class diagram, an enrollment sequence diagram, and a 4+1 sketch.
- Two architecture decision records and three measurable quality scenarios. For example, specify how to measure latency with 100 concurrent requests.
- Justify two design patterns through the problems they solve. Explain one pattern you chose to omit.
- Review the design and record ten findings ordered by risk.
