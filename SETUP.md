# Development Setup

## 1. Purpose
This guide helps a developer **prepare a machine, configure the project, and run it locally**. A new contributor should be able to follow it without relying on undocumented knowledge.

## 2. Prerequisites
List supported operating systems and exact required versions.

| Dependency | Required version | Verification |
|---|---|---|
| Git | [Version] | `git --version` |
| Runtime | [e.g. Node.js 22.x] | `node --version` |
| Package manager | [e.g. npm] | `npm --version` |
| Database | [e.g. PostgreSQL 16] | `psql --version` |

Include optional tools and platform-specific notes.

## 3. Clone the repository
```bash
git clone [repository-url]
cd [repository-directory]
```

## 4. Install dependencies
Use the package manager and lockfile committed by the project.

```bash
npm ci
```

Replace this with the actual command for the selected stack.

## 5. Environment configuration
Create a local environment file from the safe example template:

```bash
cp .env.example .env
```

Document variable names, purpose, and whether they are required. Never include real secret values.

| Variable | Required | Example placeholder | Purpose |
|---|---|---|---|
| `APP_ENV` | Yes | `development` | Runtime environment |
| `DATABASE_URL` | Yes | `postgresql://...` | Database connection |
| `APP_SECRET` | Yes | `<generate-locally>` | Application secret |

Explain how to generate local secrets and where approved credentials are obtained.

## 6. Database setup
Document database creation, migrations, seed data, and local reset steps. Clearly warn before any destructive reset command.

## 7. Run the application
```bash
npm run dev
```
List expected local URLs, ports, test accounts (only safe local fixtures), and how to stop services.

## 8. Run background services
Document queues, schedulers, caches, mail catchers, object storage emulators, or other required services.

## 9. Common platform notes
Include differences for macOS, Windows, and Linux, including shell commands, permissions, native dependencies, and supported versions.

## 10. Troubleshooting
Link to `DEBUGGING.md` and include setup-specific problems such as port conflicts, dependency installation, database connectivity, and environment variables.

## 11. Verification
- [ ] Dependencies install successfully.
- [ ] Environment variables are configured.
- [ ] Database migrations complete.
- [ ] Application starts.
- [ ] Health check or landing page responds.
- [ ] Tests can run locally.

## 12. Updating your environment
Explain how to pull changes, reinstall dependencies when lockfiles change, apply migrations, and handle breaking setup changes.
