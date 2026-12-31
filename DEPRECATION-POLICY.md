# Deprecation Policy

## Purpose
This document defines how the project communicates, manages, and removes features, APIs, configuration options, integrations, and other supported functionality.

## Terminology
- **Deprecated:** Still available but discouraged and potentially scheduled for removal.
- **End of support:** No longer receives maintenance or support, though it may remain available.
- **Removed:** No longer available or supported.
- **Sunset date:** Announced date after which functionality is expected to be removed or disabled.
- **Replacement:** Recommended alternative, if one exists.

## Principles
- Prefer backward-compatible changes where practical.
- Communicate deprecations early and clearly.
- Provide migration guidance and reasonable transition time.
- Consider security, legal, operational, and maintenance needs.
- Do not silently remove supported functionality.

## Scope
This policy may cover APIs, SDKs, CLI commands, application features, configuration, environment variables, schemas, protocols, integrations, plugins, and supported platforms. Document any areas with separate policies.

## Deprecation process
1. Assess the reason, affected users, dependencies, and risks.
2. Obtain approval from the appropriate owner or maintainers.
3. Define the replacement, migration path, transition period, and removal criteria.
4. Announce the deprecation in relevant documentation and release notes.
5. Add warnings or deprecation metadata where technically appropriate.
6. Support migration and provide examples where practical.
7. Monitor usage and feedback where measurable and privacy-appropriate.
8. Remove through the normal review and release process.
9. Update the changelog, compatibility information, and documentation.

## Communication requirements
A notice should state the affected functionality, reason, effective version/date, planned removal date/version if known, replacement, migration steps, compatibility risks, and support route. Use multiple channels for high-impact changes.

## Transition periods
Choose transition periods based on impact, usage, release cadence, dependencies, contracts, and security risk. Urgent security or legal issues may require a shorter period; document the rationale, mitigation, and communications.

## Migration guidance
Where practical, provide before/after examples, replacement details, data migration and rollback steps, compatibility notes, and tools to identify usage of deprecated functionality.

## Notice template
```text
## Deprecation: [Feature or interface]
Status: Deprecated
Deprecated in: [Version/date]
Removal planned for: [Version/date or TBD]
Reason: [Reason]
Replacement: [Replacement or none]

Impact:
[Who or what is affected.]

Migration:
[Steps and examples.]

Support:
[Where to ask questions or report issues.]
```

## Tracking

| Item | Deprecated in | Planned removal | Replacement | Owner | Status |
|---|---|---|---|---|---|
| [Feature/API] | [Version/date] | [Version/date/TBD] | [Replacement] | [Owner] | [Status] |

## Exceptions and review
A deprecation may be postponed, reversed, or accelerated when circumstances change. Record the decision and communicate material changes. Review this policy when compatibility or release strategy changes.

## Related documents
`VERSIONING.md`, `RELEASE.md`, `CHANGELOG.md`, `COMPATIBILITY.md`, `ROADMAP.md`.
