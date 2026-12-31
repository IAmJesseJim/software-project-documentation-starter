# Risk Register

## Purpose
This register provides a consistent way to identify, assess, assign, monitor, and respond to risks that could affect project objectives. A risk is an uncertain event or condition that may affect outcomes.

## Principles
Identify risks early, assign an owner, assess consistently, define practical responses, monitor controls, and escalate risks outside agreed tolerance. Record accepted risks and who accepted them.

## Risk categories
Consider technical, security, privacy, data integrity, delivery, financial, legal, licensing, third-party, supply-chain, operational, infrastructure, accessibility, adoption, and reputational risks.

## Likelihood scale

| Rating | Description |
|---|---|
| 1 — Rare | Unlikely in the foreseeable project period. |
| 2 — Unlikely | Could occur but is not expected. |
| 3 — Possible | Has a reasonable chance of occurring. |
| 4 — Likely | Expected in many circumstances. |
| 5 — Almost certain | Expected to occur or already emerging. |

## Impact scale

| Rating | Description |
|---|---|
| 1 — Insignificant | Minimal disruption; normal work can address it. |
| 2 — Minor | Limited impact with a straightforward workaround. |
| 3 — Moderate | Noticeable effect on delivery, users, cost, or quality. |
| 4 — Major | Significant disruption or failure of an important objective. |
| 5 — Severe | Critical impact, such as major data loss, serious harm, or project failure. |

## Scoring
`Risk score = Likelihood × Impact`

| Score | Rating | Typical response |
|---|---|---|
| 1–4 | Low | Monitor through normal processes. |
| 5–9 | Moderate | Assign owner and proportionate mitigation. |
| 10–16 | High | Prioritise response and review frequently. |
| 17–25 | Critical | Escalate promptly and agree immediate action. |

Use judgement as well as scores. Low-likelihood events with catastrophic consequences may still require urgent treatment.

## Risk register

Assign stable identifiers such as `RISK-001`. Describe each risk as cause, uncertain event, and impact.

| ID | Risk statement | Category | Likelihood | Impact | Score | Response | Owner | Status | Review date |
|---|---|---|---:|---:|---:|---|---|---|---|
| RISK-001 | [Because of X, Y may happen, causing Z.] | [Category] | [1–5] | [1–5] | [L×I] | [Response] | [Owner] | [Open] | [YYYY-MM-DD] |

Do not treat placeholder rows as assessed project risks.

## Response strategies
- **Avoid:** Change the plan to eliminate the risk or cause.
- **Mitigate:** Reduce likelihood or impact.
- **Transfer/share:** Allocate or share consequences through an appropriate arrangement.
- **Accept:** Acknowledge and monitor the risk, with approval where required.

Each response should identify actions, owners, deadlines, and evidence of completion.

## Detailed risk template
- **ID/title:** [Identifier and title]
- **Description:** [Cause, event, impact]
- **Affected objectives:** [Objectives]
- **Inherent likelihood/impact:** [Before controls]
- **Existing controls:** [Controls]
- **Residual likelihood/impact:** [After controls]
- **Response strategy:** [Avoid/mitigate/transfer/accept]
- **Action plan:** [Actions]
- **Owner and due date:** [Owner; YYYY-MM-DD]
- **Triggers:** [Warning signs]
- **Contingency:** [What to do if it occurs]
- **Status and last reviewed:** [Status; date]

## Issues and assumptions
A risk that occurs may become an issue. Track it through the issue or incident process and link it to the original risk. Record assumptions that could create risks if they prove false.

## Review and escalation
Review on a cadence suitable for the project's risk. Reassess after incidents, near misses, scope or supplier changes, new security/compliance concerns, triggered warnings, or ineffective/overdue mitigations. Escalate critical risks and those outside the owner's authority.

## Closure
Close a risk when it no longer applies, exposure is eliminated, or it is formally accepted and transferred to an appropriate ongoing process. Record reason and date.

## Related documents
`ROADMAP.md`, `PROJECT IMPLEMENTATION.md`, `SECURITY.md`, `DISASTER-RECOVERY.md`, `RUNBOOKS.md`, `DECISION-RECORDS.md`.
