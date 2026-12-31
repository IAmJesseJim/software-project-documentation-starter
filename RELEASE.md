# Release Process

## Purpose
This document defines how releases are prepared, validated, approved, published, and communicated. Adapt it for the project's delivery model.

## Principles
- Release reviewed and validated changes.
- Keep artifacts traceable to source commits and pull requests.
- Protect signing keys, credentials, and deployment secrets.
- Communicate changes, known issues, and upgrade requirements.
- Prefer reproducible builds and deployments.

## Roles

| Responsibility | Role/team |
|---|---|
| Release coordination | [Role/team] |
| Technical approval | [Role/team] |
| Quality assurance | [Role/team] |
| Security review, if required | [Role/team] |
| Publication and communication | [Role/team] |
| Rollback decision | [Role/team] |

## Release types
Define the project's use of major, minor, patch, pre-release (alpha/beta/RC), and hotfix releases.

## Preparation
- Confirm release scope, target version, and release owner.
- Identify included issues, pull requests, and commits.
- Review blockers, high-impact defects, dependencies, and security advisories.
- Prepare changelog, release notes, documentation, and migration guidance.
- Confirm configuration, infrastructure, and data migration requirements.
- Define rollback/recovery steps and acceptance criteria.

## Release checklist

### Validation
- [ ] Automated tests pass.
- [ ] Relevant manual and regression tests pass.
- [ ] Build artifacts are produced and checked.
- [ ] Required security and accessibility checks are complete.
- [ ] Compatibility and configuration have been checked.
- [ ] Known issues are documented.
- [ ] Backup and recovery readiness is confirmed for stateful systems.

### Approval and publication
- [ ] Required reviews and approvals are complete.
- [ ] Version follows `VERSIONING.md`.
- [ ] Artifacts are traceable to source.
- [ ] Signing/provenance requirements are met where applicable.
- [ ] Release tag is created using the agreed convention.
- [ ] Release notes and documentation are published.
- [ ] Users and stakeholders are notified where appropriate.

### Post-release
- [ ] Deployment or distribution completed successfully.
- [ ] Health checks and core user journeys are verified.
- [ ] Logs, metrics, and error reports are reviewed.
- [ ] Support owners are informed.
- [ ] Follow-up issues are recorded and assigned.
- [ ] Rollback is performed if acceptance criteria are not met.

## Procedure
1. Freeze and confirm release scope.
2. Update version metadata, changelog, and release notes.
3. Build artifacts using the documented process.
4. Run required validation.
5. Obtain approvals.
6. Tag and publish artifacts.
7. Deploy or distribute through the approved channel.
8. Verify service health and key functionality.
9. Communicate release notes and known issues.
10. Record the outcome and follow-up work.

Complete project-specific commands and steps before operational use. Never run unverified example commands in production.

## Rollback and failed releases
Define rollback triggers, decision authority, rollback steps, data migration limitations, communications, and incident recording. Do not assume reverting application code reverses database or infrastructure changes. See `RUNBOOKS.md` and `DISASTER-RECOVERY.md` where applicable.

## Hotfixes
Urgent fixes must remain traceable, reviewed, tested, and documented. Record why the normal cadence was bypassed and identify follow-up work.

## Release record

| Field | Value |
|---|---|
| Version | [Version] |
| Release date | [YYYY-MM-DD] |
| Source commit | [Hash] |
| Release owner/approvers | [Roles/names] |
| Artifacts | [Links/identifiers] |
| Channel | [Channel] |
| Known issues | [Links/summary] |
| Outcome | [Successful/rolled back/partial] |

## Related documents
`VERSIONING.md`, `CHANGELOG.md`, `DEPLOYMENT.md`, `RUNBOOKS.md`, `TESTING & QA.md`, `SECURITY.md`.
