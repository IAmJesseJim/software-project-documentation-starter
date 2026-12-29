# Project Glossary

## Purpose
Define product, domain, design, and engineering terms so contributors and stakeholders use language consistently.

## Terms
| Term | Definition | Example / context |
|---|---|---|
| Acceptance criteria | Conditions required for a requirement to be accepted. | A valid profile can be saved. |
| API | Defined interface for software components to communicate. | REST endpoint used by a client. |
| ADR | Architecture Decision Record documenting a technical decision and rationale. | Why PostgreSQL was selected. |
| Authentication | Verifying the identity of an actor. | Signing in. |
| Authorization | Determining what an authenticated actor may do. | Permission to edit a project. |
| CI/CD | Continuous Integration and Continuous Delivery/Deployment. | Automated test and release pipeline. |
| Idempotency | Repeating an operation has the same intended effect as doing it once. | Safe retry using an idempotency key. |
| Integration | Connection to another system. | Payment provider API. |
| Migration | Controlled database schema or data change. | Adding a column safely. |
| MCP | Model Context Protocol, connecting compatible AI applications to tools, resources, and prompts. | MCP server exposing approved tools. |
| Observability | Understanding system behavior from emitted telemetry. | Logs, metrics, traces. |
| PRD | Product Requirements Document. | Product goals and requirements. |
| RBAC | Role-Based Access Control. | Permissions assigned through roles. |
| SLO | Service-Level Objective, a target for a service-level indicator. | Availability target. |
| Tenant | Isolated customer, organization, or account boundary. | Tenant-owned users and records. |
| Webhook | HTTP callback notifying a system about an event. | Payment status notification. |

## Project-specific terms
Add domain entities, roles, workflow states, acronyms, and terms whose meaning differs from common usage.

## Naming guidance
Use one term per concept, define acronyms on first use in major documents, avoid unexplained shorthand, and update this glossary as domain language evolves.
