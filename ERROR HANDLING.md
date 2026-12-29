# Error Handling Standards

## Purpose
Define how errors are detected, represented, communicated, logged, and recovered from across the UI, APIs, services, and background jobs.

## Principles
- Fail safely and predictably.
- Give users clear messages without exposing internals.
- Preserve diagnostic context for authorized operators.
- Do not silently ignore unexpected failures.
- Distinguish validation, authorization, dependency, and system errors.
- Never leak secrets or sensitive data.

## Error categories
| Category | Example | Typical handling |
|---|---|---|
| Validation | Invalid email | Explain correction |
| Authentication | Expired session | Re-authenticate |
| Authorization | Insufficient permission | Deny safely |
| Not found | Missing record | Appropriate not-found response |
| Conflict | Duplicate or stale update | Explain conflict |
| Dependency | Provider unavailable | Retry safely or degrade |
| Unexpected | Unhandled exception | Generic message, log, alert |

## API error contract
Illustrative shape; document the actual project contract:
```json
{
  "error": {
    "code": "VALIDATION_FAILED",
    "message": "One or more fields are invalid.",
    "details": [{"field": "email", "code": "INVALID_FORMAT"}],
    "requestId": "req_example"
  }
}
```
Do not expose stack traces, SQL details, internal hostnames, or credentials.

## Frontend and backend behavior
Define field validation, page errors, retry actions, offline states, accessible announcements, centralized error mapping, transaction rollback, and resource cleanup.

## Retries and idempotency
Retry only transient failures with bounded backoff. Do not blindly retry payments, messages, or other non-idempotent operations. Use idempotency controls where safe replay is required.

## Logging and testing
Attach request/correlation IDs and log sanitized context. Test validation failures, permission denials, missing resources, conflicts, timeouts, outages, duplicate submissions, and unexpected exceptions.

## Review checklist
- [ ] Stable error categories/codes are used.
- [ ] Messages are actionable and safe.
- [ ] Sensitive data is not exposed.
- [ ] Failures are logged with correlation context.
- [ ] Retry behavior is bounded and safe.
- [ ] Important failure paths have tests.
