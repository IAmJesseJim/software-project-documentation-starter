# Disaster Recovery

## Purpose and scope
This document defines how the project prepares for, responds to, and recovers from major disruptions affecting services, infrastructure, or data. Adapt and test all procedures before relying on them.

Include production applications, databases, file/object storage, cloud accounts, networks, identity systems, secrets, deployment tooling, and critical third-party services. Record exclusions and external recovery dependencies.

## Recovery objectives
- **Recovery Time Objective (RTO):** Maximum acceptable time to restore a service.
- **Recovery Point Objective (RPO):** Maximum acceptable period of data loss, measured from the disruption to the latest recoverable data.

| System/service | Criticality | RTO | RPO | Recovery priority | Owner |
|---|---|---|---|---|---|
| [System] | [Level] | [Duration] | [Duration] | [Order] | [Role/team] |

Targets must be approved and technically achievable.

## Scenarios
Consider provider or region outages, accidental deletion, corruption, ransomware, account compromise, network/DNS/identity failure, failed deployments, hardware loss, supplier failure, physical disasters, and loss of key operational personnel.

## Recovery strategy
| System/asset | Recovery method | Required resources | Dependencies | Runbook |
|---|---|---|---|---|
| [System] | [Restore/failover/rebuild] | [Resources] | [Dependencies] | [Link] |

Account for data consistency, credentials, encryption keys, network configuration, DNS, certificates, integrations, and software versions.

## Roles
| Role | Responsibility | Primary contact | Alternate |
|---|---|---|---|
| Recovery lead | Coordinates recovery and decisions | [Contact] | [Contact] |
| Technical recovery | Restores systems and infrastructure | [Contact] | [Contact] |
| Data recovery | Restores and validates data | [Contact] | [Contact] |
| Communications | Updates stakeholders | [Contact] | [Contact] |
| Security/privacy | Assesses security and personal-data impact | [Contact] | [Contact] |

Keep sensitive contact details in an access-controlled location, not a public repository.

## Activation and recovery
1. Identify and confirm the disruption.
2. Assess severity, cause, scope, safety, and data impact.
3. Have the authorised role declare disaster recovery.
4. Contain further damage, data loss, or unauthorised access.
5. Notify the recovery team and affected stakeholders.
6. Prioritise systems according to business impact and dependencies.
7. Restore or rebuild using approved runbooks and known-good sources.
8. Validate data integrity, security, functionality, and service health.
9. Resume normal operations and monitor closely.
10. Record the timeline, decisions, impact, and improvement actions.

## Security, privacy, and communications
Use least privilege; protect backups, credentials, and keys; preserve evidence where compromise is suspected; assess personal-data impact; and follow security, privacy, and legal notification procedures. Communications should state confirmed impact, status, user actions, and the next update time. Avoid speculation and sensitive security details.

## Testing and maintenance
Test through tabletop exercises, restoration tests, infrastructure rebuilds, or failover simulations at a frequency based on criticality and risk. Record scope, participants, actual recovery time and point, validation results, gaps, owners, and due dates. Review after incidents, tests, architecture or supplier changes, and changes to recovery objectives.

## Completion criteria
Recovery is complete when critical services meet acceptance criteria, data integrity is validated, security controls are restored, monitoring and backups work, stakeholders are informed, and remaining risks are recorded.

## Related documents
`BACKUP-AND-RESTORE.md`, `RUNBOOKS.md`, `SECURITY.md`, `DATA-RETENTION.md`, `SLO-SLI.md`.
