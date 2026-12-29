# Database Documentation

## 1. Purpose
This document is the reference for the application's **data model and persistence layer**: entities, fields, relationships, constraints, indexes, migrations, retention, and operational practices.

## 2. Database overview
- **Engine:** [e.g. PostgreSQL]
- **Version:** [Version]
- **Hosting:** [Provider / self-hosted]
- **Environments:** [Development, staging, production]
- **Access method:** [ORM / query builder / SQL]
- **Migration tool:** [Tool]

## 3. Data modeling conventions
Specify naming conventions, primary key strategy, timestamps, soft deletion, nullability, enum strategy, currency precision, time zones, and audit fields.

Example conventions:
- Table and column names use `snake_case`.
- Primary keys use UUIDs unless a documented exception exists.
- Store timestamps in UTC; convert for display at the client boundary.
- Store monetary values using an exact decimal type, not floating point.

## 4. Entity relationship diagram
Illustrative only:
```mermaid
erDiagram
  USER ||--o{ PROJECT : owns
  PROJECT ||--o{ TASK : contains
  USER ||--o{ TASK : assigned
  USER {
    uuid id PK
    string email UK
    string password_hash
    datetime created_at
  }
  PROJECT {
    uuid id PK
    uuid owner_id FK
    string name
  }
  TASK {
    uuid id PK
    uuid project_id FK
    uuid assignee_id FK
    string title
    string status
  }
```

## 5. Schema reference
Document each table with its purpose and field definitions.

| Table | Column | Type | Constraints | Description |
|---|---|---|---|---|
| users | id | UUID | PK | User identifier |
| users | email | VARCHAR | Unique, not null | Login/contact address |
| users | created_at | TIMESTAMPTZ | Not null | Creation time |

Include foreign keys, unique constraints, check constraints, indexes, defaults, and deletion behavior.

## 6. Relationships and business invariants
Explain cardinality and rules that must always hold. Example: every task belongs to exactly one project; deleting a project follows the documented retention policy.

## 7. Migrations and seed data
Document how to create, review, apply, and roll back migrations. State whether production migrations are backward-compatible and how large data migrations are staged.

Example:
```bash
# Use the actual commands for the selected migration tool.
npm run db:migrate
npm run db:seed
```

## 8. Data lifecycle
Cover creation, updates, archival, deletion, retention, export, anonymization, and legal holds where applicable.

## 9. Backups and recovery
Specify backup frequency, encryption, retention, restore testing, recovery point objective (RPO), and recovery time objective (RTO).

## 10. Security and privacy
Document least-privilege database roles, encryption in transit/at rest, sensitive-field handling, audit access, and restrictions on production data in development.

## 11. Performance
Record important query patterns, indexes, pagination strategy, connection pooling, expected data volumes, and monitoring.

## 12. Change log
| Date | Migration / change | Reason | Compatibility notes |
|---|---|---|---|
| [Date] | [Change] | [Reason] | [Notes] |
