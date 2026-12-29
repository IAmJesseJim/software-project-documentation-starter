# Coding Standards

## Purpose
Define shared conventions that make code consistent, readable, testable, secure, and maintainable. Add language- and framework-specific rules in relevant subdirectories or tool configuration.

## General principles
- Prefer readable, straightforward code.
- Keep functions and modules focused.
- Use meaningful names.
- Avoid duplication, premature abstraction, and hidden side effects.
- Make dependencies explicit.
- Handle errors deliberately.
- Respect architecture boundaries.

## Formatting and tooling
Document the authoritative formatter, linter, type checker, configuration files, and commands. Prefer automated formatting over subjective review comments.

## Naming examples
| Item | Suggested convention | Example |
|---|---|---|
| Variables/functions | camelCase | `getUserProfile` |
| Types/classes | PascalCase | `UserProfile` |
| Database identifiers | snake_case | `created_at` |
| API paths | lowercase, consistent | `/api/v1/user-profiles` |
| Files | Framework convention | `user-profile.service.ts` |

Existing framework and codebase conventions take precedence.

## Types, modules, and functions
Use strong types where practical. Validate external data. Keep functions focused, inputs/outputs explicit, mutable shared state limited, and module dependencies acyclic.

## Comments and documentation
Explain intent, constraints, and non-obvious decisions rather than restating code. Update public interfaces and examples when behavior changes.

## Security, errors, and tests
Follow `AUTHENTICATION & SECURITY.md`, `ERROR HANDLING.md`, and `TESTING & QA.md`. Validate inputs, enforce authorization at trusted boundaries, and test edge cases.

## Dependencies
Review maintenance, security, license, runtime/bundle impact, and necessity before adding dependencies.

## Pull request expectations
Changes should be focused, reviewed, tested, documented, and free of unrelated formatting or generated-file churn.
