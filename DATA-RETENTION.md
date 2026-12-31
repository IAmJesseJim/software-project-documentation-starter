# Data Retention

## Purpose
Defines how the project determines how long data is kept, archived, deleted, or anonymised. This is a template, not legal advice. Retention periods must be assessed against actual purposes, jurisdictions, contracts, and applicable requirements. Do not treat placeholders as approved periods.

## Scope
Consider account/profile data, customer and supplier records, transactions, uploads, logs, analytics, support communications, exports, archives, replicas, and backups.

## Principles
- Collect and retain data only for defined purposes.
- Keep data accurate and protected.
- Retain only as long as necessary or legally required.
- Apply rules to primary systems and known copies.
- Restrict access to archived data.
- Document deletion, anonymisation, and legal-hold exceptions.

## Retention schedule
| Data category | Purpose | System/location | Retention period | Trigger | Disposal method | Owner |
|---|---|---|---|---|---|---|
| [Category] | [Purpose] | [System] | [Approved period] | [Event/date] | [Delete/anonymise/archive] | [Owner] |

Triggers may include account closure, contract termination, transaction completion, last activity, expiry of a legal obligation, or support-case resolution.

## Setting retention periods
Consider the original purpose, legal/regulatory/tax/employment/contractual obligations, user expectations and rights, fraud and dispute needs, operational requirements, sensitivity, and harm from retention. Record the basis and approving owner.

## Deletion and anonymisation
1. Identify data and known locations or copies.
2. Check for valid legal holds or approved exceptions.
3. Confirm the request or deletion is authorised.
4. Apply the process to primary systems and relevant downstream stores.
5. Record completion without retaining unnecessary personal data.
6. Ensure backup copies expire under the documented lifecycle.
7. Prevent deleted data being reintroduced through restore or synchronisation.

Anonymised data should not reasonably identify a person when combined with other available information. Pseudonymised data may still be personal data.

## Backups, archives, and legal holds
Document how retention applies to backups, snapshots, logs, exports, and archives. If immediate deletion from immutable backups is not feasible, define the limited retention window, access restrictions, and safeguards against reintroduction. Legal holds must be authorised, scoped, periodically reviewed, and released when no longer required. Record authority, reason, affected data, owner, and review date in an access-controlled system.

## Responsibilities
| Role | Responsibility |
|---|---|
| Data owner | Defines purpose and proposes retention |
| Privacy/legal contact | Reviews obligations where required |
| System owner | Implements retention and deletion |
| Security/operations | Protects archives and deletion processes |
| Project leadership | Approves policy and exceptions |

## Monitoring and review
Maintain proportionate evidence of retention jobs, deletion requests, exceptions, failures, and reviews. Investigate failed deletion jobs. Review when data use, systems, vendors, jurisdictions, or applicable obligations change.

## Related documents
`PRIVACY.md`, `BACKUP-AND-RESTORE.md`, `SECURITY.md`, `AUTHENTICATION & SECURITY.md`, `INTEGRATIONS.md`.
