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
Use the dependency manifest and lockfile for the project's language and package manager.

```bash
npm ci
```

Replace this with the actual command for the selected stack. Common dependency manifests are:

| Language | Dependency manifest | Lockfile or resolved dependency file | Package manager examples |
|---|---|---|---|
| Python | `requirements.txt` or `pyproject.toml` | `requirements.txt` may be pinned directly; `uv.lock`, `poetry.lock`, or `Pipfile.lock` may be used by the selected tool | pip, uv, Poetry, Pipenv |
| JavaScript / TypeScript | `package.json` | `package-lock.json`, `yarn.lock`, or `pnpm-lock.yaml` | npm, Yarn, pnpm |
| Java | `pom.xml` (Maven) or `build.gradle` / `build.gradle.kts` (Gradle) | Maven: `pom.xml`; Gradle: `gradle.lockfile` or dependency locks | Maven, Gradle |
| C# / .NET | `*.csproj`, `*.fsproj`, or `packages.config` | `packages.lock.json` | NuGet, `dotnet` CLI |
| Go | `go.mod` | `go.sum` | `go` modules |
| Ruby | `Gemfile` | `Gemfile.lock` | Bundler |
| Rust | `Cargo.toml` | `Cargo.lock` | Cargo |
| PHP | `composer.json` | `composer.lock` | Composer |
| Swift | `Package.swift` | `Package.resolved` | Swift Package Manager |
| Dart / Flutter | `pubspec.yaml` | `pubspec.lock` | Dart Pub / Flutter |

For Python, `requirements.txt` is a valid dependency manifest and is used with pip, but it is not the only modern option; `pyproject.toml` is also commonly used for Python package metadata and dependencies.

The repository includes template copies of these manifests in the `dependencies/` directory:

- Python: `dependencies/requirements.txt` and `dependencies/pyproject.toml`
- JavaScript / TypeScript: `dependencies/package.json`
- Java: `dependencies/pom.xml` and `dependencies/build.gradle.kts`
- C# / .NET: `dependencies/App.csproj`
- Go: `dependencies/go.mod`
- Ruby: `dependencies/Gemfile`
- Rust: `dependencies/Cargo.toml`
- PHP: `dependencies/composer.json`
- Swift: `dependencies/Package.swift`
- Dart / Flutter: `dependencies/pubspec.yaml`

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
