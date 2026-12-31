# Compatibility

## Purpose
Defines environments, platforms, versions, interfaces, and dependencies that the project supports and tests. Do not claim support solely because software appears to run; base claims on test and maintenance capacity.

## Support policy
| Area | Project policy |
|---|---|
| Operating systems | [Platforms/versions] |
| Browsers | [Browsers/versions] |
| Runtime/platform versions | [Versions] |
| Database engines/versions | [Versions] |
| Architectures | [e.g. x64, ARM64] |
| API compatibility | [Policy] |
| Mobile/desktop platforms | [Versions, if applicable] |
| End-of-support policy | [Policy/link] |
| Last reviewed | [YYYY-MM-DD] |

## Compatibility matrix
| Component | Minimum supported | Recommended/tested | Maximum or exclusions | Notes |
|---|---|---|---|---|
| [Operating system] | [Version] | [Version] | [Version] | [Notes] |
| [Runtime] | [Version] | [Version] | [Version] | [Notes] |
| [Browser] | [Version] | [Version] | [Version] | [Notes] |
| [Database] | [Version] | [Version] | [Version] | [Notes] |

Use `Not applicable` where appropriate. Distinguish supported, tested, and expected-to-work environments.

## Support labels
- **Supported:** Maintained under the project's stated support policy.
- **Tested:** Included in the validation matrix.
- **Compatible:** Expected to work but may not receive dedicated testing or support.
- **Deprecated:** Still available but scheduled or considered for removal.
- **Unsupported:** Not maintained or validated.

## APIs and integrations
Document supported API/protocol versions, authentication, payload formats, integration requirements, backward-compatibility guarantees, and version negotiation. Provide migration guidance for breaking changes in accordance with `DEPRECATION-POLICY.md`.

## Data, databases, and hardware
Document supported database engines, schema versions, migration requirements, import/export formats, and downgrade limitations. Where relevant, list processor architectures, memory/storage requirements, devices, peripherals, and known platform-specific limitations.

## Testing and upgrades
Maintain automated/manual compatibility tests for important environments. Prioritise by user adoption, business criticality, security support, and maintenance capacity. Before upgrades, review release notes, version constraints, migrations, backups, and deprecated functionality; test in a representative non-production environment where feasible.

## End of support
Announce affected versions, dates, upgrade paths, and security implications. Coordinate with release and deprecation policies.

## Reporting issues
Include product version, operating system, runtime, browser/device, relevant dependency versions, reproduction steps, expected/actual behaviour, and logs with secrets and personal data removed.

## Related documents
`VERSIONING.md`, `RELEASE.md`, `DEPRECATION-POLICY.md`, `TESTING & QA.md`, `DEPENDENCY-MANAGEMENT.md`.
