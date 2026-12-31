# Versioning

## Purpose
This document defines how the project assigns and communicates version numbers. Consistent versioning helps users understand the significance of changes and assess compatibility.

## Versioning scheme
Choose one scheme and document it here. Semantic Versioning (SemVer) is often suitable for libraries and APIs. Its format is `MAJOR.MINOR.PATCH`:
- **MAJOR:** Incompatible public API or behaviour changes.
- **MINOR:** Backward-compatible functionality.
- **PATCH:** Backward-compatible bug fixes.

Pre-release identifiers and build metadata may be appended, for example `2.1.0-rc.1` or `2.1.0+build.45`. Not every product needs SemVer; applications, services, firmware, and release-train products may need additional conventions.

## Project policy

| Item | Project decision |
|---|---|
| Versioning scheme | [e.g. SemVer 2.0.0] |
| Current version | [Version] |
| Source of truth | [Manifest, tag, release system, etc.] |
| Pre-release format | [alpha/beta/rc convention] |
| Versioned components | [Whole product/packages/services/APIs] |
| Compatibility policy | [Policy] |

## Increment rules
For SemVer, increment PATCH for compatible fixes, MINOR for compatible features, and MAJOR for incompatible public changes. Use pre-release identifiers for unstable previews. Define what constitutes the public API for this project.

## Consistency
Keep version information aligned across manifests, runtime metadata, release tags, installers, artifacts, and documentation. Prefer a single authoritative version source where possible.

## Tags and releases
Use a consistent tag convention, such as `v1.2.3`, if Git tags represent releases. Published tags should be immutable. Correct a mistaken release through a documented replacement or follow-up process rather than silently moving a published tag.

## Workflow
1. Identify changes included in the release.
2. Classify them as breaking changes, features, or fixes.
3. Select the appropriate version increment.
4. Update the authoritative version source.
5. Verify generated artifacts and metadata.
6. Create the release tag and publish release notes.
7. Document migration and compatibility requirements.

## Exceptions
Document independently versioned components, APIs, services, and products. Do not imply that every component shares one version if it does not.

## Related documents
`CHANGELOG.md`, `RELEASE.md`, `DEPRECATION-POLICY.md`, and `COMPATIBILITY.md`.
