# Dependency Management

## Purpose and scope
This document defines how third-party and internal dependencies are selected, declared, updated, audited, and removed. It applies to runtime, development, testing, build, deployment, and infrastructure dependencies.

## Principles
- Prefer maintained dependencies with a clear purpose.
- Minimise unnecessary or overlapping dependencies.
- Review security, licensing, compatibility, maintenance, and operational risks.
- Use ecosystem-appropriate version constraints and lockfiles.
- Protect registry credentials and never commit secrets.

## Adding a dependency
Assess:
1. **Need:** What requirement does it satisfy? Can existing platform capabilities do the job?
2. **Maintenance:** Is it actively maintained, documented, and supported?
3. **Security:** Are there known vulnerabilities or risky installation behaviours?
4. **Licence:** Is its licence compatible with intended use and distribution?
5. **Compatibility:** Does it support the project's runtimes, platforms, and dependencies?
6. **Quality:** Are tests, provenance, release practices, and documentation credible?
7. **Cost and lock-in:** Does it create financial or operational dependencies?
8. **Alternatives:** Is there a safer or better-supported option?

Record significant choices in an ADR where appropriate.

## Declaration and locking
- Use the ecosystem's standard dependency manifest.
- Commit lockfiles where recommended and useful for reproducible installs.
- Distinguish direct from transitive dependencies where possible.
- Document manually installed tools and their sources/versions.
- Exclude development-only dependencies from production artifacts where feasible.

This template is language-agnostic; each project must follow the conventions of its own ecosystem.

## Updates
Review updates regularly and when advisories are published. Review release notes, compatibility, breaking changes, lockfile changes, and transitive updates. Run relevant tests and security checks before merging. Automated update tools do not replace human review.

## Vulnerabilities
1. Identify affected components and deployed versions.
2. Assess exploitability and impact in context.
3. Follow `SECURITY.md` for private reporting and coordination.
4. Find a patched version, mitigation, or removal path.
5. Test and deploy the remediation according to urgency.
6. Record resolution and required communication.

Do not publish sensitive exploit details before following the project's disclosure process.

## Licence compliance
Identify each dependency's licence, confirm compatibility, preserve required notices, and update `THIRD-PARTY-NOTICES` where necessary. Escalate unclear or restrictive terms for review. Public source availability does not imply a permissive licence.

## Supply-chain security
Where feasible, use trusted registries, verify package identity and integrity, protect publishing credentials, review provenance, scan dependencies, and generate an SBOM when appropriate. Review unexpected install scripts, maintainer changes, and release anomalies.

## Removing dependencies
Confirm the dependency is unused; remove related code and configuration; update manifests, lockfiles, and notices; then test builds and runtime behaviour. Assess whether removal changes public interfaces or supported functionality.

## Inventory

| Dependency | Purpose | Version/constraint | Scope | Licence | Owner | Reviewed |
|---|---|---|---|---|---|---|
| [Name] | [Purpose] | [Version] | [Runtime/dev/test] | [Licence] | [Owner] | [YYYY-MM-DD] |

A manifest, lockfile, or SBOM may be the primary inventory if it provides sufficient information.

## Exceptions
Record accepted vulnerabilities, unmaintained dependencies, licence uncertainty, or unavailable patches with rationale, owner, mitigation, and review/expiry date.

## Related documents
`THIRD-PARTY-NOTICES`, `SECURITY.md`, `AUTHENTICATION & SECURITY.md`, `TESTING & QA.md`, `CHANGELOG.md`, `VERSIONING.md`.
