# Decision Records

## Purpose
This document explains how the project records significant technical, architectural, product, and operational decisions. Individual records are stored in [`docs/decisions/`](docs/decisions/).

## What to record
Create a decision record when a decision has meaningful long-term effects, introduces or removes major technology, establishes important API/data/security/integration contracts, creates material operational or compliance consequences, is difficult to reverse, or establishes a project-wide convention. Routine, easily reversible implementation details do not normally need records.

## Statuses
- **Proposed:** Under discussion, not approved.
- **Accepted:** Approved for implementation or use.
- **Rejected:** Considered but not selected.
- **Superseded:** Replaced by a later decision.
- **Deprecated:** No longer recommended but may remain in use during transition.

Keep rejected and superseded records as historical context. Update their status and link to replacement records rather than deleting them.

## Naming and numbering
Use sequential identifiers and filenames such as `ADR-0001-short-title.md`. Do not reuse identifiers. Use lowercase kebab-case in the title portion and keep each record focused on one decision.

## Record structure
Use `docs/decisions/ADR-TEMPLATE.md`. A record should normally include:
1. Title and identifier.
2. Status, date, and decision owners.
3. Context and problem statement.
4. Decision drivers and constraints.
5. Options considered.
6. Decision and rationale.
7. Consequences, trade-offs, and risks.
8. Follow-up actions.
9. References and related decisions.

## Creating and reviewing a record
1. Confirm the decision meets the criteria above.
2. Copy the ADR template and assign the next identifier.
3. Describe context and constraints before the selected option.
4. Record realistic alternatives, including doing nothing where relevant.
5. Explain the rationale and trade-offs.
6. Identify risks and follow-up work.
7. Submit for review by relevant maintainers or stakeholders.
8. Update the status after the decision is made.
9. Link the record from related technical documentation where useful.

## Changing a decision
For a materially different decision, create a new record, link it to the previous record, and mark the earlier record `Superseded`. Explain why the context changed and update implementation documentation. Minor clarifications that do not change the decision may be made in the existing record through normal review.

## Decision authority

| Decision area | Reviewer/approver |
|---|---|
| Architecture and technology | [Role/team] |
| Security and privacy | [Role/team] |
| Data and API contracts | [Role/team] |
| Product and user experience | [Role/team] |
| Operations and infrastructure | [Role/team] |
| Project-wide standards | [Role/team] |

Adapt this table to the project's governance. Seek specialist review for material security, privacy, legal, or compliance implications.

## Directory structure
```text
docs/
└── decisions/
    ├── README.md
    └── ADR-TEMPLATE.md
```
Add decision records alongside these files using the naming convention above.

## Related documents
`ARCHITECTURE.md`, `DESIGN.md`, `DEPENDENCY-MANAGEMENT.md`, `RISK-REGISTER.md`, `CHANGELOG.md`.
