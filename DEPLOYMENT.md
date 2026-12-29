# Deployment Guide

## Purpose
Describe how the application is built, configured, released, verified, monitored, and rolled back.

## Deployment overview
- Application: [Name]
- Hosting platform: [Provider]
- Deployment model: [VM / container / serverless / managed]
- Environments: [Development / staging / production]
- Release owner: [Team]
- CI/CD platform: [Tool]

## Environments
| Environment | Purpose | Data | Access |
|---|---|---|---|
| Development | Engineering | Synthetic/local | Developers |
| Staging | Release verification | Synthetic/sanitized | Authorized team |
| Production | Live service | Production data | Restricted operators |

## Prerequisites
List required permissions, infrastructure, DNS, TLS, secrets, databases, storage, queues, and provider accounts.

## Build and release
Document reproducible build commands, artifact names, versioning, checksums, image tags, and retention.

Example only:
```bash
npm ci
npm run lint
npm test
npm run build
```

Release procedure:
1. Confirm version and approved changes.
2. Verify CI checks and reviews.
3. Confirm backups and migration compatibility.
4. Apply infrastructure and database changes in the approved order.
5. Deploy the application artifact.
6. Run health checks and smoke tests.
7. Monitor logs, metrics, errors, and critical journeys.
8. Record the release and follow-up actions.

## Configuration and secrets
Document variable names and secret sources, never secret values. Separate credentials by environment.

## Migrations, rollback, and recovery
Explain migration ordering, backward compatibility, backfills, rollback triggers, decision ownership, previous artifact availability, and database recovery. Application rollback does not necessarily reverse data changes safely.

## Post-deployment checklist
- [ ] Health checks pass.
- [ ] Authentication and authorization work.
- [ ] Critical workflows pass.
- [ ] Database, queues, and integrations are healthy.
- [ ] Error rates and latency meet targets.
- [ ] Monitoring and alerts are active.

## Release record
| Field | Value |
|---|---|
| Version / commit | [Identifier] |
| Environment | [Environment] |
| Deployment time | [Timestamp and timezone] |
| Deployed by | [Name/team] |
| Result | [Success / rolled back] |
| Notes | [Details] |
