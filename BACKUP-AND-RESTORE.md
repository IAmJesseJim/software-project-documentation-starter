# Backup and Restore

## Purpose
Defines how project data and system state are backed up, protected, retained, tested, and restored. A successful backup job does not prove that restoration will work.

## Scope and inventory
Identify databases, transaction logs, uploaded files, object storage, configuration, infrastructure definitions, critical artifacts, and other persistent assets. Protect encryption keys and secrets through a separate secure process. Source control is not a backup of production data or secrets.

| Asset/system | Owner | Backup method | Criticality | RPO | Restore procedure |
|---|---|---|---|---|---|
| [Asset] | [Role/team] | [Method] | [Level] | [Duration] | [Link] |

## Backup policy
| Setting | Project policy |
|---|---|
| Frequency | [Schedule] |
| Type | [Full/incremental/differential/continuous] |
| Retention | [Duration] |
| Storage location | [Approved location/region] |
| Secondary/offline copy | [Method, if applicable] |
| Encryption | [At-rest/in-transit requirements] |
| Access control | [Roles/approval] |
| Monitoring | [Alerts/owner] |
| Verification | [Integrity and restore tests] |

Set values based on business needs, RPO/RTO, sensitivity, cost, and applicable obligations.

## Security controls
Encrypt backups where appropriate; restrict access; separate backup administration from ordinary production access where feasible; protect keys independently; use immutable, offline, or isolated copies where justified; monitor jobs; and audit access, deletion, and restoration. Never put credentials or private keys in this document or source control.

## Backup execution
1. Confirm the target and approved configuration.
2. Check destination availability and capacity.
3. Run the approved backup process.
4. Confirm completion and expected metadata.
5. Verify integrity using supported checks.
6. Record timestamp, source, version, and result.
7. Alert the owner if the job fails or is incomplete.

## Restore procedure
1. Obtain authorisation and identify scope and target.
2. Select a known-good backup from before the failure or corruption.
3. Validate integrity, age, compatibility, and required keys.
4. Prepare an isolated restore environment and prevent unintended writes.
5. Restore using the system-specific runbook.
6. Reconcile logs or incremental backups in the correct order.
7. Validate counts, consistency, relationships, and application correctness.
8. Run smoke tests, access checks, and critical user journeys.
9. Resume traffic only after required approval.
10. Record source backup, timestamps, actions, results, and any data loss.

Never overwrite production data or restore over an active environment without an approved change and recovery plan.

## Point-in-time recovery
Document the available recovery window, log/snapshot frequency, timestamp and time-zone handling, consistency guarantees, recovery steps, and treatment of transactions after the recovery point.

## Testing and failures
Test restoration regularly according to criticality. Record backup source, restore duration, recovered data point, validation, issues, and corrective actions. On failure, alert the owner, assess RPO/retention impact, retry or use an approved alternative, investigate recurrence, and escalate any period without a valid recoverable backup.

## Retention and disposal
Follow `DATA-RETENTION.md`, legal holds, and approved retention periods. Expire or securely destroy backups using approved methods. Account for deleted data persisting in backup sets and prevent its unintended reintroduction during restore.

## Restore record
| Field | Value |
|---|---|
| Restore ID / incident | [Reference] |
| Approver / operator | [Role/name] |
| System and environment | [System] |
| Backup identifier and time | [Identifier/timestamp] |
| Restore start/end | [Timestamps/time zone] |
| Recovered data point | [Timestamp] |
| Validation result | [Result] |
| Follow-up | [Actions] |

## Related documents
`DISASTER-RECOVERY.md`, `DATA-RETENTION.md`, `RUNBOOKS.md`, `SECURITY.md`, `SLO-SLI.md`.
