# Service Level Objectives and Indicators (SLOs and SLIs)

## Purpose
Defines how the project measures reliability and sets internal objectives.

- **SLI (Service Level Indicator):** Quantitative measurement of a service attribute, such as successful request rate or latency.
- **SLO (Service Level Objective):** Target for an SLI over a defined measurement window.
- **SLA (Service Level Agreement):** External or contractual commitment that may include consequences if agreed targets are missed.

SLOs guide engineering and operational decisions; they do not automatically create contractual commitments. See `SLA.md` for customer-facing agreements.

## Services and user journeys
| Service/journey | User outcome | Criticality | Owner |
|---|---|---|---|
| [Service/journey] | [Outcome] | [Level] | [Role/team] |

Choose indicators that reflect user experience, not merely whether a server or process is running.

## SLI definitions
For each indicator, define event eligibility, numerator, denominator, source, aggregation, exclusions, and window.

| SLI | Definition | Data source | Measurement window | Owner |
|---|---|---|---|---|
| Availability | [Successful eligible operations / total eligible operations] | [Monitoring] | [Window] | [Owner] |
| Latency | [Share of eligible requests completed within threshold] | [Metrics] | [Window] | [Owner] |
| Error rate | [Failed eligible operations / total eligible operations] | [Metrics] | [Window] | [Owner] |

Other possible indicators include correctness, durability, freshness, job completion, and support responsiveness. Use only indicators that can be measured reliably.

## SLO targets
Targets must be based on user needs, observed performance, architecture, and the cost of reliability. Do not copy sample targets without assessment.

| Service/SLI | Approved target | Window | Alert threshold | Owner |
|---|---|---|---|---|
| [Service/SLI] | [Target] | [e.g. rolling 28 days] | [Threshold] | [Owner] |

Define whether each target is an average, percentile, ratio, or other statistic. Document low-traffic handling, maintenance, regional differences, and missing telemetry.

## Error budgets
For a ratio-based objective, a simple error-budget ratio is:

`Error budget = 1 − SLO target`

For example, an approved 99.9% availability objective permits an unavailability ratio of 0.1% of eligible service time. The corresponding time allowance depends on the measurement window and exclusions.

Define how the project responds when the budget is consumed: review incidents and trends, prioritise reliability work, consider pausing risky changes, communicate concerns, and define criteria for resuming normal change policy. Do not impose an automatic release freeze unless adopted by the project.

## Monitoring and alerting
Document metrics collection/storage, instrumentation and sampling limitations, thresholds and severity, notification channels, on-call ownership, dashboards, missing-data handling, and telemetry retention/access. Alerts should be actionable and have a clear owner and response.

## Reporting and review
Review performance at a cadence appropriate to the service. Reports should include SLI results, SLO attainment, remaining error budget, incidents, trends, capacity constraints, and corrective actions with owners and due dates. Revisit targets when user expectations, architecture, traffic, dependencies, or criticality change.

## Incident learning
After significant reliability incidents, review user impact, detection, response, recovery, and contributing factors. Focus on system improvements and actionable follow-up rather than blame.

## SLO record template
### [Service or user journey]
- **Owner:** [Role/team]
- **Objective:** [User outcome]
- **SLI:** [Precise measurement]
- **Target:** [Approved target]
- **Window:** [Measurement window]
- **Data source:** [Metric/log/monitor]
- **Exclusions:** [Explicit exclusions]
- **Alerting:** [Threshold and response]
- **Review cadence:** [Cadence]

## Related documents
`SLA.md`, `LOGGING & MONITORING.md`, `ERROR HANDLING.md`, `RUNBOOKS.md`, `DISASTER-RECOVERY.md`, `RISK-REGISTER.md`.
