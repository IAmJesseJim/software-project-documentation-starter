# Feature Development Workflow

## 1. Purpose
This document defines the repeatable process for **taking a feature from an idea or ticket to reviewed, tested, documented, and releasable code**.

## 2. Feature intake
A feature request should include:
- Problem and intended user
- Desired outcome and scope
- Acceptance criteria
- Priority and business value
- Designs, API changes, or data implications
- Dependencies, risks, and out-of-scope items

## 3. Workflow
1. **Understand:** Read the relevant PRD requirement and existing implementation.
2. **Clarify:** Resolve ambiguity and agree on acceptance criteria.
3. **Plan:** Identify affected modules, data, APIs, permissions, and tests.
4. **Design:** Update UX or technical design where necessary.
5. **Implement:** Make a focused change following project conventions.
6. **Test:** Add or update automated tests and perform manual checks.
7. **Review:** Open a pull request with context and evidence.
8. **Document:** Update relevant docs and examples.
9. **Release:** Follow the release process and monitor behavior.

## 4. Branch and commit conventions
Example branch names:
```text
feature/user-profile
fix/invoice-rounding
chore/update-dependencies
```

Example commit format:
```text
feat: add user profile editing
fix: prevent duplicate payment submission
docs: clarify local database setup
```
Adopt a formal convention such as Conventional Commits if the project uses one.

## 5. Implementation guidelines
- Follow architecture boundaries and existing patterns.
- Keep changes cohesive and avoid unrelated cleanup.
- Validate untrusted input on the server.
- Enforce authorization at the server boundary.
- Consider loading, empty, success, error, and offline states.
- Make operations idempotent where duplicate requests are possible.
- Add migrations safely and consider existing production data.
- Avoid introducing dependencies without a clear benefit.

## 6. Pull request template
```markdown
## Summary
[What changed and why]

## Related requirement / issue
[Link]

## Implementation notes
[Important decisions]

## Verification
- [ ] Unit tests
- [ ] Integration / end-to-end tests
- [ ] Lint / type check / build

## Screenshots or recordings
[If relevant]

## Risks and rollout
[Migration, feature flag, rollback]
```

## 7. Code review checklist
- Does the change meet acceptance criteria?
- Is it understandable and maintainable?
- Are error and edge cases handled?
- Are permissions and sensitive data protected?
- Are tests meaningful?
- Are API and database changes compatible?
- Is documentation updated?

## 8. Feature flags and rollout
Document flag ownership, default state, targeting, telemetry, removal date, and rollback behavior. Do not leave obsolete flags indefinitely.

## 9. Completion
Close the work item only after required review, checks, documentation, and release steps are complete.
